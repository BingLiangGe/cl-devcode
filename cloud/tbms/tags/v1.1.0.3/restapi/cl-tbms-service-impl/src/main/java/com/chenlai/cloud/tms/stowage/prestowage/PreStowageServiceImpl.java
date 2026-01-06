/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.stowage.StowageDetail;

/**
 * 预配载实现类
 * 
 * @author Summer.Wu
 */
@Service("preStowageService")
public class PreStowageServiceImpl implements IPreStowageService {

	@Autowired
	private IPreStowageDao preStowageDao;

	@Autowired
	private IPreStowageDetailService preStowageDetailService;

	@Autowired
	private IPreStowageSubDetailService preStowageSubDetailService;

	@Autowired
	private IStockService stockService;

	private static Logger log = LoggerFactory.getLogger(PreStowageServiceImpl.class);

	@Override
	public Map<String, Object> saveStowageDetails(List<StowageDetail> staticData, PreStowage preStowage, String preStowageNo, SessionUser sessionUser) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("result", false);
		// 获取当前用户的信息
		int tenantId = sessionUser.getTenantId();

		// 先判断库存
		Stock stock = null;
		for (StowageDetail stowageDetail : staticData) {
			stock = new Stock();
			stock.setBillDetailId(stowageDetail.getBillDetailId());
			stock.setWayBillNo(stowageDetail.getWaybillNo());
			stock.setTenantId(tenantId);
			// update by wolf start 2014-05-18 用来解决库存在不同的网点的情况
			List<Stock> stockList = null;
			Stock stock1 = null;
			stockList = stockService.findStockListByBillDetailId(stock);
			if (CollectionUtils.isNotEmpty(stockList)) {
				if (stockList.size() > 1) {// 说明库存不在一个网点
					for (Stock stock2 : stockList) {
						if (sessionUser.getBranchCode().equals(stock2.getBranchCode())) { // 取当前登录网点
							stock1 = stock2;
						}
					}
				} else {
					stock1 = stockList.get(0);
				}
			}
			if (stock1 == null) {
				String errMsg = "运单【" + stowageDetail.getWaybillNo() + "】:" + "库存不存在！";
				if (log.isInfoEnabled()) {
					log.info(errMsg);
				}
				resultMap.put("errMsg", errMsg);
				resultMap.put("result", false);
				return resultMap;
			}
			// update by wolf end 2014-05-18
			int CurrStock = stock1.getCurrStock();
			if (CurrStock < stowageDetail.getQuantity()) {
				String errMsg = "运单【" + stowageDetail.getWaybillNo() + "】:" + "拆件数不能大于当前库存数！";
				if (log.isInfoEnabled()) {
					log.info(errMsg);
				}
				resultMap.put("errMsg", errMsg);
				resultMap.put("result", false);
				return resultMap;
			}
		}

		List<PreStowageDetail> preStowageDetails = new ArrayList<PreStowageDetail>();
		List<PreStowageSubDetail> preStowageSubDetails = new ArrayList<PreStowageSubDetail>();

		// 分出 配载预配载货物明细信息 和 配载预配载货物子明细信息
		for (StowageDetail stowageDetail : staticData) {
			PreStowageSubDetail preStowageSubDetail = new PreStowageSubDetail();
			preStowageSubDetail.setStockBranchCode(stowageDetail.getStockBranchCode());
			preStowageSubDetail.setPreStowageNo(preStowageNo);// 预配载单号
			preStowageSubDetail.setWayBillNo(stowageDetail.getWaybillNo());// 运单编号
			preStowageSubDetail.setTenantId(tenantId);// 租户id
			preStowageSubDetail.setBillDetailId(stowageDetail.getBillDetailId());// 运单明细id

			preStowageSubDetail.setQuantity(stowageDetail.getQuantity());// 预配载货物子明细数量
			preStowageSubDetail.setVolume(stowageDetail.getVolume());// 预配载货物子明细体积
			preStowageSubDetail.setWeight(stowageDetail.getWeight());// 预配载货物子明细重量
			preStowageSubDetails.add(preStowageSubDetail);

			// 配载预配载明细表信息
			String wayBillNo = stowageDetail.getWaybillNo();

			Boolean key = true;
			if (preStowageDetails != null && preStowageDetails.size() > 0) {
				for (PreStowageDetail preStowageDetail2 : preStowageDetails) {
					if (preStowageDetail2.getWayBillNo().equals(wayBillNo)) {
						// 数据累加
						preStowageDetail2.setSubTotalQuantity(preStowageDetail2.getSubTotalQuantity() + stowageDetail.getQuantity());
						preStowageDetail2.setSubTotalVolume(preStowageDetail2.getSubTotalVolume() + stowageDetail.getVolume());
						preStowageDetail2.setSubTotalWeight(preStowageDetail2.getSubTotalWeight() + stowageDetail.getWeight());
						key = false;
					}
				}
			}
			if (key) {
				PreStowageDetail preStowageDetail = new PreStowageDetail();
				preStowageDetail.setTenantId(tenantId);
				preStowageDetail.setWayBillNo(stowageDetail.getWaybillNo());
				preStowageDetail.setPreStowageNo(preStowageNo);
				preStowageDetail.setSubTotalQuantity(stowageDetail.getQuantity());
				preStowageDetail.setSubTotalVolume(stowageDetail.getVolume());
				preStowageDetail.setSubTotalWeight(stowageDetail.getWeight());
				preStowageDetails.add(preStowageDetail);
			}
		}

		// 保存预配载数据
		try {
			for (int i = 0; i < preStowageSubDetails.size(); i++) {
				PreStowageSubDetail preStowageSubDetail = preStowageSubDetails.get(i);
				preStowageSubDetailService.insertPreStowageSubDetail(preStowageSubDetail);
				if (log.isInfoEnabled()) {
					log.info("保存预配载单子明细-预配载单号为【" + preStowageNo + "】-运单明细ID【" + preStowageSubDetail.getBillDetailId() + "】: 成功！");
				}
				// 库存预配载数量增加
				stockService.updateStockAddPreStowageCount(preStowageSubDetail.getTenantId(), preStowageSubDetail.getBillDetailId(),
						preStowageSubDetail.getQuantity(), preStowageSubDetail.getStockBranchCode());
				if (log.isInfoEnabled()) {
					log.info("修改库存预配载数量-运单明细ID【" + preStowageSubDetail.getBillDetailId() + "】: 成功！");
				}
			}
			for (PreStowageDetail preStowageDetail : preStowageDetails) {
				preStowageDetailService.insertPreStowageDetail(preStowageDetail);
				if (log.isInfoEnabled()) {
					log.info("保存预配载单明细-预配载单号为【" + preStowageNo + "】-运单编号【" + preStowageDetail.getWayBillNo() + "】: 成功！");
				}
			}
			this.insertPreStowage(preStowage);
			if (log.isInfoEnabled()) {
				log.info("保存预配载单-预配载单号为【" + preStowageNo + "】: 成功！");
			}
			resultMap.put("result", true);
		} catch (Exception e) {
			log.error("预配载数据保存出错", e);
			throw new CLException("9999", "预配载数据保存出错");
		}

		return resultMap;
	}

	@Override
	public void insertPreStowage(PreStowage preStowage) {
		preStowageDao.insertPreStowage(preStowage);
	}
}

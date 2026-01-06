/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.goodsarrive;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.tms.stock.IStockChangeService;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.stock.StockChange;
import com.chenlai.cloud.tms.waybill.ITroublePackageService;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.TroublePackage;

/**
 * 货物到达service实现
 * 
 * @author Henry.liu
 */
@Service("goodsArriveService")
public class GoodsArriveServiceImpl implements IGoodsArriveService {

	@Autowired
	private IGoodsArriveDao goodsArriveDao;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private ITroublePackageService troublePackageService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IStockChangeService stockChangeService;

	private static final int WAYBILL_STATE_10 = 10;

	/**
	 * 货物到货确认状态 0 未确认 1 已确认
	 */
	public static final Integer CONFIRM_STATUS_NO = 0;

	/**
	 * 货物到货确认状态 0 未确认 1 已确认
	 */
	public static final Integer CONFIRM_STATUS_YES = 1;

	/**
	 * 数据库中int字段默认值
	 */
	public static final Integer INT_DEFAULT_VALUE = 0;

	@Override
	public void insertGoodsArrive(GoodsArriveDetail goodsArriveDetail) {
		goodsArriveDao.insertGoodsArrive(goodsArriveDetail);
	}

	@Override
	public List<GoodsArriveDetail> findGoodsArriveDetail(GoodsArriveDetail goodsArriveDetail) {

		List<GoodsArriveDetail> goodsArriveDetails = goodsArriveDao.findGoodsArriveDetail(goodsArriveDetail);

		for (GoodsArriveDetail detail : goodsArriveDetails) {
			Integer confirmState = detail.getConfirmState();
			if (confirmState == null || confirmState == 0) {
				detail.setConfirmState(CONFIRM_STATUS_NO);// 未确认
				detail.setArrivalCount(detail.getTotalQuantity());// 已到件数 = 配载件数
			}
		}

		// 查询追加的到货明细信息,已追加的货物一定是已经到达确认了的，所以当状态为全部或者已到的时候才查询
		if (goodsArriveDetail.getConfirmState() == null || goodsArriveDetail.getConfirmState() == 1) {
			List<GoodsArriveDetail> additionalGoods = goodsArriveDao.findAdditionalGoodsDetail(goodsArriveDetail);
			for (GoodsArriveDetail detail : additionalGoods) {
				detail.setConfirmState(1);
			}
			goodsArriveDetails.addAll(additionalGoods);
		}

		// 根据输入的配载单号顺序排序
		if (goodsArriveDetails != null && goodsArriveDetails.size() > 0) {
			if (goodsArriveDetail.getStowageNos() != null && goodsArriveDetail.getStowageNos().size() > 0) {
				IdentityHashMap<String, GoodsArriveDetail> arriveDetailMap = new IdentityHashMap<String, GoodsArriveDetail>();
				for (GoodsArriveDetail detail : goodsArriveDetails) {
					arriveDetailMap.put(new String(detail.getStowageNo()), detail);
				}

				// 清空List，重新排序后再依次放入
				goodsArriveDetails.clear();

				Iterator<String> iterator = null;
				for (String stowageNo : goodsArriveDetail.getStowageNos()) {
					iterator = arriveDetailMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (stowageNo.equals(key)) {
							goodsArriveDetails.add(arriveDetailMap.get(key));
						}
					}
				}
			}
		}
		return goodsArriveDetails;
	}

	@Override
	public void confirmGoodsArrive(List<GoodsArriveDetail> goodsArriveDetails, SessionUser sessionUser) {

		Date currentTime = new Date();
		List<GoodsArriveDetail> gads = null;
		Stock stock = null;
		List<String> wayBillNos = new ArrayList<String>();
		for (GoodsArriveDetail goodsDetail : goodsArriveDetails) {

			String wayBillNo = goodsDetail.getWayBillNo();

			// 如果该运单已被签收，不再做到货确认动作，即不做入库
			Integer wayBillState = goodsDetail.getState();
			if (wayBillState == 50 || wayBillState == 40) {
				continue;
			}

			goodsDetail.setOperator(sessionUser.getUserName());
			goodsDetail.setOperateTime(currentTime);
			goodsDetail.setCreator(sessionUser.getUserId());
			goodsDetail.setCreateTime(currentTime);
			goodsDetail.setBranchCode(sessionUser.getBranchCode());
			goodsDetail.setTenantId(sessionUser.getTenantId());
			goodsDetail.setConfirmState(CONFIRM_STATUS_YES);// 已确认
			goodsDetail.setConfirmTime(currentTime);

			// 到货确认后，该货物库存增加相应件数，运单状态变为已入库
			stock = new Stock();
			stock.setWayBillNo(wayBillNo);
			stock.setTenantId(sessionUser.getTenantId());
			stock.setCurrStock(goodsDetail.getArrivalCount());// 库存增加相应已到件数
			stock.setBranchCode(sessionUser.getBranchCode());
			stock.setBillDetailId(goodsDetail.getBillDetailId());

			// 判断是否做过到货确认，如没有，则已到件数与配载件数对比，如有差异，产生问题件，
			// 如有，则和最近一次已到件数作对比，如有差异，产生问题件，并修改已到件数
			gads = this.find(goodsDetail);

			if (gads == null || gads.size() == 0) {
				int arrivalCount = goodsDetail.getArrivalCount();
				int stowageCount = goodsDetail.getTotalQuantity();
				// 登记到货确认记录
				this.goodsArriveDao.insertGoodsArrive(goodsDetail);
				// 登记问题件
				if (arrivalCount != stowageCount) {
					insertTroublePackage(goodsDetail, arrivalCount, stowageCount, currentTime);
				}

				Stock existStock = stockService.findStockByWayBillNo(stock);
				if (existStock == null) {
					// 新增库存记录
					stockService.insertStock(stock);
				} else {
					// 修改增加库存记录
					stockService.updateCurrStock(stock);
				}
				// 登记库存异动信息
				this.addStockChange(stock, IStockChangeService.ARRIVE_ADD);
			} else {
				int arrivalCount = goodsDetail.getArrivalCount();
				int oldArrivalCount = gads.get(0).getArrivalCount();
				// 修改到货确认已到件数
				goodsArriveDao.updateArrivalCount(goodsDetail);
				// 登记问题件
				if (arrivalCount != oldArrivalCount) {
					insertTroublePackage(goodsDetail, arrivalCount, oldArrivalCount, currentTime);
				}
				Stock existStock = stockService.findStockByWayBillNo(stock);
				if (existStock != null) {
					int updateCount = arrivalCount - oldArrivalCount;
					if (updateCount < 0 && existStock.getCurrStock() < Math.abs(updateCount)) {
						throw new CLException("t3019");// 库存不能为负数！
					}
					stock.setCurrStock(updateCount);
					stockService.updateCurrStock(stock);
					// 登记库存异动信息，如果到货件数大于原有件数则表示库存增加，反之则为减少库存
					if (updateCount > 0) {
						this.addStockChange(existStock, IStockChangeService.ARRIVE_ADD);
					} else {
						this.addStockChange(existStock, IStockChangeService.ARRIVE_MIN);
					}
				} else {
					stockService.insertStock(stock);
					this.addStockChange(stock, IStockChangeService.ARRIVE_ADD);
				}
			}

			if (!wayBillNos.contains(wayBillNo)) {
				wayBillNos.add(wayBillNo);
			}
		}

		// 更新运单状态为已入库
		if (wayBillNos.size() > 0) {
			for (String waybillNo : wayBillNos) {
				wayBillService.updateWayBillState(sessionUser.getTenantId(), waybillNo, WAYBILL_STATE_10);
			}
		}
	}

	private void addStockChange(Stock stock, Integer changeType) {
		// 登记库存异动信息
		StockChange stockChange = new StockChange();
		stockChange.setBillDetailId(stock.getBillDetailId());
		stockChange.setTenantId(stock.getTenantId());
		stockChange.setChangeType(changeType);
		stockChange.setBranchCode(stock.getBranchCode());
		stockChange.setOrderNo(stock.getWayBillNo());
		stockChange.setUpdateTime(new Date());
		stockChange.setQuantity(stock.getCurrStock());
		stockChange.setWaybillNo(stock.getWayBillNo());
		stockChangeService.save(stockChange);
	}

	/**
	 * 登记问题件
	 *
	 * @param goodsDetail
	 * @param arrivalCount
	 * @param oldArrivalCount
	 * @param currentTime
	 */
	private void insertTroublePackage(GoodsArriveDetail goodsDetail, int arrivalCount, int oldArrivalCount, Date currentTime) {
		TroublePackage troublePackage = new TroublePackage();
		troublePackage.setTenantId(goodsDetail.getTenantId());
		troublePackage.setWayBillNo(goodsDetail.getWayBillNo());
		troublePackage.setReceiveBranchCode(goodsDetail.getDepatureBranch());
		Integer troubleTypeId = this.getTroubleTypeId(goodsDetail.getTenantId(), arrivalCount < oldArrivalCount ? "02" : "01");
		troublePackage.setTroubleTypeId(troubleTypeId);// 少件或多件
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		troublePackage.setRemark("[" + goodsDetail.getGoodsName() + "]" + sdf.format(currentTime) + "到货" + arrivalCount + "件，配载件数为"
				+ goodsDetail.getTotalQuantity() + "件");
		troublePackage.setBooker(goodsDetail.getCreator());
		troublePackage.setBookBranchCode(goodsDetail.getBranchCode());
		troublePackage.setBookTime(currentTime);
		troublePackage.setState(0);
		try {
			troublePackageService.insert(troublePackage);
		} catch (Exception e) {
			throw new CLException("t3014");// 登记问题件出错！
		}
	}

	/**
	 * 
	 * 获取问题件类型ID
	 *
	 * @param tenantId 租户ID
	 * @param troubleTypeCode 问题件类型编码
	 * @return java.lang.Integer
	 */
	private Integer getTroubleTypeId(int tenantId, String troubleTypeCode) {
		Integer troubleTypeId = null;
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", tenantId);
		paramsMap.put("troubleTypeCode", troubleTypeCode);
		paramsMap.put("sysDefined", 1);// 系统字段
		try {
			List<IDynamicEntity> entities = dynamicEntityService.find(tenantId, "pub_troubletype", paramsMap);
			if (entities != null && entities.size() > 0) {
				troubleTypeId = (Integer) entities.get(0).get("troubleTypeId");
			}
		} catch (SQLException e) {
			throw new CLException("t3013");// 查询问题件类型出错！
		}
		return troubleTypeId;
	}

	@Override
	public List<GoodsArriveDetail> find(GoodsArriveDetail goodsArriveDetail) {
		return goodsArriveDao.find(goodsArriveDetail);
	}

	@Override
	public List<GoodsArriveDetail> findAdditionalGoods(Integer tenantId, String branchCode) {
		return goodsArriveDao.findAdditionalGoods(tenantId, branchCode);
	}

}

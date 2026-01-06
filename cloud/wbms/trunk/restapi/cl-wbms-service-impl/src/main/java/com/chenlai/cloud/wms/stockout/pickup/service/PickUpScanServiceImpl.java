/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.pickup.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.stock.stock.entity.StockDetail.StockDetailState;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stock.stock.service.IStockService;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder.OutOrderState;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderGoodsService;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderService;
import com.chenlai.cloud.wms.stockout.pickup.dao.IPickListDetailDao;
import com.chenlai.cloud.wms.stockout.pickup.dao.IPickUpScanDao;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickListDetail;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickUpScan;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickUpSum;

/**
 * 出货扫描数据上传接口实现
 * 
 * @author Bill XU
 */
@Service("stockPickUpService")
public class PickUpScanServiceImpl implements IPickUpScanService {

	@Autowired
	private IPickUpScanDao pickUpScanDao;

	@Autowired
	private IPickListDetailDao pickListDetailDao;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IStockDetailService stockDetailService;

	@Autowired
	private IStockOutOrderService stockOutOrderService;

	@Autowired
	private IStockOutOrderGoodsService stockOutOrderGoodsService;

	/**
	 * 拣货PDA数据上传
	 * 
	 * @author Bill XU
	 */
	@Override
	public void stockPickDataCommit(List<PickUpScan> stockPickUpScanDatas) {
		if (null != stockPickUpScanDatas && stockPickUpScanDatas.size() > 0) {
			Map<String, Object> param = new HashMap<String, Object>();
			param.put("list", stockPickUpScanDatas);
			pickUpScanDao.submitStockPickUpData(param);
		}
	}

	@Override
	public List<PickUpSum> getPickUpSumByPickIdDate(Integer tenantId, String branchCode, String pickListCode, String pickUpDate) {
		return pickListDetailDao.getPickUpSummary(tenantId, branchCode, pickListCode, pickUpDate);
	}

	@Override
	public List<PickListDetail> getPickUpDetailById(Integer tenantId, String pickListId) {
		return pickListDetailDao.getDetailsById(tenantId, pickListId);
	}

	@Override
	public List<Scan> findPickUpScan(Scan scan) {

		// 查询拣货扫描信息
		List<Scan> pickUpScans = pickUpScanDao.findPickUpScan(scan);

		if (pickUpScans != null && pickUpScans.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(goodsNo)作为key
			if (scan.getGoodsNos() != null && scan.getGoodsNos().size() > 0) {
				Map<String, Scan> ngScansMap = new HashMap<String, Scan>();
				for (Scan ns : pickUpScans) {
					ngScansMap.put(ns.getGoodsNo().trim(), ns);
				}
				// 清空库存List，重新排序后再依次放入
				pickUpScans.clear();
				Scan scanEntity = null;
				for (String goodsNo : scan.getGoodsNos()) {
					scanEntity = ngScansMap.get(goodsNo.trim());
					if (scanEntity != null) {
						pickUpScans.add(scanEntity);
					}
				}
			}
		}
		return pickUpScans;
	}

	@Override
	public boolean delete(Integer tenantId, String goodsNo, String branchCode, Integer orderId) {
		pickUpScanDao.delete(tenantId, goodsNo, branchCode);
		// 修改出库订单状态 3-拣货中
		stockOutOrderService.updateState(tenantId, orderId, OutOrderState.IN_PICK.getValue());
		// 修改库存状态： 4-待下架
		stockDetailService.updateStockDetailByGoodsNo(tenantId, branchCode, goodsNo, StockDetailState.WAIT_DOWN.getValue());
		return true;
	}

	@Override
	public void clearStock(Integer tenantId, String branchCode, Map<Integer, List<String>> param, Integer orderId) {
		for (Map.Entry<Integer, List<String>> entry : param.entrySet()) {
			// Integer goodsId = entry.getKey();
			List<String> goodsNos = entry.getValue();
			// 通过出库订单获取customerId
			// StockOutOrder stockOutOrder = stockOutOrderService.findById(tenantId, orderId);
			// Integer customerId = null;
			// if (stockOutOrder != null) {
			// customerId = stockOutOrder.getCustomerId();
			// }
			// st_stock 存在重复数据
			// Stock stock = stockService.findStockByGoodsId(tenantId, branchCode, customerId, goodsId);
			// 防止出现数量为负数
			// if (stock != null && stock.getQuantity() > goodsNos.size()) {
			// 更新主表
			// stockService.reduceStockOutqty(tenantId, branchCode, goodsId, goodsNos.size());
			// }
			// 更新明细表状态
			stockDetailService.updateStateByGoodsNos(tenantId, branchCode, goodsNos, StockDetailState.WAIT_OUT.getValue());
		}
	}

	@Override
	public void commitPickDataAndClearStock(Integer tenantId, String branchCode, List<PickUpScan> pickUpScans, Map<Integer, List<String>> param) {
		if (pickUpScans != null && pickUpScans.size() > 0) {
			// 一个订单对应一张拣货单
			Integer orderId = pickUpScans.get(0).getOrderId();
			stockPickDataCommit(pickUpScans);
			clearStock(tenantId, branchCode, param, orderId);
			// 更新订单状态
			for (PickUpScan pickUpScan : pickUpScans) {
				StockOutOrder stockOutOrder = stockOutOrderService.findById(tenantId, pickUpScan.getOrderId());
				// 需要拣货的数据
				int total_picksum = stockOutOrder.getTotalQuantity() == null ? 0 : stockOutOrder.getTotalQuantity();
				// 实际拣货数量
				List<PickUpScan> upScans = pickUpScanDao.findPickUpByOrderId(tenantId, branchCode, orderId);
				int fact_picksum = upScans == null ? 0 : upScans.size();
				if (total_picksum == fact_picksum) {
					// 订单状态改为已拣货
					stockOutOrderService.updateState(tenantId, orderId, OutOrderState.PICK_FINISH.getValue());
				} else {
					// 订单状态改为拣货中
					stockOutOrderService.updateState(tenantId, orderId, OutOrderState.IN_PICK.getValue());
				}
			}
		}
	}

	@Override
	public List<PickUpScan> findPickUpByOrderId(Integer tenantId, String branchCode, Integer orderId) {
		List<PickUpScan> pickUpScans = new ArrayList<PickUpScan>();
		if (orderId != null) {
			pickUpScans = pickUpScanDao.findPickUpByOrderId(tenantId, branchCode, orderId);
		}
		return pickUpScans;
	}

}

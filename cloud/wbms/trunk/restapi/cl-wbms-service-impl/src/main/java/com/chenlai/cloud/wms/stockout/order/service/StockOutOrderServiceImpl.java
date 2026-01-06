/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.service;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.goods.packagetype.service.IPackageTypeService;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stockout.order.dao.IStockOutOrderDao;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrderGoods;
import com.chenlai.cloud.wms.stockout.pickup.service.IPickListService;

/**
 * 鍑鸿揣璁㈠崟Service
 *
 * @author swing.luo
 */
@Service("stockOutOrderService")
public class StockOutOrderServiceImpl implements IStockOutOrderService {

	@Autowired
	private IStockOutOrderDao stockOutOrderDao;

	@Autowired
	private IStockOutOrderGoodsService stockOutOrderGoodsService;

	@Autowired
	private IPickListService pickListService;

	@Autowired
	@Qualifier("packageTypeService")
	private IPackageTypeService packageTypeService;

	@Autowired
	private IGoodsService goodsService;

	@Override
	public void insert(StockOutOrder stockOutOrder) {
		stockOutOrderDao.insert(stockOutOrder);
	}

	@Override
	public void saveOrder(StockOutOrder stockOutOrder, List<StockOutOrderGoods> orderGoodsList) {
		stockOutOrderDao.insert(stockOutOrder);
		if (orderGoodsList == null || orderGoodsList.isEmpty()) {
			return;
		}
		// 璁剧疆璁㈠崟id
		StockOutOrderGoods orderGoodsGoods = null;
		for (int i = 0; i < orderGoodsList.size(); i++) {
			orderGoodsGoods = orderGoodsList.get(i);
			if (orderGoodsGoods.getGoodsId() != null && orderGoodsGoods.getPackageTypeId() == null) {
				Goods goods = goodsService.findById(stockOutOrder.getTenantId(), orderGoodsGoods.getGoodsId());
				// 暂时这样处理，后期需要根据goods.getPackageTypeId()去pub_packagetype表中递归查找出最小包装单位
				orderGoodsGoods.setPackageTypeId(goods.getPackageTypeId());
			}
			// 璁剧疆璁㈠崟鍙�
			orderGoodsGoods.setOrderId(stockOutOrder.getOrderId());

		}
		stockOutOrderGoodsService.insertList(orderGoodsList);
	}

	@Override
	public List<StockOutOrder> findStockOutOrder(StockOutOrder stockOutOrder) {

		// 查询出库订单信息
		List<StockOutOrder> stockOutOrders = stockOutOrderDao.findStockOutOrder(stockOutOrder);

		if (stockOutOrders != null && stockOutOrders.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(OrderCode)作为key
			if (stockOutOrder.getOrderCodes() != null && stockOutOrder.getOrderCodes().size() > 0) {
				IdentityHashMap<String, StockOutOrder> StockOutOrderMap = new IdentityHashMap<String, StockOutOrder>();
				for (StockOutOrder OutOrder : stockOutOrders) {
					StockOutOrderMap.put(new String(OutOrder.getOrderCode()), OutOrder);
				}

				// 清空库存List，重新排序后再依次放入
				stockOutOrders.clear();

				Iterator<String> iterator = null;
				for (String OrderCode : stockOutOrder.getOrderCodes()) {
					iterator = StockOutOrderMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (OrderCode.equals(key)) {
							stockOutOrders.add(StockOutOrderMap.get(key));
						}
					}
				}
			}
		}
		return stockOutOrders;
	}

	@Override
	public StockOutOrder findById(Integer tenantId, Integer orderId) {
		return stockOutOrderDao.findById(tenantId, orderId);
	}

	@Override
	public List<StockOutOrder> findByIdCustomerIdDate(Integer tenantId, String branchCode, String customerId, String orderCode, String orderDate,
			int state) {

		return stockOutOrderDao.findByIdCustomerOrderDate(tenantId, branchCode, customerId, orderCode, orderDate, state);

	}

	@Override
	public void updateState(Integer tenantId, Integer orderId, Integer state) {
		stockOutOrderDao.updateState(tenantId, orderId, state);
	}

	@Override
	public void updateStockOutOrder(StockOutOrder stockOutOrder, List<StockOutOrderGoods> orderGoodsList) {
		stockOutOrderDao.updateStockOutOrder(stockOutOrder);
		if (orderGoodsList == null || orderGoodsList.isEmpty()) {
			return;
		}
		StockOutOrderGoods goods = null;
		for (int i = 0; i < orderGoodsList.size(); i++) {
			goods = orderGoodsList.get(i);
			goods.setOrderId(stockOutOrder.getOrderId());
		}
		stockOutOrderGoodsService.deleteByOrderId(stockOutOrder.getTenantId(), stockOutOrder.getOrderId());
		stockOutOrderGoodsService.insertList(orderGoodsList);
	}

	@Override
	public boolean findStockOutOrderCount(Integer tenantId, String orderCode) {
		int count = stockOutOrderDao.findStockOutOrderCount(tenantId, orderCode);
		return count == 0 ? false : true;
	}

	@Override
	public void saveOrders(List<StockOutOrder> stockOutOrders) {
		List<StockOutOrderGoods> orderGoodsList = null;
		StockOutOrderGoods goods = null;
		for (StockOutOrder stockOutOrder : stockOutOrders) {
			orderGoodsList = new ArrayList<StockOutOrderGoods>();
			for (OrderGoods orderGoods : stockOutOrder.getGoods()) {
				goods = new StockOutOrderGoods();
				goods.setGoodsId(orderGoods.getGoodsId());
				goods.setTenantId(orderGoods.getTenantId());
				goods.setOrderId(orderGoods.getOrderId());
				goods.setQuantity(orderGoods.getQuantity());
				orderGoodsList.add(goods);
			}
			this.saveOrder(stockOutOrder, orderGoodsList);
		}
	}

	@Override
	public List<DynamicEntity> findPrintStockOutOrderData(Map<String, Object> params) {
		return stockOutOrderDao.findPrintStockOutOrderData(params);
	}
}

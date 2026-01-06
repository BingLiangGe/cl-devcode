/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.wms.goods.entity.GoodsTypeExtend;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stockout.order.dao.IStockOutOrderGoodsDao;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrderGoods;

/**
 * 出货商品明细Service
 * 
 * @author swing.luo
 */
@Service("stockOutOrderGoodsService")
public class StockOutOrderGoodsServiceImpl implements IStockOutOrderGoodsService {

	@Autowired
	private IStockOutOrderGoodsDao stockOutOrderGoodsDao;

	@Override
	public void insertList(List<StockOutOrderGoods> orderGoodsList) {
		stockOutOrderGoodsDao.insertList(orderGoodsList);
	}

	@Override
	public List<OrderGoods> findByOrderId(Integer tenantId, Integer orderId) {
		return stockOutOrderGoodsDao.findByOrderId(tenantId, orderId);
	}

	@Override
	public List<StockOutOrderGoods> getByOrderId(Integer tenantId, Integer orderId) {
		return stockOutOrderGoodsDao.getByOrderId(tenantId, orderId);
	}

	@Override
	public List<StockOutOrderGoods> findByGoodsId(Integer tenantId, Integer goodsId) {
		List<StockOutOrderGoods> stockOutOrderGoods = new ArrayList<StockOutOrderGoods>();
		if (goodsId != null) {
			stockOutOrderGoods = stockOutOrderGoodsDao.findByGoodsId(tenantId, goodsId);
		}
		return stockOutOrderGoods;
	}

	@Override
	public void deleteByOrderId(Integer tenantId, Integer orderId) {
		stockOutOrderGoodsDao.deleteByOrderId(tenantId, orderId);
	}

	@Override
	public List<DynamicEntity> queryOrderDetail(Integer orderId, Integer tenantId, Integer customerId, String branchCode) {
		List<DynamicEntity> entity = stockOutOrderGoodsDao.queryOrderDetail(orderId, tenantId, customerId, branchCode);
		return entity;
	}

	@Override
	public List<GoodsTypeExtend> findGoodsTypeExtprop(Integer tenantId, String branchCode, Integer orderId) {
		return stockOutOrderGoodsDao.findGoodsTypeExtprop(tenantId, branchCode, orderId);
	}

	@Override
	public List<OrderGoods> findGoodsFromStockOutOrder(Integer tenantId, String branchCode, Integer orderId) {
		return stockOutOrderGoodsDao.findGoodsFromStockOutOrder(tenantId, branchCode, orderId);
	}

	@Override
	public Integer getQuantityByOrderStateAndGoodsId(Integer tenantId, Integer goodsId, Integer orderState) {
		Integer quantity = null;
		if (goodsId != null && orderState != null) {
			quantity = stockOutOrderGoodsDao.getQuantityByOrderStateAndGoodsId(tenantId, goodsId, orderState);
		}
		return quantity == null ? 0 : quantity;
	}

}

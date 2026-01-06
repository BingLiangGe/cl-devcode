/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.service;

import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.wms.goods.entity.GoodsTypeExtend;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stockin.order.dao.IStockInOrderGoodsDao;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrderGoods;

/**
 * 入库订单明细业务逻辑处理类
 *
 * @author arvin.yang
 */
@Service("stockInOrderGoodsService")
public class StockInOrderGoodsServiceImpl implements IStockInOrderGoodsService {

	@Autowired
	private IStockInOrderGoodsDao stockInOrderGoodsDao;

	@Autowired
	private IGoodsService goodsService;

	@Override
	public void addStockInOrderGoods(List<StockInOrderGoods> orderGoodsList) {
		stockInOrderGoodsDao.insertList(orderGoodsList);
	}

	/**
	 * 根据订单orderId 删除订单的明细数据
	 */
	@Override
	public void deleteByOrderId(String orderId, Integer tenantId) {
		stockInOrderGoodsDao.deleteByOrderId(orderId, tenantId);
	}

	/**
	 * 入库详细信息
	 *
	 * @param stockInOrderId
	 * @param tenantId 租户ID
	 * @author Bill XU
	 */
	@Override
	public List<StockInOrderGoods> getOrderGoodsById(Integer tenantId, String stockInOrderId) {
		return stockInOrderGoodsDao.getStockInOrderGoodsById(tenantId, stockInOrderId);
	}

	@Override
	public List<OrderGoods> findGoodsByCriteria(Integer tenantId, Integer orderId, Integer goodsId) {
		return stockInOrderGoodsDao.findGoodsByCriteria(tenantId, orderId, goodsId);
	}

	/**
	 * 入库订单查询模块 -->明细操作功能 （根据订单编号查询该订单的明细数据 ） @author arvin.yang
	 *
	 * @param orderId
	 * @return
	 */
	@Override
	public List<StockInOrderGoods> findStockInOrderDetailByOrderId(Integer tenantId, String orderId) {
		return stockInOrderGoodsDao.findStockInOrderGoodsByOrderId(tenantId, orderId);
	}

	@Override
	public List<IDynamicEntity> findWarehouseOccupancyByWholeCodeAndRowNo(DynamicExchangeEntity entity) {
		// 库位前缀编号（巷道的编号）
		String wholeCode = "";
		// 排的序列（表示第几排）
		Integer rowNo = null;
		if (entity != null && entity.getSimpleCriteria() != null) {
			Map<String, Object> criteriaMap = entity.getSimpleCriteria();
			wholeCode = (String) criteriaMap.get("wholeCode");
			rowNo = (Integer) criteriaMap.get("rowNo");
		}
		return stockInOrderGoodsDao.findWarehouseOccupancyByWholeCodeAndRowNo(wholeCode, rowNo);
	}

	@Override
	public OrderGoods findByTenantOrderGoodsId(Integer tenantId, String orderId, String goodsId, String wareHouseCode) {
		return stockInOrderGoodsDao.findByTenantOrderGoodsId(tenantId, orderId, goodsId, wareHouseCode);
	}

	@Override
	public List<GoodsTypeExtend> findGoodsTypeExtprop(Integer tenantId, String branchCode, Integer orderId) {
		return stockInOrderGoodsDao.findGoodsTypeExtprop(tenantId, branchCode, orderId);
	}

	@Override
	public List<OrderGoods> findGoodsFromStockInOrder(Integer tenantId, String branchCode, Integer orderId) {
		return stockInOrderGoodsDao.findGoodsFromStockInOrder(tenantId, branchCode, orderId);
	}

	@Override
	public List<OrderGoods> findGoodsVolumeRatioByWarehouseCode(UserSession sessionUser, Map<String, Object> criteriaMap) {
		// 排的序列（表示第几排）
		Integer rowNo = null;
		// 库位前缀编号（巷道的编号）
		String wholeCode = (String) criteriaMap.get("wholeCode");

		Object rowNoObj = criteriaMap.get("rowNo");
		if (rowNoObj != null) {
			rowNo = NumberUtils.toInt(rowNoObj.toString());
		}

		if (!StringUtils.isEmpty(wholeCode) && rowNo != null) {
			return stockInOrderGoodsDao.findGoodsVolumeRatioByWarehouseCode(sessionUser.getTenantId(), wholeCode, rowNo);
		} else {
			return null;
		}
	}

	@Override
	public List<OrderGoods> findGoodsDetailByWarehouse(UserSession sessionUser, Map<String, Object> criteriaMap) {
		// 排的序列（表示第几排）
		Integer rowNo = null;

		// 库位前缀编号（巷道的编号）
		String wholeCode = (String) criteriaMap.get("wholeCode");

		Object rowNoObj = criteriaMap.get("rowNo");
		if (rowNoObj != null) {
			rowNo = NumberUtils.toInt(rowNoObj.toString());
		}

		if (!StringUtils.isEmpty(wholeCode) && rowNo != null) {
			return stockInOrderGoodsDao.findGoodsDetailByWarehouse(sessionUser.getTenantId(), wholeCode, rowNo);
		} else {
			return null;
		}
	}

	@Override
	public List<GoodsTypeExtend> findGoodsTypeByIds(Integer tenantId, List<Integer> goodsTypeIds) {
		return stockInOrderGoodsDao.findGoodsTypeByIds(tenantId, goodsTypeIds);
	}

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stock.stock;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.goods.entity.GoodsTypeExtend;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderGoodsService;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseInfo;

/**
 * 库存管理Controller
 *
 * @author infi.wang
 */

@RestController
@RequestMapping("/stock/detail")
public class StockDetailController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IStockDetailService stockDetailService;

	@Autowired
	private IStockInOrderGoodsService stockInOrderGoodsService;

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "/warehousetree/find", method = RequestMethod.POST)
	public StaticExchangeEntity findWareHouseTreeByPdaGoods(@RequestBody StaticExchangeEntity entity) {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		List<WarehouseInfo> warehouseInfos = new ArrayList<WarehouseInfo>();
		entity = entity == null ? new StaticExchangeEntity() : entity;
		if (entity.getSimpleCriteria() != null) {
			try {
				warehouseInfos = stockDetailService.findWareHouseTreeForStockInAffirm(userSession, entity.getSimpleCriteria());
			} catch (SQLException e) {
				entity.setErrorCode("q0001");
				entity.setErrorMessage(MessageHelper.getMessage("q0001"));
				log.error("查询库位树异常", e);
			}
		}
		entity.setMain(warehouseInfos);
		return entity;
	}

	/**
	 *
	 * 二期，查询库存货物统计数据
	 *
	 * @param condition
	 * @param request
	 * @return 货物统计数据
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/count/find", method = RequestMethod.POST)
	public StaticExchangeEntity findStockDetailCountByState(@RequestBody StaticExchangeEntity condition) {
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("w1102");
			condition.setErrorMessage(MessageHelper.getMessage("w1102"));
			return condition;
		}
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		condition.setMain(stockDetailService.findStockDetailCountByState(tenantId, simpleCriteMap));
		return condition;
	}

	/**
	 *
	 * 二期，查询货物明细数据
	 *
	 * @param condition
	 * @param request
	 * @return 货物明细数据
	 */
	@SuppressWarnings("rawtypes")
	@RequestMapping(value = "/goods/find", method = RequestMethod.POST)
	public StaticExchangeEntity findGoodsDetailByState(@RequestBody StaticExchangeEntity condition) {
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("w1102");
			condition.setErrorMessage(MessageHelper.getMessage("w1102"));
			return condition;
		}
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// 货物类型扩展字段名称
		List<GoodsTypeExtend> goodsTypes = stockInOrderGoodsService.findGoodsTypeExtprop(tenantId, null, null);
		// 货物明细
		List<OrderGoods> goodsDetail = stockDetailService.findGoodsDetailByState(tenantId, simpleCriteMap);

		Map<String, Object> dataMap = new HashMap<String, Object>();
		dataMap.put("goodsTypes", goodsTypes);
		dataMap.put("goodsDetail", goodsDetail);
		condition.setExtraInfo(dataMap);
		return condition;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "/warehoue/head/goods/find", method = RequestMethod.POST)
	public StaticExchangeEntity findGoodsByWarehouseHead(@RequestBody StaticExchangeEntity condition) {
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("w1102");
			condition.setErrorMessage(MessageHelper.getMessage("w1102"));
			return condition;
		}
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<OrderGoods> goodsByWarehouseHead = stockDetailService.findGoodsByWarehouseHead(tenantId, simpleCriteMap);
		condition.setMain(goodsByWarehouseHead);
		return condition;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "/count/bygoodsname/find", method = RequestMethod.POST)
	public StaticExchangeEntity findStockDetailByGoodsName(@RequestBody StaticExchangeEntity condition) {
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("w1102");
			condition.setErrorMessage(MessageHelper.getMessage("w1102"));
			return condition;
		}
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<OrderGoods> stockDetailCountData = stockDetailService.findStockDetailByGoodsName(tenantId, simpleCriteMap);
		condition.setMain(stockDetailCountData);
		return condition;
	}
}

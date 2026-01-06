/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.order;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.math.NumberUtils;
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
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderGoodsService;

/**
 * 订单货物控制层
 *
 * @author Infi.wang
 */
@RestController
@RequestMapping("/stockinorder/goods")
public class StockInOrderGoodsController {

	@Autowired
	private IStockInOrderGoodsService stockInOrderGoodsService;

	/**
	 * 查询货物明细数据
	 *
	 * @param condition 查询条件
	 * @param request
	 */
	@SuppressWarnings("rawtypes")
	@RequestMapping(value = "/detail/find", method = RequestMethod.POST)
	public StaticExchangeEntity saveStockInOrderByImport(@RequestBody StaticExchangeEntity condition) {
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("w1102");
			condition.setErrorMessage(MessageHelper.getMessage("w1102"));
			return condition;
		}
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		Integer orderId = null;
		if (simpleCriteMap.get("orderId") != null) {
			orderId = NumberUtils.toInt(simpleCriteMap.get("orderId").toString());
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<GoodsTypeExtend> goodsTypes = stockInOrderGoodsService.findGoodsTypeExtprop(tenantId, null, orderId);
		List<OrderGoods> orderGoods = stockInOrderGoodsService.findGoodsFromStockInOrder(tenantId, null, orderId);
		Map<String, Object> dataMap = new HashMap<String, Object>();
		dataMap.put("goodsTypes", goodsTypes);
		dataMap.put("orderGoods", orderGoods);
		condition.setExtraInfo(dataMap);
		return condition;
	}

	/**
	 *
	 * 库存查询页面中查询货物数据
	 *
	 * @param condition 查询条件
	 * @param request
	 * @return
	 */
	@SuppressWarnings("rawtypes")
	@RequestMapping(value = "/detail/bywarehouse/find", method = RequestMethod.POST)
	public StaticExchangeEntity findGoodsInfoByWarehouse(@RequestBody StaticExchangeEntity condition) {
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("w1102");
			condition.setErrorMessage(MessageHelper.getMessage("w1102"));
			return condition;
		}
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		Integer orderId = null;
		if (simpleCriteMap.get("orderId") != null) {
			orderId = NumberUtils.toInt(simpleCriteMap.get("orderId").toString());
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		// 货物类型扩展字段名称
		List<GoodsTypeExtend> goodsTypes = stockInOrderGoodsService.findGoodsTypeExtprop(userSession.getTenantId(), null, orderId);
		// 货物体积比例
		List<OrderGoods> goodsVolumeRatio = stockInOrderGoodsService.findGoodsVolumeRatioByWarehouseCode(userSession, simpleCriteMap);
		// 货物明细
		List<OrderGoods> goodsDetail = stockInOrderGoodsService.findGoodsDetailByWarehouse(userSession, simpleCriteMap);

		Map<String, Object> dataMap = new HashMap<String, Object>();
		dataMap.put("goodsTypes", goodsTypes);
		dataMap.put("goodsVolumeRatio", goodsVolumeRatio);
		dataMap.put("goodsDetail", goodsDetail);
		condition.setExtraInfo(dataMap);
		return condition;
	}
}

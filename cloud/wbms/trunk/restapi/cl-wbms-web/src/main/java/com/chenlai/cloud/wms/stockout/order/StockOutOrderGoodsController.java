/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockout.order;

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
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderGoodsService;

/**
 * 出库订单货物控制层
 *
 * @author lance.lin
 */
@RestController
@RequestMapping("/stockoutorder/goods")
public class StockOutOrderGoodsController {

	@Autowired
	private IStockOutOrderGoodsService stockInOrderGoodsService;

	/**
	 * 查询货物明细数据
	 *
	 * @param condition 查询条件
	 * @param request
	 */
	@SuppressWarnings("rawtypes")
	@RequestMapping(value = "/detail/find", method = RequestMethod.POST)
	public StaticExchangeEntity saveStockOutOrderByImport(@RequestBody StaticExchangeEntity condition) {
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
		List<OrderGoods> orderGoods = stockInOrderGoodsService.findGoodsFromStockOutOrder(tenantId, null, orderId);
		Map<String, Object> dataMap = new HashMap<String, Object>();
		dataMap.put("goodsTypes", goodsTypes);
		dataMap.put("orderGoods", orderGoods);
		condition.setExtraInfo(dataMap);
		return condition;
	}
}

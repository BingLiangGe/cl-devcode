/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.goods.entity.GoodsTypeExtend;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderGoodsService;

/**
 * 商品(货物)Controller
 *
 * @author swing.luo
 */
@RestController
@RequestMapping("/goodstype")
public class GoodsTypeController {

	@Autowired
	private IStockInOrderGoodsService stockInOrderGoodsService;

	/**
	 *
	 * 获取货物类型属性列表
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/findgoodstype", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsTypeExtend> findGoodsType(@RequestBody StaticExchangeEntity<GoodsTypeExtend> entities) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<GoodsTypeExtend> goodsTypeList = stockInOrderGoodsService.findGoodsTypeExtprop(tenantId, null, null);
		entities.setMain(goodsTypeList);
		return entities;
	}
}

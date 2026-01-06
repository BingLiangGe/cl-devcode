/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.putaway;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;
import com.chenlai.cloud.wms.stockin.putaway.entity.PutawayAffirm;
import com.chenlai.cloud.wms.stockin.putaway.entity.PutawayAffirmGoods;
import com.chenlai.cloud.wms.stockin.putaway.service.IPutawayService;

/**
 * 上架控制层
 *
 * @author infi.wang
 */
@RestController
@RequestMapping("/putaway")
public class PutawayController {

	@Autowired
	private IPutawayService putawayServie;

	/**
	 *
	 * 查询上架确认的订单数据
	 *
	 * @param entity 上架确认静态实体
	 * @param request
	 * @return
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "/affirm/find", method = RequestMethod.POST)
	public StaticExchangeEntity findPutawayAffirmFromStockInOrder(@RequestBody StaticExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteriaMap = entity == null ? null : entity.getSimpleCriteria();
		entity = entity == null ? new StaticExchangeEntity() : entity;
		List<PutawayAffirm> putawayAffirms = putawayServie.findPutawayAffirmFromStockInOrder(tenantId, branchCode, simpleCriteriaMap);
		entity.setMain(putawayAffirms);
		return entity;
	}

	/**
	 *
	 * 查询上架确认的订单数据
	 *
	 * @param entity 上架确认静态实体
	 * @param request
	 * @return
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RequestMapping(value = "/affirm/goods/find", method = RequestMethod.POST)
	public StaticExchangeEntity findStockDetailGoodsByOrderId(@RequestBody StaticExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteriaMap = entity == null ? null : entity.getSimpleCriteria();
		entity = entity == null ? new StaticExchangeEntity() : entity;
		List<PutawayAffirmGoods> putawayAffirmGoodss = putawayServie.findStockDetailGoodsByOrderId(tenantId, branchCode, simpleCriteriaMap);
		entity.setMain(putawayAffirmGoodss);
		return entity;
	}

	/**
	 *
	 * 上架确认操作,修改入库订单状态、修改货物状态
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/affirm/save", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInOrder> savePutawayAffirm(@RequestBody StaticExchangeEntity<StockInOrder> condition) {
		// 1. 如果提交的对象为空就提示错误
		if (condition == null || condition.getMain() == null) {
			condition.setErrorCode("w1101");
			condition.setErrorMessage(MessageHelper.getMessage("w1101"));
			return condition;
		}
		// 2. 获得订单编号列表
		List<StockInOrder> stockInOrders = condition.getMain();
		List<Integer> orderIds = new ArrayList<Integer>();
		Integer orderSize = stockInOrders.size();
		for (int i = 0; i < orderSize; i++) {
			// @@check 重复执行代码：stockInOrders.get(i), 需提取到变量 - Tony
			orderIds.add(stockInOrders.get(i).getOrderId());
		}
		// 3. 获得用户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer operatorId = userSession.getStaffId();
		if (operatorId == null) {
			operatorId = userSession.getUserId();
		}
		// 4. 上架确认
		putawayServie.savePutawayAffirm(tenantId, branchCode, orderIds, operatorId);
		condition.setInfo(MessageHelper.getMessage("i0010"));
		return condition;
	}
}

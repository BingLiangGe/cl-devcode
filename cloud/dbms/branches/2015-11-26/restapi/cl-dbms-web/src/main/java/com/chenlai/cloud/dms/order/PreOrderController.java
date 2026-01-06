/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order;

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

import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.entity.OrderCondition;
import com.chenlai.cloud.dms.order.entity.OrderStatistics;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.chenlai.cloud.dms.util.OrderConditionUtils;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 订单预分拣
 * 
 * @author swing.luo
 */
@RequestMapping("/preorder")
@RestController
public class PreOrderController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IOrderService orderService;

	/**
	 * 预分拣订单
	 *
	 * @param condition jslet传递的查询条件
	 * @return entity静态实体类
	 */
	@RequestMapping(value = "/querysortorder", method = RequestMethod.POST)
	public StaticExchangeEntity<Order> querySortOrder(@RequestBody StaticExchangeEntity<Order> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		StaticExchangeEntity<Order> entity = new StaticExchangeEntity<Order>();
		Map<String, Object> criteriaMap = condition.getSimpleCriteria();
		Map<String, Object> extraInfoMap = new HashMap<String, Object>();
		OrderCondition orderParam = null;
		OrderStatistics statistics = null;
		Integer tenantId = null;
		List<Order> orderList = null;
		try {
			if (criteriaMap == null) {
				entity.setErrorCode("d2000");
				entity.setErrorMessage(MessageHelper.getMessage("d2000"));
				return entity;
			}
			// 处理查询条件
			tenantId = userSession.getTenantId();
			orderParam = OrderConditionUtils.converToCondition(criteriaMap);
			orderParam.setTenantId(tenantId);
			// 查询订单
			orderList = orderService.findOrderList(orderParam);
			// 设置统计信息
			statistics = orderService.findSortStatistics(orderParam);
			extraInfoMap.put("countNum", statistics.getCountNum());
			extraInfoMap.put("unsortNum", statistics.getUnsortNum());
			extraInfoMap.put("successNum", statistics.getSuccessNum());
			extraInfoMap.put("faildNum", statistics.getFaildNum());
			extraInfoMap.put("systemNum", statistics.getSystemNum());
			extraInfoMap.put("manualNum", statistics.getManualNum());
			entity.setMain(orderList);
			entity.setExtraInfo(extraInfoMap);
			return entity;
		} catch (Exception e) {
			log.error("预分拣查询失败", e);
			throw e;
		} finally {
			orderParam = null;
			userSession = null;
			entity = null;
			criteriaMap = null;
			orderParam = null;
			tenantId = null;
			orderList = null;
		}
	}

	/**
	 * 数据统计
	 *
	 * @param condition jslet传递的查询条件
	 * @return entity静态实体类
	 */
	@RequestMapping(value = "/querystatistics", method = RequestMethod.POST)
	public StaticExchangeEntity<OrderStatistics> queryStatistics(@RequestBody StaticExchangeEntity<OrderStatistics> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		StaticExchangeEntity<OrderStatistics> entity = new StaticExchangeEntity<OrderStatistics>();
		Map<String, Object> criteriaMap = condition.getSimpleCriteria();
		Map<String, Object> extraInfoMap = condition.getSimpleCriteria();
		OrderCondition orderParam = null;
		OrderStatistics statistics = null;
		Integer tenantId = null;
		try {
			if (criteriaMap == null) {
				entity.setErrorCode("d2000");
				entity.setErrorMessage(MessageHelper.getMessage("d2000"));
				return entity;
			}
			// 处理查询条件
			tenantId = userSession.getTenantId();
			orderParam = OrderConditionUtils.converToCondition(criteriaMap);
			orderParam.setTenantId(tenantId);
			// 设置统计信息
			statistics = orderService.findSortStatistics(orderParam);
			extraInfoMap.put("countNum", statistics.getCountNum());
			extraInfoMap.put("unsortNum", statistics.getUnsortNum());
			extraInfoMap.put("successNum", statistics.getSuccessNum());
			extraInfoMap.put("faildNum", statistics.getFaildNum());
			extraInfoMap.put("systemNum", statistics.getSystemNum());
			extraInfoMap.put("manualNum", statistics.getManualNum());
			entity.setExtraInfo(extraInfoMap);
			return entity;
		} catch (Exception e) {
			log.error("预分拣查询失败", e);
			throw e;
		} finally {
			orderParam = null;
			userSession = null;
			entity = null;
			criteriaMap = null;
			orderParam = null;
			tenantId = null;
		}
	}

	/**
	 * 修改预分拣网点
	 *
	 * @param condition jslet传递的查询条件
	 * @return entities 静态实体类
	 */
	@RequestMapping(value = "/updatebranch", method = RequestMethod.POST)
	public StaticExchangeEntity<Order> updateSortBranch(@RequestBody StaticExchangeEntity<Order> entities) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		List<Order> orderList = null;
		try {
			orderList = entities.getMain();
			orderService.updateSortBranch(orderList, userSession.getUserId());
			return entities;
		} catch (Exception e) {
			log.error("预分拣查询失败", e);
			throw e;
		} finally {
			orderList = null;
			userSession = null;
		}
	}

	/**
	 * 重新分拣代码
	 *
	 * @param condition jslet传递的查询条件
	 * @return entities 静态实体类
	 */
	@RequestMapping(value = "/resortbranch", method = RequestMethod.POST)
	public StaticExchangeEntity<Order> resortBranch(@RequestBody StaticExchangeEntity<Order> entities) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		List<Order> orderList = null;
		try {
			orderList = entities.getMain();
			orderService.resortBranch(orderList, userSession.getUserId());
			return entities;
		} catch (Exception e) {
			log.error("预分拣查询失败", e);
			throw e;
		} finally {
			orderList = null;
			userSession = null;
		}
	}

}

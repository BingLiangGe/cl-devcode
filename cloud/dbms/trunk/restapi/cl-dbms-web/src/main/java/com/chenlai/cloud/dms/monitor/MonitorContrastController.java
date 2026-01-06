/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.dms.monitor;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.monitor.contrast.entity.ArriveOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.ArriveOrderDetail;
import com.chenlai.cloud.dms.monitor.contrast.entity.DispatchOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.DispatchOrderDetail;
import com.chenlai.cloud.dms.monitor.contrast.entity.ReceiverOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.SenderOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.SenderOrderDetail;
import com.chenlai.cloud.dms.monitor.contrast.entity.SignOrder;
import com.chenlai.cloud.dms.monitor.contrast.entity.SignOrderDetail;
import com.chenlai.cloud.dms.monitor.contrast.service.IMonitorContrastService;
import com.chenlai.cloud.dms.order.OrderController;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 订单货物控制层
 *
 * @author Infi.wang
 */
@RestController
@RequestMapping("monitor/contrast")
public class MonitorContrastController {
	private static Logger logger = LoggerFactory.getLogger(OrderController.class);

	@Autowired
	private IMonitorContrastService montrastContrastService;

	/**
	 * 
	 * 收件监控统计数据
	 *
	 * @param condition 查询条件
	 * @return 订单编号列表
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/receiver/count/find", method = RequestMethod.POST)
	public StaticExchangeEntity findReceiverOrderCount(@RequestBody StaticExchangeEntity condition) {
		// 查询条件不能为空
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer senderCustomerId = 0;
		String customerCode = "";
		Date orderStartTime = null;
		Date orderEndTime = null;
		Date scanStartDate = null;
		Date scanEndDate = null;

		// 1. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		Object senderCustomerIdObj = simpleCriteMap.get("senderCustomerId");
		if (senderCustomerIdObj != null) {
			senderCustomerId = NumberUtils.toInt(senderCustomerIdObj.toString());
		}

		Object customerCodeObj = simpleCriteMap.get("customerCode");
		if (customerCodeObj != null) {
			customerCode = (String) customerCodeObj;
		}

		Object orderTimeObj = simpleCriteMap.get("orderTime");
		if (orderTimeObj != null) {
			List<String> orderTimes = (List<String>) orderTimeObj;
			if (orderTimes != null && orderTimes.size() > 0) {
				orderStartTime = DateUtil.parseISODate(orderTimes.get(0));
				if (orderTimes.size() > 1) {
					orderEndTime = DateUtil.parseISODate(orderTimes.get(1));
				}
			}
		}
		Object scanDateObj = simpleCriteMap.get("scanDate");
		if (scanDateObj != null) {
			List<String> scanTimes = (List<String>) scanDateObj;
			if (scanTimes != null && scanTimes.size() > 0) {
				scanStartDate = DateUtil.parseISODate(scanTimes.get(0));
				if (scanTimes.size() > 1) {
					scanEndDate = DateUtil.parseISODate(scanTimes.get(1));
				}
			}
		}
		// 3. 查询收件监控统计数据
		List<ReceiverOrder> receiverOrders;
		try {
			receiverOrders = montrastContrastService.findReceiverCount(tenantId, senderCustomerId,customerCode, orderStartTime, orderEndTime, 
					scanStartDate,scanEndDate);
			condition.setMain(receiverOrders);
		} catch (SQLException e) {
			condition.setErrorCode("d4001");
			condition.setErrorMessage(MessageHelper.getMessage("d4001"));
			logger.error(MessageHelper.getMessage("d4001"), e);
		}
		return condition;
	}

	/**
	 * 
	 * 收件监控，查询没有在扫描表中存在的订单编号列表
	 *
	 * @param condition 查询条件
	 * @author infi.wang 2015-08-26
	 * @return
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/receiver/onlyorder/orderno/find", method = RequestMethod.POST)
	public StaticExchangeEntity findOrderNosNotTransitBill(@RequestBody StaticExchangeEntity condition) {
		// 判断查询条件是否存在
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer senderCustomerId = null;
		String customerCode = "";
		Date orderStartTime = null;
		Date orderEndTime = null;
		Date scanStartDate = null;
		Date scanEndDate = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		Object senderCustomerIdObj = simpleCriteMap.get("senderCustomerId");
		if (senderCustomerIdObj != null) {
			senderCustomerId = NumberUtils.toInt(senderCustomerIdObj.toString());
		}
		Object customerCodeObj = simpleCriteMap.get("customerCode");
		if (customerCodeObj != null){
			customerCode = (String)customerCodeObj;
		}
		Object createTimeObj = simpleCriteMap.get("createTime");
		if (createTimeObj != null) {
			List<String> createTimes = (List<String>) createTimeObj;
			if (createTimes != null && createTimes.size() > 0) {
				orderStartTime = DateUtil.parseISODate(createTimes.get(0));
				if (createTimes.size() > 1) {
					orderEndTime = DateUtil.parseISODate(createTimes.get(1));
				}
			}
		}
		// 2015-9-29 hardy.cui增加查询条件 客户编号和扫描时间
		Object scanDateObj = simpleCriteMap.get("scanDate");
		if (scanDateObj != null) {
			List<String> scanDates = (List<String>) scanDateObj;
			if (scanDates != null && scanDates.size() > 0) {
				scanStartDate = DateUtil.parseISODate(scanDates.get(0));
				if (scanDates.size() > 1) {
					scanEndDate = DateUtil.parseISODate(scanDates.get(1));
				}
			}
		}
		List<String> orders = montrastContrastService.findOrderNosNotTransitBill(tenantId, senderCustomerId,customerCode, orderStartTime, orderEndTime,
				scanStartDate,scanEndDate);
		condition.setMain(orders);
		return condition;
	}

	/**
	 * 
	 * 签收监控-按扫描监控签收明细数据
	 *
	 * @param condition 查询条件
	 * @author infi.wang 2015-08-27
	 * @return
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/sign/andtransit/detail/find", method = RequestMethod.POST)
	public StaticExchangeEntity findSignAndTransitDetail(@RequestBody StaticExchangeEntity condition) {
		// 判断查询条件是否存在
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String siteCode = null;
		Date scanStartDate = null;
		Date scanEndDate = null;
		String signStatus = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		siteCode = (String) simpleCriteMap.get("siteCode");
		signStatus = (String) simpleCriteMap.get("signStatus");

		Object scanDateObj = simpleCriteMap.get("scanDate");
		if (scanDateObj != null) {
			List<String> scanDates = (List<String>) scanDateObj;
			if (scanDates != null && scanDates.size() > 0) {
				scanStartDate = DateUtil.parseISODate(scanDates.get(0));
				if (scanDates.size() > 1) {
					scanEndDate = DateUtil.parseISODate(scanDates.get(1));
				}
			}
		}
		List<SignOrderDetail> orders = montrastContrastService.findSignAndTransitDetail(tenantId, siteCode, signStatus, scanStartDate, scanEndDate);
		condition.setMain(orders);
		return condition;
	}

	/**
	 * 
	 * 签收监控-按账单监控签收--统计数据
	 *
	 * @param condition 查询条件
	 * @author infi.wang 2015-08-27
	 * @return
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/sign/andaccount/count/find", method = RequestMethod.POST)
	public StaticExchangeEntity findSignAndAccountCount(@RequestBody StaticExchangeEntity condition) {
		// 判断查询条件是否存在
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String nextSiteCode = null;
		Date createStartTime = null;
		Date createEndTime = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		nextSiteCode = (String) simpleCriteMap.get("nextSiteCode");

		Object createTimeObj = simpleCriteMap.get("createTime");
		if (createTimeObj != null) {
			List<String> createTimes = (List<String>) createTimeObj;
			if (createTimes != null && createTimes.size() > 0) {
				createStartTime = DateUtil.parseISODate(createTimes.get(0));
				if (createTimes.size() > 1) {
					createEndTime = DateUtil.parseISODate(createTimes.get(1));
				}
			}
		}
		List<SignOrder> orders = montrastContrastService.findSignAndAccountCount(tenantId, nextSiteCode, createStartTime, createEndTime);
		condition.setMain(orders);
		return condition;
	}

	/**
	 * 到件监控统计数据
	 * 
	 * @author hardy.cui 2015-08-26
	 * @param condition 查询条件
	 * @return 到件扫描统计
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/arrive/count/find", method = RequestMethod.POST)
	public StaticExchangeEntity findArriveOrderCount(@RequestBody StaticExchangeEntity condition) {
		// 查询条件不能为空
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = "";
		Date receiverStartDate = null;
		Date receiverEndDate = null;
		Date arriveStartDate = null;
		Date arriveEndDate = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		Object branchCodeObj = simpleCriteMap.get("branchCode");
		if (branchCodeObj != null) {
			branchCode = (String) branchCodeObj;
		}
		Object receiverDateObj = simpleCriteMap.get("receiverDate");
		if (receiverDateObj != null) {
			List<String> receiverDate = (List<String>) receiverDateObj;
			if (receiverDate != null && receiverDate.size() > 0) {
				receiverStartDate = DateUtil.parseISODate(receiverDate.get(0));
				if (receiverDate.size() > 1) {
					receiverEndDate = DateUtil.parseISODate(receiverDate.get(1));
				}
			}
		}
		Object arriveDateObj = simpleCriteMap.get("arriveDate");
		if (arriveDateObj != null) {
			List<String> arriveDate = (List<String>) arriveDateObj;
			if (arriveDate != null && arriveDate.size() > 0) {
				arriveStartDate = DateUtil.parseISODate(arriveDate.get(0));
				if (arriveDate.size() > 1) {
					arriveEndDate = DateUtil.parseISODate(arriveDate.get(1));
				}
			}
		}
		// 3. 查询到件监控统计数据
		List<ArriveOrder> arriveOrders;
		try {
			arriveOrders = montrastContrastService.findArriveCount(tenantId, branchCode, receiverStartDate, receiverEndDate, arriveStartDate,
					arriveEndDate);
			condition.setMain(arriveOrders);
		} catch (SQLException e) {
			condition.setErrorCode("d4001");
			condition.setErrorMessage(MessageHelper.getMessage("d4001"));
			logger.error(MessageHelper.getMessage("d4001"), e);
		}
		return condition;
	}

	/**
	 * 
	 * 到件监控详情
	 * 
	 * @author hardy.cui 2015-08-26
	 * @param condition 查询条件
	 * @return 到件监控订单扫描明细
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/arrive/count/finddetail", method = RequestMethod.POST)
	public StaticExchangeEntity findArriveDetail(@RequestBody StaticExchangeEntity condition) {
		// 判断查询条件是否存在
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 获得租户id
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// 查询条件集
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		List<ArriveOrderDetail> arriveOrderDetails;
		try {
			arriveOrderDetails = montrastContrastService.findArriveDetail(tenantId, simpleCriteria);
			condition.setMain(arriveOrderDetails);
		} catch (SQLException e) {
			condition.setErrorCode("d4001");
			condition.setErrorMessage(MessageHelper.getMessage("d4001"));
			logger.error(MessageHelper.getMessage("d4001"), e);
		}
		return condition;
	}

	/**
	 * 派件监控统计数据
	 * 
	 * @author hardy.cui 2015-08-27
	 * @param condition 查询条件
	 * @return 派件扫描统计
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/dispatch/count/find", method = RequestMethod.POST)
	public StaticExchangeEntity findDispatchOrderCount(@RequestBody StaticExchangeEntity condition) {
		// 判断查询条件是否存在
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 1.定义查询变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = "";
		Date arriveStartDate = null;
		Date arriveEndDate = null;
		Date dispatchStartDate = null;
		Date dispatchEndDate = null;
		// 2.获取查询内容 登录网点 到件时间段 派件时间段
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		Object branchCodeObj = simpleCriteMap.get("branchCode");
		if (branchCodeObj != null) {
			branchCode = (String) branchCodeObj;
		}
		Object arriveDateObj = simpleCriteMap.get("arriveDate");
		if (arriveDateObj != null) {
			List<String> arriveDate = (List<String>) arriveDateObj;
			if (arriveDate != null && arriveDate.size() > 0) {
				arriveStartDate = DateUtil.parseISODate(arriveDate.get(0));
				if (arriveDate.size() > 1) {
					arriveEndDate = DateUtil.parseISODate(arriveDate.get(1));
				}
			}
		}
		Object dispatchDateObj = simpleCriteMap.get("dispatchDate");
		if (dispatchDateObj != null) {
			List<String> dispatchDate = (List<String>) dispatchDateObj;
			if (dispatchDate != null && dispatchDate.size() > 0) {
				dispatchStartDate = DateUtil.parseISODate(dispatchDate.get(0));
				if (dispatchDate.size() > 1) {
					dispatchEndDate = DateUtil.parseISODate(dispatchDate.get(1));
				}
			}
		}
		// 3派件监控统计数据获取
		List<DispatchOrder> dispatchOrders;
		try {
			dispatchOrders = montrastContrastService.findDispatchCount(tenantId, branchCode, arriveStartDate, arriveEndDate, dispatchStartDate,
					dispatchEndDate);
			condition.setMain(dispatchOrders);
			return condition;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return condition;
	}

	/**
	 * 
	 * 签收监控-按扫描监控签收统计数据
	 *
	 * @param condition 查询条件
	 * @author infi.wang 2015-08-27
	 * @return
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/sign/andtransit/count/find", method = RequestMethod.POST)
	public StaticExchangeEntity findSignAndTransitCount(@RequestBody StaticExchangeEntity condition) {
		// 判断查询条件是否存在
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String siteCode = null;
		Date scanStartDate = null;
		Date scanEndDate = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		siteCode = (String) simpleCriteMap.get("siteCode");

		Object scanDateObj = simpleCriteMap.get("scanDate");
		if (scanDateObj != null) {
			List<String> scanDates = (List<String>) scanDateObj;
			if (scanDates != null && scanDates.size() > 0) {
				scanStartDate = DateUtil.parseISODate(scanDates.get(0));
				if (scanDates.size() > 1) {
					scanEndDate = DateUtil.parseISODate(scanDates.get(1));
				}
			}
		}
		List<SignOrder> orders = montrastContrastService.findSignAndTransitCount(tenantId, siteCode, scanStartDate, scanEndDate);
		condition.setMain(orders);
		return condition;
	}

	/**
	 * 
	 * 派件监控详情
	 * 
	 * @author hardy.cui 2015-08-27
	 * @param condition 查询条件
	 * @return 派件监控订单扫描明细
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/dispatch/count/finddetail", method = RequestMethod.POST)
	public StaticExchangeEntity findDispatchDetail(@RequestBody StaticExchangeEntity condition) {
		// 判断查询条件是否存在
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 获得租户id
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// 查询条件集
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		List<DispatchOrderDetail> dispatchOrderDetails;
		try {
			dispatchOrderDetails = montrastContrastService.findDispatchDetail(tenantId, simpleCriteria);
			condition.setMain(dispatchOrderDetails);
		} catch (SQLException e) {
			condition.setErrorCode("d4001");
			condition.setErrorMessage(MessageHelper.getMessage("d4001"));
			logger.error(MessageHelper.getMessage("d4001"), e);
		}
		return condition;
	}

	/**
	 * 
	 * 发件监控统计数据
	 * 
	 * @author hardy.cui 2015-08-27
	 * @param condition 查询条件
	 * @return 发件监控统计数据
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/sender/count/find", method = RequestMethod.POST)
	public StaticExchangeEntity findSenderCount(@RequestBody StaticExchangeEntity condition) {
		// 查询条件是否为空
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 1.定义查询条件
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String centerBranch = "";
		String arriveBranch = "";
		Date senderStartDate = null;
		Date senderEndDate = null;
		Date arriveStartDate = null;
		Date arriveEndDate = null;

		// 2.获取查询内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		Object centerBranchObj = simpleCriteMap.get("centerBranch");
		if (centerBranchObj != null) {
			centerBranch = (String) centerBranchObj;
		}
		Object arriveBranchchObj = simpleCriteMap.get("arriveBranch");
		if (arriveBranchchObj != null) {
			arriveBranch = (String) arriveBranchchObj;
		}
		Object senderDateObj = simpleCriteMap.get("senderDate");
		if (senderDateObj != null) {
			List<String> senderDate = (List<String>) senderDateObj;
			if (senderDate != null && senderDate.size() > 0) {
				senderStartDate = DateUtil.parseISODate(senderDate.get(0));
				if (senderDate.size() > 1) {
					senderEndDate = DateUtil.parseISODate(senderDate.get(1));
				}
			}
		}
		Object arriveDateObj = simpleCriteMap.get("arriveDate");
		if (arriveDateObj != null) {
			List<String> arriveDate = (List<String>) arriveDateObj;
			if (arriveDate != null && arriveDate.size() > 0) {
				arriveStartDate = DateUtil.parseISODate(arriveDate.get(0));
				if (arriveDate.size() > 1) {
					arriveEndDate = DateUtil.parseISODate(arriveDate.get(1));
				}
			}
		}
		// 3.获得发件监控统计数据
		List<SenderOrder> senderOrders;
		try {
			senderOrders = montrastContrastService.findSenderCount(tenantId, centerBranch, senderStartDate, senderEndDate, arriveBranch,
					arriveStartDate, arriveEndDate);
			condition.setMain(senderOrders);
			return condition;
		} catch (SQLException e) {
			condition.setErrorCode("d4001");
			condition.setErrorMessage(MessageHelper.getMessage("d4001"));
			logger.error(MessageHelper.getMessage("d4001"), e);
		}
		return condition;
	}

	/**
	 * 
	 * 发件监控详情
	 * 
	 * @author hardy.cui 2015-08-28
	 * @param condition 查询条件
	 * @return 派件监控订单扫描明细
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/sender/count/finddetail", method = RequestMethod.POST)
	public StaticExchangeEntity findSenderDetail(@RequestBody StaticExchangeEntity condition) {
		// 判断查询条件是否存在
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d4000");
			condition.setErrorMessage(MessageHelper.getMessage("d4000"));
			return condition;
		}
		// 获得租户id
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// 查询条件集
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		List<SenderOrderDetail> senderOrderDetails;
		try {
			senderOrderDetails = montrastContrastService.findSenderDetail(tenantId, simpleCriteria);
			condition.setMain(senderOrderDetails);
		} catch (SQLException e) {
			condition.setErrorCode("d4001");
			condition.setErrorMessage(MessageHelper.getMessage("d4001"));
			logger.error(MessageHelper.getMessage("d4001"), e);
		}
		return condition;
	}
}

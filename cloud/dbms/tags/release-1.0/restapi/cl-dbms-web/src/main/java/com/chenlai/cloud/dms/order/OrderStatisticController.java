/*
ror * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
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

import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.service.IOrderFeeService;
import com.chenlai.cloud.dms.order.service.IOrderStatisticService;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 用于订单统计相关。控制层
 * 
 * @author infi.wang
 */

@RestController
@RequestMapping("/order/detail")
public class OrderStatisticController {
	private Logger log = LoggerFactory.getLogger(this.getClass());

	private static final Object CUSTOMER_NAME = "D";

	@Autowired
	private IOrderStatisticService orderStatisticService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IOrderFeeService orderFeeService;

	/**
	 * 
	 * 按客户查询客户费用订单明细数据.
	 *
	 * @param entity 动态实体对象，前台传值到后台，并把查询数据添加在该对象中传递给前台
	 * @author infi.wang 2015-09-07
	 * @return 客户费用数据
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/customer/cost/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findOrderDetail(@RequestBody DynamicExchangeEntity entity) {
		// 查询条件不能为空
		if (entity == null || entity.getSimpleCriteria() == null) {
			entity.setErrorCode("d1050");
			entity.setErrorMessage(MessageHelper.getMessage("d1050"));
			return entity;
		}
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();
		List<String> orderNos = null;
		Integer senderCustomerId = null;
		Date startOrderTime = null;
		Date endOrderTime = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = entity.getSimpleCriteria();
		Object senderCustomerIdObj = simpleCriteMap.get("senderCustomerId");
		if (senderCustomerIdObj != null) {
			senderCustomerId = NumberUtils.toInt(senderCustomerIdObj.toString());
		}

		Object orderTimeObj = simpleCriteMap.get("orderTime");
		if (orderTimeObj != null) {
			List<String> orderTimes = (List<String>) orderTimeObj;
			if (orderTimes != null && orderTimes.size() > 0) {
				startOrderTime = DateUtil.parseISODate(orderTimes.get(0));
				if (orderTimes.size() > 1) {
					endOrderTime = DateUtil.parseISODate(orderTimes.get(1));
				}
			}
		}
		// 3. 查询本网点及其子网点
		List<String> branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
		// 4. 查询客户费用明细数据
		List<HashMap<String, Object>> orderFees = orderStatisticService.findOrderDetail(tenantId, orderNos, startOrderTime, endOrderTime,
				senderCustomerId, branchCodes);
		// 5. 把hashMap转成动态实体对象，传递给前台
		if (orderFees != null && orderFees.size() > 0) {
			List<IDynamicEntity> entities = new ArrayList<IDynamicEntity>();
			IDynamicEntity dynamicEntity = null;
			for (Map<String, Object> map : orderFees) {
				dynamicEntity = new DynamicEntity();
				dynamicEntity.putAll(map);
				entities.add(dynamicEntity);
			}
			entity.setMain(entities);
		}
		return entity;
	}

	/**
	 * 
	 * 网点货量统计统计订单明细控制层
	 *
	 * @param condition 查询条件
	 * @author infi.wang
	 * @return 订单编号列表
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/branch/orderdetail", method = RequestMethod.POST)
	public StaticExchangeEntity findBranchOrderDetailInfo(@RequestBody StaticExchangeEntity condition) {
		// 查询条件不能为空
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d0100");
			condition.setErrorMessage(MessageHelper.getMessage("d0100"));
			return condition;
		}
		// 1. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();

		// 2. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Date orderStartTime = null;
		Date orderEndTime = null;
		Integer payMethod = null;
		// 3. 获得查询条件
		// 订单时间
		List<String> orderTimes = (List<String>) simpleCriteMap.get("createTime");
		if (orderTimes != null) {
			String orderStartTimeStr = orderTimes.get(0);
			orderStartTime = DateUtil.parseISODate(orderStartTimeStr);
			if (orderTimes.size() > 1) {
				String orderEndTimeStr = orderTimes.get(1);
				orderEndTime = DateUtil.parseISODate(orderEndTimeStr);
			}
		}
		String receiverBranch = (String) simpleCriteMap.get("receiverBranch");

		// 支付方式
		Object payMethodObj = simpleCriteMap.get("payMethod");
		if (payMethodObj != null) {
			payMethod = NumberUtils.toInt(payMethodObj.toString());
		}
		// 3. 查询订单编号列表
		List<Order> orders = orderStatisticService.findBranchOrderDetailInfo(tenantId, orderStartTime, orderEndTime, receiverBranch, payMethod);
		condition.setMain(orders);
		return condition;
	}

	/**
	 * 
	 * 网点货款统计
	 *
	 * @param condition
	 * @author lance.lin 2015-10-14
	 * @return
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/goodspaymentconllect/orderdetail", method = RequestMethod.POST)
	public StaticExchangeEntity findOrderDetailByDispatchBranch(@RequestBody StaticExchangeEntity condition) {
		// 查询条件不能为空
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d0100");
			condition.setErrorMessage(MessageHelper.getMessage("d0100"));
			return condition;
		}
		// 1. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();

		// 2. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();
		Date orderStartTime = null;
		Date orderEndTime = null;
		Integer payMethod = null;
		List<String> dispatchBranchs = new ArrayList<String>();
		Map<String, Object> param = new HashMap<String, Object>();
		List<IDynamicEntity> orderFees = null;
		// 3. 获得查询条件
		// 订单时间
		List<String> orderTimes = (List<String>) simpleCriteMap.get("orderTime");
		if (orderTimes != null) {
			String orderStartTimeStr = orderTimes.get(0);
			orderStartTime = DateUtil.parseISODate(orderStartTimeStr);
			if (orderTimes.size() > 1) {
				String orderEndTimeStr = orderTimes.get(1);
				orderEndTime = DateUtil.parseISODate(orderEndTimeStr);
			}
		}
		String queryType = (String) simpleCriteMap.get("queryType");
		String dispatchBranch = (String) simpleCriteMap.get("dispatchBranch");
		if (CUSTOMER_NAME.equals(queryType) && dispatchBranch == null) {
			dispatchBranchs = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
		} else {
			dispatchBranchs.add(dispatchBranch);
		}
		// 支付方式
		Object payMethodObj = simpleCriteMap.get("payMethod");
		if (payMethodObj != null) {
			payMethod = NumberUtils.toInt(payMethodObj.toString());
		}
		// 3. 查询订单编号列表
		List<Map<String, Object>> orders = orderStatisticService.findOrderDetailByDispatchBranch(tenantId, orderStartTime, orderEndTime,
				dispatchBranchs, payMethod);
		for (Map<String, Object> orderMap : orders) {
			param.put("tenantId", tenantId);
			param.put("orderNo", orderMap.get("orderNo"));
			// 查找相关费用
			orderFees = orderFeeService.findOrderFeeByNo(param);
			for (Map<String, Object> orderFee : orderFees) {
				Integer feeId = (Integer) orderFee.get("feeId");
				String feeIds = feeId.toString();
				String newfeeId = "feeId" + feeIds;
				BigDecimal amount = (BigDecimal) orderFee.get("amount");
				orderMap.put(newfeeId, amount);
			}
		}
		condition.setMain(orders);
		return condition;
	}
}

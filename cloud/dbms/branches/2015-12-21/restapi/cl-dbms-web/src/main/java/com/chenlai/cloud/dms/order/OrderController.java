/*
ror * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.common.DMSConstant;
import com.chenlai.cloud.dms.order.entity.CustomerPaymentStatistics;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.entity.SignRateStatistics;
import com.chenlai.cloud.dms.order.service.IOrderFeeService;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.BigDecimalUtil;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.ordersetting.IOrderSettingService;

/**
 * 订单模块
 * 
 * @author Vincent.deng
 */

@RestController
@RequestMapping("/order")
public class OrderController {

	@Autowired
	private IOrderService orderService;

	/* 查询方式 */
	private static final String CUSTOMER_NAME = "C";

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IOrderFeeService orderFeeService;

	@Autowired
	private IOrderSettingService orderSettingService;

	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("d0000"), MessageHelper.getMessage("d0001"));
		return success;
	}

	/**
	 * 
	 * 保存和更新订单信息
	 *
	 * @param entity
	 * @return DynamicExchangeEntity
	 * 
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity orderSave(@RequestBody DynamicExchangeEntity entity) {

		// 如果为空
		if (entity.getMain() == null) {
			return entity;
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();
		String creatorCode = userSession.getUserCode();
		String branchCode = userSession.getBranchCode();
		String center = userSession.getSettlementCenter();

		List<Map<String, Object>> feeMapList = new ArrayList<Map<String, Object>>();

		List<? extends IDynamicEntity> map = entity.getMain();
		for (IDynamicEntity iDynamicEntity : map) {
			String orderNo = (String) iDynamicEntity.get("orderNo");
			String backBillNo = (String) iDynamicEntity.get("backBillNo");
			if (iDynamicEntity.inserted()) {
				// 验证订单号是否已存在
				Order orderentity = orderService.findOrderByOrderNo(tenantId, orderNo);
				if (!StringUtils.isEmpty(orderentity.getOrderNo())) {
					entity.setErrorCode("d1000");
					entity.setErrorMessage(MessageHelper.getMessage("d1000"));
					return entity;
				}
				Map<String, Object> tempMap = new HashMap<String, Object>();
				tempMap.put("tenantId", tenantId);
				tempMap.put("backBillNo", backBillNo);
				List<? extends IDynamicEntity> backBillNoentity = orderService.findOrderBackBillNo(tempMap);
				if (backBillNoentity.size() > 0) {
					entity.setErrorCode("d1005");
					entity.setErrorMessage(MessageHelper.getMessage("d1005"));
					return entity;
				}
			}
			iDynamicEntity.put("tenantId", tenantId);
			iDynamicEntity.put("creator", userId);
			iDynamicEntity.put("orderSource", "1");
			iDynamicEntity.put("senderBranch", branchCode);
			iDynamicEntity.put("updateTime", new Date());
			iDynamicEntity.put("state", DMSConstant.ORDER_STATE_ONE);
			iDynamicEntity.put("collectState", 0);
			iDynamicEntity.put("signStatus", 0);
			iDynamicEntity.put("branchCode", branchCode);
			iDynamicEntity.put("belongCenter", center);
			iDynamicEntity.put("creatorCode", creatorCode);

			// 给送货方式与接
			iDynamicEntity.put("shippingMethodId", iDynamicEntity.get("shippingMethodId"));
			iDynamicEntity.put("pickupMethodId", iDynamicEntity.get("pickupMethodId"));

			@SuppressWarnings("unchecked")
			List<String> otherFees = (List<String>) iDynamicEntity.get("otherFee");
			Double totalFee = 0d;
			if (CollectionUtils.isNotEmpty(otherFees)) {
				for (String string : otherFees) {
					String feeId = string.replace("feeId", "");
					Object feedvalue = iDynamicEntity.get(string);
					Map<String, Object> feeMap = new HashMap<String, Object>();
					if (feedvalue != null && !"".equals(feedvalue)) {
						feeMap.put("feeId", feeId);
						feeMap.put("amount", feedvalue);
						feeMap.put("orderNo", orderNo);
						feeMap.put("tenantId", tenantId);
						feeMap.put("branchCode", userSession.getBranchCode());
						feeMapList.add(feeMap);
						// 其他费用合计
						totalFee = BigDecimalUtil.add(totalFee, Double.valueOf(feedvalue.toString()));
					}
				}
				iDynamicEntity.put("otherFee", totalFee);
			} else {
				iDynamicEntity.put("otherFee", 0);
			}

		}

		boolean saveOk = false;
		saveOk = orderService.orderSave(map);

		if (feeMapList.size() > 0) {
			orderService.saveOrderFee(feeMapList);
		}

		if (saveOk) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");
			entity.setExtraInfo(success);
		}
		return entity;
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/findorder", method = RequestMethod.POST)
	public DynamicExchangeEntity findOrder(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		if (simpleCriteria == null) {
			return entity;
		}

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		Map<String, Object> param = new HashMap<String, Object>();

		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		param.put("tenantId", tenantId);
		param.put("branchCode", userSession.getBranchCode());

		String billNos = (String) simpleCriteria.get("orderNo");
		// 存储各个子单号
		List<String> allBillNos = null;
		if (StringUtils.isNotBlank(billNos)) {
			// 实例化数组
			allBillNos = new ArrayList<String>();

			String billNosArr[] = billNos.split("\n");
			for (String billno : billNosArr) {
				if (!billno.equals("")) {
					allBillNos.add(billno);
				}
			}
			param.put("orderNos", allBillNos);
		} else {

			if (simpleCriteria.get("innerCode") != null) {
				String innerCode = (String) simpleCriteria.get("innerCode");
				param.put("innerCode", innerCode);
			}
			if (simpleCriteria.get("senderCustomerId") != null) {
				Integer senderCustomerId = (Integer) simpleCriteria.get("senderCustomerId");
				param.put("senderCustomerId", senderCustomerId);
			}
			if (simpleCriteria.get("dispatchBranch") != null) {
				String dispatchBranch = (String) simpleCriteria.get("dispatchBranch");
				param.put("dispatchBranch", dispatchBranch);
			}
			if (simpleCriteria.get("state") != null) {
				Integer state = (Integer) simpleCriteria.get("state");
				param.put("state", state);
			}
			if (simpleCriteria.get("receiverCustomer") != null) {
				String receiverCustomer = simpleCriteria.get("receiverCustomer").toString();
				param.put("receiverCustomer", receiverCustomer);
			}

			Object paymentObj = simpleCriteria.get("paymentGoods");
			if (paymentObj != null) {
				List<Double> paymentGoods = (List<Double>) paymentObj;
				if (paymentGoods != null && paymentGoods.size() > 0) {
					Object paymentGoodoneObj = paymentGoods.get(0);
					if (paymentGoodoneObj != null && !"".equals(paymentGoodoneObj)) {
						double paymentGoodone = NumberUtils.toDouble(paymentGoodoneObj.toString());
						param.put("paymentGoodone", paymentGoodone);
					}
					if (paymentGoods.size() > 1) {
						Object paymentGoodtwoObj = paymentGoods.get(1);
						if (paymentGoodtwoObj != null && !"".equals(paymentGoodoneObj)) {
							double paymentGoodtwo = NumberUtils.toDouble(paymentGoodtwoObj.toString());
							param.put("paymentGoodtwo", paymentGoodtwo);
						}
					}
				}
			}
			List<String> etds = (List<String>) simpleCriteria.get("createTime");
			if (etds != null && etds.size() > 1) {
				param.put("startTime", DateUtil.parseISODate(etds.get(0)));
				param.put("endTime", DateUtil.parseISODate(etds.get(1)));
			}

		}

		List<IDynamicEntity> orderList = orderService.findOrder(param);
		reEntity.setMain(orderList);
		return reEntity;

	}

	/**
	 * 
	 * 根据订单状态查询（加载未做柜台到件扫描的数据）
	 *
	 * @param condition
	 * @return
	 * @throws ParseException
	 * @author lance.lin
	 */
	@RequestMapping(value = "/findbystate", method = RequestMethod.POST)
	public StaticExchangeEntity<Order> findByState(@RequestBody StaticExchangeEntity<Order> condition) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();

		// 查询用户网点及其子网点
		List<String> branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);

		// 用于填充运单的查询参数
		Order queryOrder = new Order();
		List<Integer> states = new ArrayList<Integer>();
		queryOrder.setTenantId(tenantId);
		states.add(DMSConstant.ORDER_STATE_ONE);
		states.add(DMSConstant.ORDER_STATE_TWO);
		states.add(DMSConstant.ORDER_STATE_THREE);
		queryOrder.setStates(states);
		queryOrder.setBranchCodes(branchCodes);

		List<Order> rows = orderService.findOrder(queryOrder);
		StaticExchangeEntity<Order> orders = new StaticExchangeEntity<Order>();
		orders.setMain(rows);

		return orders;
	}

	/**
	 * 
	 * 根据条件查询订单信息
	 *
	 * @param condition
	 * @return
	 * @throws Exception
	 * @author lance.lin
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "find", method = RequestMethod.POST)
	public StaticExchangeEntity<Order> findOrder(@RequestBody StaticExchangeEntity<Order> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();

		// 查询用户网点及其子网点
		List<String> branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);

		// 查询条件实体类
		Order queryOrder = new Order();
		queryOrder.setTenantId(tenantId);
		queryOrder.setBranchCodes(branchCodes);
		Map<String, Object> simpleCriteriaMap = condition.getSimpleCriteria();
		if (simpleCriteriaMap != null) {
			// 订单编号
			queryOrder.setOrderNo((String) simpleCriteriaMap.get("orderNo"));
			// 客户名称
			queryOrder.setSenderCustomer((String) simpleCriteriaMap.get("senderCustomer"));
			// 分拣网点
			queryOrder.setSortingBranch((String) simpleCriteriaMap.get("sortingBranch"));
			// 分拣日期
			List<String> sortedTime = (List<String>) condition.getSimpleCriteria().get("sortedTime");
			if (sortedTime != null) {
				String startTime = sortedTime.get(0);
				queryOrder.setStartTime(DateUtil.parseISODate(startTime));
				if (sortedTime.size() > 1) {
					String endTime = sortedTime.get(1);
					queryOrder.setEndTime(DateUtil.parseISODate(endTime));
				}
			}
		}
		List<Order> rows = orderService.findOrder(queryOrder);
		StaticExchangeEntity<Order> orders = new StaticExchangeEntity<Order>();
		orders.setMain(rows);
		return orders;
	}

	@RequestMapping(value = "/load", method = RequestMethod.POST)
	public DynamicExchangeEntity findOrderByNo(@RequestBody Map<String, Object> condition) {

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		Map<String, Object> param = new HashMap<String, Object>();

		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		param.put("tenantId", tenantId);
		String orderNo = (String) condition.get("orderNo");

		if (orderNo == null || "".equals(orderNo)) {
			return reEntity;
		}
		param.put("orderNo", orderNo);

		List<IDynamicEntity> orderDetail = orderService.findOrderDetailById(param);

		// 查找相关费用
		List<IDynamicEntity> orderFees = orderFeeService.findOrderFeeByNo(param);

		for (Map<String, Object> iDynamicEntity : orderDetail) {
			for (Map<String, Object> orderFee : orderFees) {
				Integer feeId = (Integer) orderFee.get("feeId");
				String feeIds = feeId.toString();
				String newfeeId = "feeId" + feeIds;
				BigDecimal amount = (BigDecimal) orderFee.get("amount");

				iDynamicEntity.put(newfeeId, amount);
			}
		}
		reEntity.setMain(orderDetail);
		return reEntity;

	}

	/**
	 * 查找项目属性
	 *
	 * @param request
	 * @param
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/queryset", method = RequestMethod.POST)
	public DynamicExchangeEntity query() throws SQLException {

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();
		String boCode = "d_waybill";
		// boolean isEBMS = tenantId == DMSConstant.EBMS_TENANTID;// 判断是否是EBMS的产品
		// if (isEBMS) {
		// boCode = "d_waybill";
		// } else {
		// boCode = "d_odr_order";
		// }
		String businessType = "3";
		// 查找项目字段属性
		List<IDynamicEntity> BizFieldEntity = orderSettingService.findBizField(tenantId, boCode, businessType);

		List<IDynamicEntity> BizFieldEntityCopy = new ArrayList<IDynamicEntity>();
		for (int i = 0, len = BizFieldEntity.size(); i < len; i++) {
			BizFieldEntityCopy.add(null);
		}
		Collections.copy(BizFieldEntityCopy, BizFieldEntity);
		for (Map<String, Object> bizentity : BizFieldEntityCopy) {
			if (bizentity.get("fieldCode").equals("tenantId") || bizentity.get("fieldCode").equals("orderTime")
					|| bizentity.get("fieldCode").equals("creator") || bizentity.get("fieldCode").equals("orderSource")
					|| bizentity.get("fieldCode").equals("state")) {
				BizFieldEntity.remove(bizentity);
			}
		}

		// 查找已保存的订单属性设置
		List<IDynamicEntity> orderSetlist = orderSettingService.findOrderSet(tenantId, userId.toString());

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		List<IDynamicEntity> bizConfig = new ArrayList<IDynamicEntity>();
		if (!orderSetlist.isEmpty()) {
			for (Map<String, Object> bizentity : BizFieldEntity) {
				DynamicEntity entity = new DynamicEntity();
				Integer configId = (Integer) bizentity.get("configId");
				for (Map<String, Object> entitySet : orderSetlist) {
					Integer id = (Integer) entitySet.get("configId");
					if (configId.equals(id)) {
						bizentity.put("trackable", entitySet.get("trackable"));
						bizentity.put("navigational", entitySet.get("navigational"));
					}
					entity.putAll(bizentity);
				}
				Object fieldName = bizentity.get("fieldName");
				if (fieldName != null) {
					bizConfig.add(entity);
				}
			}
			reEntity.setMain(bizConfig);

		} else {
			reEntity.setMain(BizFieldEntity);
		}
		return reEntity;
	}

	/**
	 * 保存项目属性
	 *
	 * @param request
	 * @param
	 * @return DynamicExchangeEntity
	 */

	@RequestMapping(value = "/saveset", method = RequestMethod.POST)
	public DynamicExchangeEntity saveSet(@RequestBody DynamicExchangeEntity entity) {

		// 获得用户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();
		int ownerType = 1;// 目前把设置信息之关联到用户

		List<Map<String, Object>> paramslist = new ArrayList<Map<String, Object>>();
		int change = 0;

		if (entity.getMain() != null) {
			@SuppressWarnings("unchecked")
			List<DynamicEntity> setentityList = (List<DynamicEntity>) entity.getMain();
			for (Map<String, Object> setentity : setentityList) {
				Map<String, Object> params = new HashMap<String, Object>();
				Object configId = setentity.get("configId");
				if (configId != null) {
					int configid = Integer.valueOf(configId.toString());
					params.put("configId", configid);
				}
				Object trackable = setentity.get("trackable");
				if (trackable != null) {
					int trackAble = Integer.valueOf(trackable.toString());
					params.put("trackable", trackAble);
					change++;
				} else {
					int trackAble = 0;
					params.put("trackable", trackAble);
				}
				Object navigational = setentity.get("navigational");
				if (navigational != null) {
					int navigaTional = Integer.valueOf(navigational.toString());
					params.put("navigational", navigaTional);
					change++;
				} else {
					int navigaTional = 0;
					params.put("navigaTional", navigaTional);
				}

				params.put("tenantId", tenantId);
				params.put("userId", userId);
				params.put("ownerType", ownerType);

				paramslist.add(params);
			}
			if (change > 0) {
				orderSettingService.saveOrderSet(tenantId, userId.toString(), paramslist);
			}

		}
		return entity;
	}

	/**
	 * 
	 * 客户货款统计查询
	 * 
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/customerpaymentstatistics/query", method = RequestMethod.POST)
	public StaticExchangeEntity<CustomerPaymentStatistics> paymentquery(@RequestBody StaticExchangeEntity<CustomerPaymentStatistics> entity) {

		if (log.isInfoEnabled()) {
			log.info("客户货款统计");
		}

		if (entity == null || MapUtils.isEmpty(entity.getSimpleCriteria())) {
			throw new CLException("d01002");
		}

		Map<String, Object> criteria = entity.getSimpleCriteria();
		String queryType = (String) criteria.get("queryType");
		Integer senderCustomerId = (Integer) criteria.get("senderCustomerId");
		@SuppressWarnings("unchecked")
		List<String> orderTimes = (List<String>) criteria.get("orderTime");

		if (log.isInfoEnabled()) {
			log.info("客户货款统计参数: senderCustomerId = " + senderCustomerId + " orderTime = " + orderTimes + "quertyType =" + queryType);
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		String innerCode = userSession.getInnerCode();
		// 所属网点集合
		List<String> branchCodes = null;
		CustomerPaymentStatistics customerPaymentStatistics = new CustomerPaymentStatistics();
		customerPaymentStatistics.setTenantId(tenantId);
		customerPaymentStatistics.setCreateBranchCode(branchCode);

		// 处理日期查询参数
		if (orderTimes != null && orderTimes.size() > 1) {
			customerPaymentStatistics.setStartTime(DateUtil.parseISODate(orderTimes.get(0)));
			customerPaymentStatistics.setEndTime(DateUtil.parseISODate(orderTimes.get(1)));
		}
		if (CUSTOMER_NAME.equals(queryType)) {
			customerPaymentStatistics.setQueryType("CUSTOMER");
			customerPaymentStatistics.setSenderCustomerId(senderCustomerId);
			branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
			customerPaymentStatistics.setBranchCodes(branchCodes);
			// 依据网点编码规则，模糊查询所有网点编号，即当前所在网点和所有子网点
			customerPaymentStatistics.setIsLike("yes");
		} else {
			customerPaymentStatistics.setQueryType("DATE");
			customerPaymentStatistics.setSenderCustomerId(senderCustomerId);
			branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
			customerPaymentStatistics.setBranchCodes(branchCodes);
			// 依据网点编码规则，模糊查询所有网点编号，即当前所在网点和所有子网点
			customerPaymentStatistics.setIsLike("yes");
		}
		List<CustomerPaymentStatistics> listCustomerPaymentStatistics = orderService.findCustomerPaymentStatistics(customerPaymentStatistics);
		entity.setMain(listCustomerPaymentStatistics);
		return entity;
	}

	/**
	 * 
	 * 查询订单编号列表
	 *
	 * @param condition 查询条件
	 * @author infi.wang
	 * @return 订单编号列表
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/ordernos/find", method = RequestMethod.POST)
	public StaticExchangeEntity findOrderNos(@RequestBody StaticExchangeEntity condition) {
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
		List<String> criteOrderNos = (List<String>) simpleCriteMap.get("orderNos");
		// 未签收标识
		String unsigned = (String) simpleCriteMap.get("unsigned");

		// 3. 查询订单编号列表
		List<String> orderNos = orderService.findOrderNos(tenantId, criteOrderNos, unsigned);
		condition.setMain(orderNos);
		return condition;
	}

	/**
	 * 
	 * 查询订单编号列表
	 *
	 * @param condition 查询条件
	 * @author infi.wang
	 * @return 订单编号列表
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/detail/find", method = RequestMethod.POST)
	public StaticExchangeEntity findOrderDetailInfo(@RequestBody StaticExchangeEntity condition) {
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
		List<String> orderNos = (List<String>) simpleCriteMap.get("orderNos");
		Integer receiverCustomerId = null;
		Integer senderCustomerId = null;
		Date orderStartTime = null;
		Date orderEndTime = null;
		Integer state = null;
		List<Integer> states = new ArrayList<Integer>();
		String createBranchCode = null;
		Integer payMethod = null;
		String signState = null;
		String dispatchBranch = null;

		// 3. 获得查询条件
		// 收件客户
		Object receiverCustomerIdObj = simpleCriteMap.get("receiverCustomerId");
		if (receiverCustomerIdObj != null) {
			receiverCustomerId = NumberUtils.toInt(receiverCustomerIdObj.toString());
		}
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
		// 状态数组
		states = (List<Integer>) simpleCriteMap.get("states");
		// 状态值
		Object stateObj = simpleCriteMap.get("state");
		if (stateObj != null) {
			state = NumberUtils.toInt(stateObj.toString());
		}
		// 寄件客户
		Object senderCustomerIdObj = simpleCriteMap.get("senderCustomerId");
		if (senderCustomerIdObj != null) {
			senderCustomerId = NumberUtils.toInt(senderCustomerIdObj.toString());
		}
		// 创建网点
		createBranchCode = (String) simpleCriteMap.get("createBranchCode");
		// 支付方式
		Object payMethodObj = simpleCriteMap.get("payMethod");
		if (payMethodObj != null) {
			payMethod = NumberUtils.toInt(payMethodObj.toString());
		}
		// 签收状态
		signState = (String) simpleCriteMap.get("signState");

		// 派件网点
		dispatchBranch = (String) simpleCriteMap.get("dispatchBranch");
		// 货款为空
		Boolean notPaymentGoods = (Boolean) simpleCriteMap.get("notPaymentGoods");
		// 3. 查询订单编号列表
		List<Order> orders = orderService.findOrderDetailInfo(tenantId, orderNos, receiverCustomerId, orderStartTime, orderEndTime, senderCustomerId,
				state, states, createBranchCode, payMethod, signState, dispatchBranch, notPaymentGoods);
		condition.setMain(orders);
		return condition;
	}

	/**
	 * 
	 * 签收率统计查询
	 * 
	 * @param signRateStatistics
	 * @return List<SignRateStatistics>
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/signratestatistics/query", method = RequestMethod.POST)
	public StaticExchangeEntity<SignRateStatistics> signRateStatisticsQuery(@RequestBody StaticExchangeEntity<SignRateStatistics> entity) {

		if (log.isInfoEnabled()) {
			log.info("签收率统计");
		}

		if (entity == null || MapUtils.isEmpty(entity.getSimpleCriteria())) {
			throw new CLException("d01002");
		}

		Map<String, Object> criteria = entity.getSimpleCriteria();
		String queryType = (String) criteria.get("queryType");
		Integer senderCustomerId = (Integer) criteria.get("senderCustomerId");
		Object orderTimeObj = criteria.get("orderTime");

		if (log.isInfoEnabled()) {
			log.info("签收率统计参数: senderCustomerId = " + senderCustomerId + " orderTime = " + orderTimeObj + "quertyType =" + queryType);
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		String innerCode = userSession.getInnerCode();
		// 所属网点集合
		List<String> branchCodes = null;

		SignRateStatistics signRateStatistics = new SignRateStatistics();
		signRateStatistics.setTenantId(tenantId);
		signRateStatistics.setCreateBranchCode(branchCode);
		if (orderTimeObj != null) {
			List<String> orderTimes = (List<String>) orderTimeObj;
			if (orderTimes != null && orderTimes.size() > 0) {
				signRateStatistics.setStartTime(DateUtil.parseISODate(orderTimes.get(0)));
				if (orderTimes.size() > 1) {
					signRateStatistics.setEndTime(DateUtil.parseISODate(orderTimes.get(1)));
				}
			}
		}
		if (CUSTOMER_NAME.equals(queryType)) {
			signRateStatistics.setQueryType("CUSTOMER");
			signRateStatistics.setSenderCustomerId(senderCustomerId);
			branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
			signRateStatistics.setBranchCodes(branchCodes);
			// 依据网点编码规则，模糊查询所有网点编号，即当前所在网点和所有子网点
			signRateStatistics.setIsLike("yes");
		} else {
			signRateStatistics.setQueryType("DATE");
			signRateStatistics.setSenderCustomerId(senderCustomerId);
			branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
			signRateStatistics.setBranchCodes(branchCodes);
			// 依据网点编码规则，模糊查询所有网点编号，即当前所在网点和所有子网点
			signRateStatistics.setIsLike("yes");
		}
		List<SignRateStatistics> listSignRateStatistics = orderService.findSignRateStatistics(signRateStatistics);
		entity.setMain(listSignRateStatistics);
		return entity;
	}

	/**
	 * 查找保价金额 费率
	 *
	 * @param request
	 * @param
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/queryfee", method = RequestMethod.POST)
	public DynamicExchangeEntity queryFee() throws SQLException {

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String settlementCenter = userSession.getSettlementCenter();
		// String feename = "保费";
		String feeCode = "CL4";
		// 查找已保存的订单属性设置
		List<IDynamicEntity> feeList = orderService.queryFee(tenantId, settlementCenter, feeCode);

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(feeList);
		return reEntity;
	}

	/**
	 * 
	 * 根据订单编号查询订单信息
	 *
	 * @param condition
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "findorderbyorderno", method = RequestMethod.POST)
	public StaticExchangeEntity<Order> findOrderByOrderNo(HttpServletRequest request, String orderNo) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();

		// 查询用户网点及其子网点
		List<String> branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);

		// 查询条件实体类
		Order queryOrder = new Order();
		queryOrder.setTenantId(tenantId);
		queryOrder.setOrderNo(orderNo);
		queryOrder.setBranchCodes(branchCodes);

		List<Order> rows = orderService.findOrder(queryOrder);
		StaticExchangeEntity<Order> orders = new StaticExchangeEntity<Order>();
		orders.setMain(rows);
		return orders;
	}

	/**
	 * 
	 * 根据订单号判断订单是否存在
	 *
	 * @param condition
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/findOrderNo", method = RequestMethod.POST)
	public DynamicExchangeEntity findOrderNo(@RequestBody DynamicExchangeEntity entity) {

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		Map<String, Object> param = new HashMap<String, Object>();
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String orderNo = null;
		if (simpleCriteria != null) {
			orderNo = (String) simpleCriteria.get("orderNo");
		}
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		param.put("tenantId", tenantId);

		if (orderNo == null || "".equals(orderNo)) {
			return reEntity;
		}
		param.put("orderNo", orderNo);

		List<IDynamicEntity> orderList = orderService.findOrderNo(param);
		reEntity.setMain(orderList);
		return reEntity;
	}

	/**
	 * 
	 * 根据回单号判断回单号是否存在
	 *
	 * @param condition
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/findOrderBackBillNo", method = RequestMethod.POST)
	public DynamicExchangeEntity findOrderBackBillNo(@RequestBody DynamicExchangeEntity entity) {

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		Map<String, Object> param = new HashMap<String, Object>();

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String backBillNo = null;
		if (simpleCriteria != null) {
			backBillNo = (String) simpleCriteria.get("backBillNo");
		}
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		param.put("tenantId", tenantId);
		param.put("backBillNo", backBillNo);

		List<IDynamicEntity> orderList = orderService.findOrderBackBillNo(param);
		reEntity.setMain(orderList);
		return reEntity;
	}

	/**
	 * 
	 * 取消订单
	 * 
	 * @param entity
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/updateOrder", method = RequestMethod.POST)
	public DynamicExchangeEntity updateOrder(@RequestBody DynamicExchangeEntity entity) {

		// 如果为空
		if (entity.getMain() == null) {
			return entity;
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();

		IDynamicEntity map = entity.getMain().get(0);
		boolean updateOk = false;
		// 删除货款登记判断
		boolean deleteOk = false;
		String orderNo = (String) map.get("orderNo");
		String comments = (String) map.get("comments");
		String comment = (String) map.get("comment");

		if (orderNo != null) {
			map.put("tenantId", tenantId);
			map.put("state", 10);
			if (comments != null) {
				map.put("comments", comments + "(取消原因：" + comment + ")");
			} else {
				map.put("comments", "(取消原因：" + comment + ")");
			}

			updateOk = orderService.updateOrder(map);
			// 2015-9-30 hardy.cui 取消订单同时删除货款登记表相应登记数据(取消状态订单不可以执行网点收款操作)
			deleteOk = orderService.deleteGoodsPayMentCollect(tenantId, orderNo);
		}

		if (updateOk && deleteOk) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");
			entity.setExtraInfo(success);
		}
		return entity;
	}
}

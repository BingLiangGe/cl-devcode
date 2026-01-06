/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.finance;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.accountsheet.entity.AccountSheet;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheetDetail;
import com.chenlai.cloud.dms.accountsheet.entity.BranchShipmentsStatics;
import com.chenlai.cloud.dms.accountsheet.service.IAccountSheetService;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.entity.OrderFee;
import com.chenlai.cloud.dms.order.service.IOrderFeeService;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.chenlai.cloud.dms.signbill.entity.SignBill;
import com.chenlai.cloud.dms.signbill.service.ISignBillService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 网点对账单控制层
 *
 * @author jerry.chen
 */

@RestController
@RequestMapping(value = "/accountsheet")
public class AccountSheetController {

	// private static final Object CUSTOMER_NAME = "C";

	@Autowired
	private IAccountSheetService accountSheetService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IOrderService orderService;

	@Autowired
	private ISignBillService signBillService;

	@Autowired
	private IOrderFeeService orderFeeService;

	private static Logger log = LoggerFactory.getLogger(AccountSheetController.class);

	/**
	 * 
	 * 对账单查询
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> query(@RequestBody StaticExchangeEntity<AccountSheet> entities) {

		if (log.isInfoEnabled()) {
			log.info("网 点对账单 - 查询");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		Map<String, Object> criteria = entities.getSimpleCriteria();
		UserSession sessionUser = UserSessionContext.getSessionContext();

		AccountSheet accountSheet = new AccountSheet();

		String orderNos = (String) criteria.get("orderNos");
		Integer senderBranch = (Integer) criteria.get("senderBranch");
		String receiverDestination = (String) criteria.get("receiverDestination");
		String receiverBranch = (String) criteria.get("receiverBranch");
		String sheetState = (String) criteria.get("sheetState");
		String confirmState = (String) criteria.get("confirmState");
		Integer timeType = (Integer) criteria.get("timeType");// 用来判断使用那个时间查询的
		Integer apDeliveryFeeIsNull = (Integer) criteria.get("apDeliveryFeeIsNull");
		Integer weightIsNull = (Integer) criteria.get("weightIsNull");
		Integer destinationIsNull = (Integer) criteria.get("destinationIsNull");
		Integer senderBranchIsNull = (Integer) criteria.get("senderBranchIsNull");
		Integer sheetQueryType = (Integer) criteria.get("sheetQueryType");// 用来判断是否是网点对账确认的查询
		@SuppressWarnings("unchecked")
		List<String> createTime = (List<String>) criteria.get("createTime");
		@SuppressWarnings("unchecked")
		List<String> etd = (List<String>) criteria.get("etd");

		if (log.isInfoEnabled()) {
			log.info("网点对账单 - 查询参数: senderBranch = " + senderBranch + " receiverDestination = " + receiverDestination + " sheetState = " + sheetState
					+ " createTime = " + createTime + "confirmState =" + confirmState + "timeType =" + timeType + "etd =" + etd);
		}
		Integer tenantId = sessionUser.getTenantId();
		accountSheet.setSheetQueryType(sheetQueryType);
		accountSheet.setTenantId(tenantId);
		Integer isSettlementCenter = sessionUser.getIsSettlementCenter();
		// TODO.1表示本网点是财务中心，要修改成枚举
		// if (isSettlementCenter != 1) {
		accountSheet.setBranchCode(sessionUser.getBranchCode());
		// }

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
		if (StringUtils.isNotBlank(orderNos)) {
			String orderNosArr[] = orderNos.split("\n");
			List<String> conditionOrderNos = new ArrayList<String>();
			for (String orderNo : orderNosArr) {
				if (!conditionOrderNos.contains(orderNo)) {
					conditionOrderNos.add(orderNo);
				}
			}
			accountSheet.setOrderNos(conditionOrderNos);
		} else {
			if (senderBranch != null) {
				accountSheet.setSenderBranch(senderBranch.toString());
			}
			accountSheet.setReceiverDestination(receiverDestination);
			accountSheet.setReceiverBranch(receiverBranch);
			accountSheet.setApDeliveryFeeIsNull(apDeliveryFeeIsNull);
			accountSheet.setWeightIsNull(weightIsNull);
			accountSheet.setDestinationIsNull(destinationIsNull);
			accountSheet.setSenderBranchIsNull(senderBranchIsNull);
			if (StringUtils.isNotBlank(sheetState)) {
				accountSheet.setSheetState(Integer.valueOf(sheetState));
			}
			if (StringUtils.isNotBlank(confirmState)) {
				accountSheet.setConfirmState(Integer.valueOf(confirmState));
			}
			if (createTime != null && createTime.size() > 1) {
				accountSheet.setCreateTimeStart(DateUtil.parseISODate(createTime.get(0)));
				accountSheet.setCreateTimeEnd(DateUtil.parseISODate(createTime.get(1)));
			}

			// 1:订单日期,2:签收日期,3:账单日期
			if (etd != null && etd.size() > 1) {
				Date etdStart = DateUtil.parseISODate(etd.get(0));
				Date etdEnd = DateUtil.parseISODate(etd.get(1));
				if (timeType == 1) {
					accountSheet.setOrdertTmeStart(etdStart);
					accountSheet.setOrdertTmeEnd(etdEnd);
				} else if (timeType == 2) {
					accountSheet.setSignDateStart(etdStart);
					accountSheet.setSignDateEnd(etdEnd);
				} else if (timeType == 3) {
					accountSheet.setCreateTimeStart(etdStart);
					accountSheet.setCreateTimeEnd(etdEnd);
				}
			}
		}

		// TODO 如果订单所属财务中心和操作用户所属财务中心不一样，就要在数据库中添加两天数据，一条是订单财务中心的，一条是用户财务中心的
		String center = sessionUser.getSettlementCenter();
		accountSheet.setCenter(center);
		// 查询条件
		List<AccountSheet> accountSheetCriteria = new ArrayList<AccountSheet>();
		if (isSettlementCenter != 1) {
			accountSheetCriteria.add(accountSheet);
		} else {
			// 1. 查询财务中心和下属财务中心
			List<Branch> centerBranchs = branchService.findCenterAndSubCenter(tenantId, center);
			if (centerBranchs != null && centerBranchs.size() > 0) {
				for (int i = 0, count = centerBranchs.size(); i < count; i++) {
					Branch centerBranch = centerBranchs.get(i);
					String centerBranchCode = centerBranch.getBranchCode();
					// 克隆查询条件
					AccountSheet criteriaAccountSheet = accountSheet.clone();
					criteriaAccountSheet.setCenter(centerBranchCode);
					accountSheetCriteria.add(criteriaAccountSheet);
				}
			}
		}

		List<AccountSheet> accousSheets = accountSheetService.find(accountSheetCriteria);
		Integer settlementType = null;
		for (AccountSheet sheet : accousSheets) {
			// 当支付方式等于到付（1002-到付）时运费就等于到付
			settlementType = sheet.getSettlementType();
			if (settlementType != null && settlementType == AccountSheet.settlementType.SENDPAY.getValue()) {
				sheet.setCollectAmount(sheet.getTotalFreight());
			}
			// 把货款支付类型赋值给虚的货款支付类型（为了给批带功能做判断所用）
			sheet.setPayGoodsMethodFalse(sheet.getPayGoodsMethod());
		}
		entities.setMain(accousSheets);
		return entities;
	}

	/**
	 * 
	 * 保存对账单
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> save(@RequestBody StaticExchangeEntity<AccountSheet> entities) {

		if (log.isInfoEnabled()) {
			log.info("网点对账单 - 保存");
		}

		if (entities == null || entities.getMain() == null || !(entities.getMain().size() > 0)) {
			throw new CLException("d0002");// 参数错误
		}

		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();

		List<AccountSheet> main = entities.getMain();
		Date updateTime = new Date();
		for (AccountSheet sheet : main) {
			sheet.setTenantId(tenantId);
			sheet.setBranchCode(branchCode);
			sheet.setLastModifyTime(updateTime);
			sheet.setLastModifier(sessionUser.getUserId());
			sheet.setLastModifyBranch(sessionUser.getBranchCode());
		}
		accountSheetService.save(main);
		entities.setExtraInfo(getSuccessMap());
		return entities;
	}

	/**
	 * 
	 * 对账批带
	 *
	 * @param entities
	 * @return
	 * @throws SQLException
	 */
	@RequestMapping(value = "/resync", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> reSync(@RequestBody StaticExchangeEntity<AccountSheet> entities) throws SQLException {

		if (log.isInfoEnabled()) {
			log.info("中心对账单 - 批带");
		}

		if (entities == null || entities.getMain() == null || !(entities.getMain().size() > 0)) {
			throw new CLException("d0002");// 参数错误
		}

		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();

		Order order = null;
		List<SignBill> signBills = null;
		List<OrderFee> orderFees = null;
		Integer payGoodsMethodFalse;
		Integer payMethod;
		Integer senderCustomerId = null;
		SignBill signBill = null;
		String signDate = null;
		Double sum;
		for (AccountSheet sheet : entities.getMain()) {

			// 包含订单日期、客户、订单重量、件数、代收货款、付款方式、运输方式、目的地、派件网点、回单备注、其他应收费；
			order = orderService.findOrderByOrderNo(tenantId, sheet.getOrderNo());
			senderCustomerId = order.getSenderCustomerId();
			sheet.setSheetState(1);
			if (sheet.getOrderTime() == null && order.getOrderTime() != null) {
				sheet.setOrderTime(order.getOrderTime());
			}
			if (StringUtils.isBlank(sheet.getSenderBranch()) && senderCustomerId != null) {
				sheet.setSenderBranch(senderCustomerId.toString());
			}
			if (sheet.getWeight() <= 0 && order.getTotalWeight() != null) {
				sheet.setWeight(order.getTotalWeight());
			}
			if (sheet.getQuantity() == null && order.getTotalQuantity() != null) {
				sheet.setQuantity(order.getTotalQuantity());
			}
			if (sheet.getGoodsPayment() <= 0 && order.getPaymentGoods() != null) {
				sheet.setGoodsPayment(order.getPaymentGoods());
			}
			payGoodsMethodFalse = sheet.getPayGoodsMethodFalse();
			payMethod = order.getPayMethod();
			if (payGoodsMethodFalse == null && payMethod != null) {
				sheet.setPayGoodsMethod(payMethod);
			}
			if (sheet.getTransportTypeId() == null) {
				sheet.setTransportTypeId(order.getTransportTypeId());
			}
			if (StringUtils.isBlank(sheet.getReceiverDestination())) {
				sheet.setReceiverDestination(order.getReceiverDestination());
			}
			if (StringUtils.isBlank(sheet.getReceiverBranch())) {
				sheet.setReceiverBranch(order.getDispatchBranch());
			}
			if (StringUtils.isBlank(sheet.getBackBillRemark())) {
				sheet.setBackBillRemark(order.getBackBillRemark());
			}

			// 从签收表中批带签收网点与签收时间
			signBills = signBillService.findSignBillByOrderNo(tenantId, sheet.getOrderNo());
			if (signBills != null && signBills.size() > 0) {
				signBill = signBills.get(0);
				if (StringUtils.isBlank(sheet.getSignBranch())) {
					sheet.setSignBranch(signBill.getSiteCode());
				}
				signDate = signBill.getCreateDate();
				if (sheet.getSignDate() == null && signDate != null) {
					sheet.setSignDate(DateUtil.strToDate(signDate, DateUtil.ISO_DATE_FORMAT));
				}
			}

			// 查询订单其他费用
			orderFees = orderFeeService.getOrderFeeByOrderNo(tenantId, sheet.getOrderNo());
			if (orderFees != null && orderFees.size() > 0) {
				sum = 0d;
				for (OrderFee orderFee : orderFees) {
					if (orderFee.getAmount() != null) {
						sum += orderFee.getAmount();
					}
				}
				if (sheet.getArOtherFee() <= 0 && sum != null) {
					sheet.setArOtherFee(sum);
				}
			}
		}
		return entities;
	}

	/**
	 * 订单分拣网点刷新下一站
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/orderdesttodest", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> orderDestToDest(@RequestBody StaticExchangeEntity<AccountSheet> entities) {

		if (log.isInfoEnabled()) {
			log.info("中心对账单 - 批量刷新-订单分拣网点刷新下一站");
		}

		if (entities == null || entities.getMain() == null || !(entities.getMain().size() > 0)) {
			throw new CLException("d0002");// 参数错误
		}

		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();

		Order order = null;
		for (AccountSheet sheet : entities.getMain()) {
			order = orderService.findOrderByOrderNo(tenantId, sheet.getOrderNo());
			if (StringUtils.isNotBlank(order.getSortingBranch())) {
				sheet.setNextSiteCode(order.getSortingBranch());
			}
		}
		return entities;
	}

	/**
	 * 签收网点刷新下一站
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/branchtonextsite", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> branchToNextSite(@RequestBody StaticExchangeEntity<AccountSheet> entities) {

		if (log.isInfoEnabled()) {
			log.info("中心对账单 - 批量刷新-签收网点刷新下一站");
		}

		if (entities == null || entities.getMain() == null || !(entities.getMain().size() > 0)) {
			throw new CLException("d0002");// 参数错误
		}

		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();

		SignBill signBill = null;
		List<SignBill> signBills = null;
		String siteCode = null;
		for (AccountSheet sheet : entities.getMain()) {
			signBills = signBillService.findSignBillByOrderNo(tenantId, sheet.getOrderNo());
			if (signBills != null && signBills.size() > 0) {
				signBill = signBills.get(0);
				siteCode = signBill.getSiteCode();
				if (StringUtils.isNotBlank(siteCode)) {
					sheet.setNextSiteCode(siteCode);
				}
			}
		}
		return entities;
	}

	/**
	 * 封装成功后返回信息
	 *
	 * @return Map<String, Object>
	 */
	private static Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("d0000"), MessageHelper.getMessage("d0001"));
		return success;
	}

	/**
	 * 
	 * 网点货量统计查询(按网点)
	 * 
	 * @param signRateStatistics
	 * @return List<SignRateStatistics>
	 */

	@RequestMapping(value = "/branchshipmentsstatics/branch", method = RequestMethod.POST)
	public StaticExchangeEntity<BranchShipmentsStatics> branchshipmentsstaticsQueryByBranch(
			@RequestBody StaticExchangeEntity<BranchShipmentsStatics> entity) {

		if (log.isInfoEnabled()) {
			log.info("网点货量统计");
		}

		if (entity == null || MapUtils.isEmpty(entity.getSimpleCriteria())) {
			throw new CLException("d01002");
		}

		Map<String, Object> criteria = entity.getSimpleCriteria();
		String queryType = (String) criteria.get("queryType");
		String receiverBranch = (String) criteria.get("receiverBranch");
		@SuppressWarnings("unchecked")
		List<String> orderTimes = (List<String>) criteria.get("orderTime");

		if (log.isInfoEnabled()) {
			log.info("网点货量统计参数: receiverBranch = " + receiverBranch + " orderTime = " + orderTimes + "quertyType =" + queryType);
		}

		// branchCode集合
		List<String> branchCodes = null;
		UserSession userSession = UserSessionContext.getSessionContext();
		String innerCode = userSession.getInnerCode();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		BranchShipmentsStatics branchShipmentsStatics = new BranchShipmentsStatics();
		branchShipmentsStatics.setTenantId(tenantId);
		branchShipmentsStatics.setReceiverBranch(receiverBranch);
		branchShipmentsStatics.setBranchCode(branchCode);

		// 处理日期查询参数
		if (orderTimes != null && orderTimes.size() > 1) {
			branchShipmentsStatics.setStartTime(DateUtil.parseISODate(orderTimes.get(0)));
			branchShipmentsStatics.setEndTime(DateUtil.parseISODate(orderTimes.get(1)));
		}
		branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
		branchShipmentsStatics.setBranchCodes(branchCodes);

		List<BranchShipmentsStatics> listBranchShipmentsStatics = accountSheetService.findBranchShipmentsStaticsByBranch(branchShipmentsStatics);
		entity.setMain(listBranchShipmentsStatics);
		return entity;
	}

	/**
	 * 
	 * 网点货量统计查询(按日期)
	 * 
	 * @param signRateStatistics
	 * @return List<SignRateStatistics>
	 */

	@RequestMapping(value = "/branchshipmentsstatics/date", method = RequestMethod.POST)
	public StaticExchangeEntity<BranchShipmentsStatics> branchshipmentsstaticsQueryByDate(
			@RequestBody StaticExchangeEntity<BranchShipmentsStatics> entity) {

		if (log.isInfoEnabled()) {
			log.info("网点货量统计");
		}

		if (entity == null || MapUtils.isEmpty(entity.getSimpleCriteria())) {
			throw new CLException("d01002");
		}

		Map<String, Object> criteria = entity.getSimpleCriteria();
		String queryType = (String) criteria.get("queryType");
		String receiverBranch = (String) criteria.get("receiverBranch");
		@SuppressWarnings("unchecked")
		List<String> orderTimes = (List<String>) criteria.get("orderTime");

		if (log.isInfoEnabled()) {
			log.info("网点货量统计参数: receiverBranch = " + receiverBranch + " orderTime = " + orderTimes + "quertyType =" + queryType);
		}
		List<String> branchCodes = null;
		UserSession userSession = UserSessionContext.getSessionContext();
		String innerCode = userSession.getInnerCode();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		BranchShipmentsStatics branchShipmentsStatics = new BranchShipmentsStatics();
		branchShipmentsStatics.setTenantId(tenantId);
		branchShipmentsStatics.setReceiverBranch(receiverBranch);
		branchShipmentsStatics.setBranchCode(branchCode);

		// 处理日期查询参数
		if (orderTimes != null && orderTimes.size() > 1) {
			branchShipmentsStatics.setStartTime(DateUtil.parseISODate(orderTimes.get(0)));
			branchShipmentsStatics.setEndTime(DateUtil.parseISODate(orderTimes.get(1)));
		}

		branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
		branchShipmentsStatics.setBranchCodes(branchCodes);
		List<BranchShipmentsStatics> listBranchShipmentsStatics = accountSheetService.findBranchShipmentsStaticsByDate(branchShipmentsStatics);
		entity.setMain(listBranchShipmentsStatics);
		return entity;
	}

	/**
	 * 
	 * 网点签收查询
	 *
	 * @param condition 查询条件
	 * @return 返回签收数据
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/detail/find", method = RequestMethod.POST)
	public StaticExchangeEntity findAccountSheetDetail(@RequestBody StaticExchangeEntity condition) {
		// 查询条件不能为空
		if (condition == null || condition.getSimpleCriteria() == null) {
			condition.setErrorCode("d1050");
			condition.setErrorMessage(MessageHelper.getMessage("d1050"));
			return condition;
		}
		// 1. 定义查询条件变量
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = null;
		String statustr = null;
		Date createStartTime = null;
		Date createEndTime = null;

		// 2. 获得查询条件的内容
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		branchCode = (String) simpleCriteMap.get("branchCode");
		statustr = (String) simpleCriteMap.get("statustr");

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
		// 3. 查询签收数据
		List<AccountSheetDetail> accountSheetDetails = accountSheetService.findAccountSheetDetail(tenantId, branchCode, createStartTime,
				createEndTime, statustr);
		condition.setMain(accountSheetDetails);
		return condition;
	}

	/**
	 * 订单确认（含批量确认）
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/updatebyorderno", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> updateByorderNo(@RequestBody StaticExchangeEntity<AccountSheet> entities) throws Exception {
		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer userId = sessionUser.getUserId();
		List<AccountSheet> accountSheets = entities.getMain();
		accountSheetService.updateByorderNo(accountSheets, userId);
		return entities;
	}

	/**
	 * 根据账单主键删除
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/deletebysheetid", method = RequestMethod.POST)
	public StaticExchangeEntity<AccountSheet> deleteBySheetId(@RequestBody StaticExchangeEntity<AccountSheet> entities) throws Exception {
		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();
		List<AccountSheet> accountSheets = entities.getMain();
		for (AccountSheet accountSheet : accountSheets) {
			accountSheetService.delete(tenantId, accountSheet.getSheetId());
		}
		return entities;
	}

	/**
	 * 
	 * 柜台到件保存对账数据
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/topiecesscansave", method = RequestMethod.POST)
	public StaticExchangeEntity<Order> toPiecessCanSave(@RequestBody StaticExchangeEntity<Order> entities) {

		if (log.isInfoEnabled()) {
			log.info("网点对账单 - 保存");
		}

		if (entities == null || entities.getMain() == null || !(entities.getMain().size() > 0)) {
			throw new CLException("d0002");// 参数错误
		}

		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		String userCode = sessionUser.getUserCode();
		String settlementCenter = sessionUser.getSettlementCenter();

		List<Order> main = entities.getMain();
		AccountSheet sheet = new AccountSheet();
		Integer senderCustomerId = null;
		Double realWeight = null;
		String orderNo = null;
		Double totalWeight = null;
		for (Order order : main) {
			senderCustomerId = order.getSenderCustomerId();
			realWeight = order.getRealWeight();
			orderNo = order.getOrderNo();
			totalWeight = order.getTotalWeight();
			sheet.setTenantId(tenantId);
			sheet.setBranchCode(branchCode);
			sheet.setOrderNo(orderNo);
			if (senderCustomerId != null) {
				sheet.setSenderBranch(senderCustomerId.toString());
			}
			sheet.setCreateTime(DateUtil.getNow());
			if (totalWeight != null) {
				sheet.setWeight(totalWeight);
			}
			sheet.setQuantity(order.getTotalQuantity());
			sheet.setArOtherFee(order.getOtherFee());
			if (realWeight != null) {
				sheet.setRealWeight(realWeight);
			}
			sheet.setScanner(userCode);
			sheet.setSheetNo(orderNo);

			sheet.setCenter(settlementCenter);
			sheet.setSheetState(AccountSheet.sheetSate.NOTTOTAKE.getValue());
			sheet.setConfirmState(AccountSheet.confirmState.UNCONFIRMED.getValue());
		}
		accountSheetService.add(sheet);
		entities.setExtraInfo(getSuccessMap());
		return entities;
	}
}

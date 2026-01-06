/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.cashinoutconfirm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.tms.backpaid.IBackPaidService;
import com.chenlai.cloud.tms.monthlybillmanage.IMonthlyBillManageService;
import com.chenlai.cloud.tms.monthlybillmanage.MonthlyBill;
import com.chenlai.cloud.tms.sign.Sign;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 网点现金收支确认控制器
 *
 * @author Lance.Lin
 */
@RestController
@RequestMapping(value = "/cashinoutconfirm")
public class CashInoutConfirmController {

	@Autowired
	private ICashInoutConfirmService cashInoutConfirmService;

	@Autowired
	private IBackPaidService backpaidService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IMonthlyBillManageService monthlyBillManageService;

	/**
	 * 保存现金收支列表数据
	 *
	 * @param request
	 * @param entity
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<CashInoutConfirm> save(HttpServletRequest request, @RequestBody StaticExchangeEntity<CashInoutConfirm> entity)
			throws Exception {
		List<CashInoutConfirm> cashInoutConfirmList = entity.getMain();
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Map<String, Object> result = new HashMap<String, Object>();
		for (CashInoutConfirm cashInoutConfirm : cashInoutConfirmList) {
			cashInoutConfirm.setTenantId(sessionUser.getTenantId());
			cashInoutConfirm.setBranchCode(sessionUser.getBranchCode());
			cashInoutConfirm.setCreator(sessionUser.getStaffId());
			cashInoutConfirm.setCreateTime(new Date());
		}
		boolean save = cashInoutConfirmService.save(cashInoutConfirmList);
		if (save == true) {
			result.put("result", "success");
		} else {
			result.put("result", "fail");
		}
		entity.setExtraInfo(result);
		return entity;
	}

	/**
	 * 接货现金支出查询
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 * 
	 * @return main
	 */
	@RequestMapping(value = "/findexpenddelivery", method = RequestMethod.POST)
	public DynamicExchangeEntity findExpendDelivery(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		String startReceiveTimeStr = null;
		Date startReceiveTime = null;
		String endReceiveerTimeStr = null;
		Date endReceiveerTime = null;
		String sureType = null;
		int outType = 0;// 支出类型
		if (simpleCriteria != null) {
			sureType = (String) simpleCriteria.get("prepaidAuditState");
			outType = (Integer) simpleCriteria.get("prepaidPaymethod");
			// 获得接货时间
			@SuppressWarnings("unchecked")
			List<String> departureTime = (List<String>) simpleCriteria.get("createTime");
			if (CollectionUtils.isNotEmpty(departureTime)) {
				startReceiveTimeStr = departureTime.get(0);
				if (StringUtils.isNotEmpty(startReceiveTimeStr)) {
					startReceiveTime = DateUtil.parseISODate(startReceiveTimeStr);
				}
				if (departureTime.size() > 1) {
					endReceiveerTimeStr = departureTime.get(1);
					if (StringUtils.isNotEmpty(endReceiveerTimeStr)) {
						endReceiveerTime = DateUtil.parseISODate(endReceiveerTimeStr);
					}
				}
			}
		}
		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		List<IDynamicEntity> ExpendDeliveryentity = cashInoutConfirmService.findExpendDelivery(outType, sureType, sessionUser.getBranchCode(),
				sessionUser.getTenantId(), startReceiveTime, endReceiveerTime);
		// 过滤金额为0的数

		List<IDynamicEntity> expendDeliveryCopy = new ArrayList<IDynamicEntity>();
		for (int i = 0, len = ExpendDeliveryentity.size(); i < len; i++) {
			expendDeliveryCopy.add(null);
		}
		Collections.copy(expendDeliveryCopy, ExpendDeliveryentity);

		for (Map<String, Object> edentity : expendDeliveryCopy) {
			if (edentity.get("amount") == null || edentity.get("amount").equals("")) {
				ExpendDeliveryentity.remove(edentity);
			}
		}

		List<IDynamicEntity> deliveryCopy = new ArrayList<IDynamicEntity>();
		for (int i = 0, len = ExpendDeliveryentity.size(); i < len; i++) {
			deliveryCopy.add(null);
		}
		Collections.copy(deliveryCopy, ExpendDeliveryentity);

		for (Map<String, Object> deentity : deliveryCopy) {
			Object amount = deentity.get("amount");
			double payamount = Double.parseDouble(amount.toString());
			if (payamount <= 0) {
				ExpendDeliveryentity.remove(deentity);
			}
		}

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(ExpendDeliveryentity);
		return reEntity;
	}

	/**
	 * 接货现金支出确认保存
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 * 
	 * @return main
	 * @throws Exception
	 */
	@RequestMapping(value = "/saveexpenddelivery", method = RequestMethod.POST)
	public DynamicExchangeEntity saveExpendDelivery(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) throws Exception {
		List<? extends IDynamicEntity> cashInoutConfirmList = entity.getMain();
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<CashInoutConfirm> ConfirmList = new ArrayList<CashInoutConfirm>();

		for (Map<String, Object> cashInoutConfirm : cashInoutConfirmList) {
			String billNo = cashInoutConfirm.get("outBillNo").toString();
			int confirmType = (Integer) cashInoutConfirm.get("confirmType");

			Object amount = cashInoutConfirm.get("amount");
			String amounts = String.valueOf(amount);
			Double alamount = Double.parseDouble(amounts);

			CashInoutConfirm confirm = new CashInoutConfirm();

			if (cashInoutConfirm.get("staffId") != null) {
				int staffId = (Integer) cashInoutConfirm.get("staffId");
				confirm.setStaffId(staffId);
			}

			confirm.setConfirmType(confirmType);
			confirm.setAmount(alamount);
			confirm.setBillNo(billNo);
			confirm.setTenantId(sessionUser.getTenantId());
			confirm.setBranchCode(sessionUser.getBranchCode());
			confirm.setCreator(sessionUser.getUserId());
			confirm.setCreateTime(new Date());
			ConfirmList.add(confirm);
		}
		boolean save = cashInoutConfirmService.saveConfirmList(ConfirmList, sessionUser.getBranchCode(), sessionUser.getTenantId());
		if (save == true) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");// 返回送货单号给页面
			entity.setExtraInfo(success);
		}
		return entity;

	}

	/**
	 * 查询签收信息
	 *
	 * @param request
	 * @param entity
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Sign> query(HttpServletRequest request, @RequestBody StaticExchangeEntity<Sign> entity) throws Exception {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Sign sign = new Sign();
		sign.setTenantId(sessionUser.getTenantId());
		// 调用接口查询
		List<Sign> rows = cashInoutConfirmService.findSign(sign);
		entity.setMain(rows);

		return entity;
	}

	/**
	 * 回付现金收入确认查询
	 *
	 * @param entity 对象参数
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querybackpaidcash", method = RequestMethod.POST)
	public DynamicExchangeEntity queryBackPaidCash(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 验证数据
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		// 获取查询条件
		String customerName = (String) simpleCriteria.get("customerName");
		String backPaidListNo = (String) simpleCriteria.get("backPaidListNo");
		Integer state = null;
		if (simpleCriteria.get("verifyState") != null) {
			state = Integer.parseInt(simpleCriteria.get("verifyState").toString());
		}
		String verifyState = null;
		if (state != null) {
			verifyState = String.valueOf(state);
		}

		Date createTimeStart = null;
		Date createTimeEnd = null;
		if (simpleCriteria != null) {
			// 产生时间
			@SuppressWarnings("unchecked")
			List<String> createTime = (List<String>) simpleCriteria.get("createTime");
			if (CollectionUtils.isNotEmpty(createTime)) {
				String createTimeStartStr = createTime.get(0);
				if (StringUtils.isNotEmpty(createTimeStartStr)) {
					createTimeStart = DateUtil.parseISODate(createTimeStartStr);
				}
				if (createTime.size() > 1) {
					String createTimeEndStr = createTime.get(1);
					if (StringUtils.isNotEmpty(createTimeEndStr)) {
						createTimeEnd = DateUtil.parseISODate(createTimeEndStr);
					}
				}
			}
		}
		entity.setMain(backpaidService.findBackPaidCash(sessionUser.getTenantId(), sessionUser.getBranchCode(), customerName, backPaidListNo,
				verifyState, createTimeStart, createTimeEnd));
		return entity;
	}

	/**
	 * 查询回付现金收入寄件客户名称
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querycustomername", method = RequestMethod.POST)
	public DynamicExchangeEntity queryCustomerName(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		List<IDynamicEntity> result = backpaidService.findBackPaidListTheName(sessionUser.getTenantId(), sessionUser.getBranchCode());
		entity.setMain(result);
		return entity;
	}

	/**
	 * 查询回付清单号
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querybackpaidlistno", method = RequestMethod.POST)
	public DynamicExchangeEntity queryBackPaidlistNo(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		List<IDynamicEntity> result = backpaidService.findBackPaidListTheNo(sessionUser.getTenantId(), sessionUser.getBranchCode());
		entity.setMain(result);
		return entity;
	}

	/**
	 * 运单信息查询
	 * 
	 * @param entity
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/querywaybill", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> queryWayBill(@RequestBody StaticExchangeEntity<WayBill> entity, HttpServletRequest request) throws Exception {

		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		String wayBillNo = null;
		List<WayBill> result = null;
		if (entity.getSimpleCriteria() != null && entity.getSimpleCriteria().get("backPaidListNo") != null) {
			wayBillNo = (String) entity.getSimpleCriteria().get("backPaidListNo");
			result = backpaidService.findBackPaidDetailByNo(sessionUser.getTenantId(), wayBillNo);
		} else if (entity.getSimpleCriteria() != null && entity.getSimpleCriteria().get("monthlyBillNo") != null) {
			wayBillNo = (String) entity.getSimpleCriteria().get("monthlyBillNo");
			result = monthlyBillManageService.findMonthlyBillByNo(sessionUser.getTenantId(), wayBillNo);
		}
		entity.setMain(result);
		return entity;
	}

	/**
	 * 收款单信息查询
	 * 
	 * @param entity
	 * @param request
	 * @return
	 * @throws SQLException
	 * @throws Exception
	 */
	@RequestMapping(value = "/querycollectorder", method = RequestMethod.POST)
	public DynamicExchangeEntity queryCollectOrder(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) throws SQLException {

		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		String billNo = null;
		List<IDynamicEntity> result = null;
		if (entity.getSimpleCriteria() != null && entity.getSimpleCriteria().get("backPaidListNo") != null) {
			billNo = (String) entity.getSimpleCriteria().get("backPaidListNo");
			result = backpaidService.findCollectOrderByBillNO(sessionUser.getTenantId(), sessionUser.getBranchCode(), 5, billNo);
		} else if (entity.getSimpleCriteria() != null && entity.getSimpleCriteria().get("monthlyBillNo") != null) {
			billNo = (String) entity.getSimpleCriteria().get("monthlyBillNo");
			result = backpaidService.findCollectOrderByBillNO(sessionUser.getTenantId(), sessionUser.getBranchCode(), 4, billNo);
		}
		entity.setMain(result);
		return entity;
	}

	/**
	 * 收款单新增
	 *
	 * @param entity
	 * @param request
	 * @return
	 * @throws SQLException
	 */
	@RequestMapping(value = "/submit", method = RequestMethod.POST)
	public DynamicExchangeEntity collectOrderSubmit(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) throws Exception {
		List<? extends IDynamicEntity> main = entity.getMain();
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Integer collectType = null;
		for (int i = 0; i < main.size(); i++) {
			IDynamicEntity entitys = main.get(i);
			collectType = (Integer) entitys.get("collectType");
		}
		if (collectType != null && collectType == 4) {
			// 月结现金页面的收款单
			backpaidService.collectOrderSubmit(main, sessionUser.getTenantId(), sessionUser.getBranchCode(), sessionUser.getStaffId(), 4, 4);
		} else {
			// 回付现金页面的收款单
			backpaidService.collectOrderSubmit(main, sessionUser.getTenantId(), sessionUser.getBranchCode(), sessionUser.getStaffId(), 5, 3);
		}
		return entity;
	}

	/**
	 * 获取收款编号
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/get", method = RequestMethod.POST)
	public String getCollectOrderNo(HttpServletRequest request) {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Integer tenantId = sessionUser.getTenantId();

		// 依据单号规则，产生收款单号
		/** modify by jerry.chen date:2015/5/13 **/
		String collectOrderNo = null;
		try {
			DynamicEntity dynamicEntity = new DynamicEntity();
			dynamicEntity.setValue("branchCode", sessionUser.getBranchCode());
			dynamicEntity.setValue("systemDate", new Date());
			collectOrderNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "fin_collectorder", "collectorderno", dynamicEntity);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		}

		return collectOrderNo;
	}

	/**
	 * 查询费用明细
	 *
	 * @param request
	 * @param entity
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/findfee", method = RequestMethod.POST)
	public DynamicExchangeEntity findfee(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		String outBillNo = null;
		int outfeeType = 0;
		if (simpleCriteria != null) {
			outBillNo = (String) simpleCriteria.get("outBillNo");
			outfeeType = (Integer) simpleCriteria.get("outfeeType");
		}
		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		List<IDynamicEntity> feeentity = null;
		try {
			feeentity = cashInoutConfirmService.findfee(outfeeType, sessionUser.getTenantId(), outBillNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(feeentity);
		return reEntity;
	}

	/**
	 * 月结现金收入确认查询
	 *
	 * @param entity 对象参数
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querymonthlybillcash", method = RequestMethod.POST)
	public DynamicExchangeEntity queryMonthlyBillCash(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 验证数据
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		// 获取查询条件
		String customerName = (String) simpleCriteria.get("customerName");
		String monthlyBillNo = (String) simpleCriteria.get("monthlyBillNo");
		Integer verifyState = (Integer) simpleCriteria.get("verifyState");

		Date startTime = null;
		Date endTime = null;
		if (simpleCriteria != null) {
			// 产生时间
			@SuppressWarnings("unchecked")
			List<String> createTime = (List<String>) simpleCriteria.get("createTime");
			if (CollectionUtils.isNotEmpty(createTime)) {
				String createTimeStartStr = createTime.get(0);
				if (StringUtils.isNotEmpty(createTimeStartStr)) {
					startTime = DateUtil.parseISODate(createTimeStartStr);
				}
				if (createTime.size() > 1) {
					String createTimeEndStr = createTime.get(1);
					if (StringUtils.isNotEmpty(createTimeEndStr)) {
						endTime = DateUtil.parseISODate(createTimeEndStr);
					}
				}
			}
		}
		entity.setMain(monthlyBillManageService.findMonthlyBillCash(sessionUser.getTenantId(), sessionUser.getBranchCode(), customerName,
				monthlyBillNo, verifyState + "", startTime, endTime));
		return entity;
	}

	/**
	 * 查询月结现金收入寄件客户名称
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querymonthlybillname", method = RequestMethod.POST)
	public DynamicExchangeEntity queryMonthlyBillName(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		List<IDynamicEntity> result = monthlyBillManageService.findMonthlyBillTheName(sessionUser.getTenantId(), sessionUser.getBranchCode());
		entity.setMain(result);
		return entity;
	}

	/**
	 * 查询月结单号
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querymonthlybillno", method = RequestMethod.POST)
	public DynamicExchangeEntity queryMonthlyBillNo(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		List<IDynamicEntity> result = monthlyBillManageService.findMonthlyBillTheNo(sessionUser.getTenantId(), sessionUser.getBranchCode());
		entity.setMain(result);
		return entity;
	}

	/**
	 * 查询到付现金
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/querytopaycash", method = RequestMethod.POST)
	public DynamicExchangeEntity queryTopayCash(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) throws Exception {
		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		// 页面查询条件
		Map<String, Object> criteria = entity.getSimpleCriteria();
		// 订单查询条件
		WayBill queryWayBill = new WayBill();
		// 租户
		queryWayBill.setTenantId(sessionUser.getTenantId());
		// 只能查当前网店
		queryWayBill.setInnerCode(sessionUser.getInnerCode());
		queryWayBill.setReceiverBranch(sessionUser.getBranchCode());
		if (criteria != null) {
			// 运单号条件
			if (criteria.get("wayBillNo") != null) {
				// 运单编号列表
				String wayBillNos = (String) criteria.get("wayBillNo");
				// 按行分隔
				String arrays[] = wayBillNos.split("\n");
				List<String> conditionWaybillNo = new ArrayList<String>();
				for (String waybillno : arrays) {
					// 判断List集合中是否存再重复
					if (conditionWaybillNo.contains(waybillno)) {
						continue;
					}
					conditionWaybillNo.add(waybillno);
				}
				queryWayBill.setWayBillNos(conditionWaybillNo);
			} else {
				// 时间条件
				if (criteria.get("signDate") != null) {
					List<String> signDates = (List<String>) criteria.get("signDate");
					if (signDates.size() >= 1 && signDates.get(0) != null) {
						queryWayBill.setStartTime(DateUtil.parseISODate(signDates.get(0)));
					}
					if (signDates.size() >= 2 && signDates.get(1) != null) {
						queryWayBill.setEndTime(DateUtil.parseISODate(signDates.get(1)));
					}
				}
				// 状态
				if (criteria.get("state") != null) {
					queryWayBill.setState(Integer.parseInt(criteria.get("state").toString()));
				}
				// 确认状态
				if (criteria.get("collectAuditState") != null) {
					queryWayBill.setCollectAuditState(Integer.parseInt(criteria.get("collectAuditState").toString()));
				}
			}
		}
		DynamicExchangeEntity returnEntity = new DynamicExchangeEntity();
		returnEntity.setMain(cashInoutConfirmService.findTopayCash(Integer.parseInt(criteria.get("confirmType").toString()), queryWayBill));
		return returnEntity;
	}

	/**
	 * 收入确认
	 *
	 * @param entity
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/querycash", method = RequestMethod.POST)
	public DynamicExchangeEntity queryCash(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) throws Exception {
		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		// 页面查询条件
		Map<String, Object> criteria = entity.getSimpleCriteria();
		// 订单查询条件
		WayBill queryWayBill = new WayBill();
		// 租户
		queryWayBill.setTenantId(sessionUser.getTenantId());
		// 只能查当前网点
		queryWayBill.setInnerCode(sessionUser.getInnerCode());
		queryWayBill.setSenderBranch(sessionUser.getBranchCode());
		if (criteria != null) {
			// 运单号条件
			if (criteria.get("wayBillNo") != null) {
				// 运单编号列表
				String wayBillNos = (String) criteria.get("wayBillNo");
				// 按行分隔
				String arrays[] = wayBillNos.split("\n");
				List<String> conditionWaybillNo = new ArrayList<String>();
				for (String waybillno : arrays) {
					// 判断List集合中是否存再重复
					if (conditionWaybillNo.contains(waybillno)) {
						continue;
					}
					conditionWaybillNo.add(waybillno);
				}
				queryWayBill.setWayBillNos(conditionWaybillNo);
			} else {
				// 时间条件
				if (criteria.get("createTime") != null) {
					List<String> createTime = (List<String>) criteria.get("createTime");
					if (createTime.size() >= 1 && createTime.get(0) != null) {
						queryWayBill.setStartTime(DateUtil.parseISODate(createTime.get(0)));
					}
					if (createTime.size() >= 2 && createTime.get(1) != null) {
						queryWayBill.setEndTime(DateUtil.parseISODate(createTime.get(1)));
					}
				}
				// 状态
				if (criteria.get("state") != null) {
					queryWayBill.setState(Integer.parseInt(criteria.get("state").toString()));
				}
				// 确认状态
				if (criteria.get("collectAuditState") != null) {
					queryWayBill.setCollectAuditState(Integer.parseInt(criteria.get("collectAuditState").toString()));
				}
				if (criteria.get("prepaidAuditState") != null) {
					queryWayBill.setPrepaidAuditState(Integer.parseInt(criteria.get("prepaidAuditState").toString()));
				}
				// 支付方式
				if (criteria.get("prepaidPaymethod") != null) {
					queryWayBill.setPrepaidPaymethod(Integer.parseInt(criteria.get("prepaidPaymethod").toString()));
				}
			}
		}
		DynamicExchangeEntity returnEntity = new DynamicExchangeEntity();
		returnEntity.setMain(cashInoutConfirmService.findCash(Integer.parseInt(criteria.get("confirmType").toString()), queryWayBill));
		return returnEntity;
	}

	/**
	 * 获取月结单未核销信息
	 *
	 * @param entity
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/getmonthbillunverifyinfo", method = RequestMethod.POST)
	public DynamicExchangeEntity getMonthBillUnVerifyInfo(HttpServletRequest request,
			@RequestParam(value = "monthlyBillNo", required = true) String monthlyBillNo) throws Exception {
		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		MonthlyBill monthlyBillParams = new MonthlyBill();
		// 租户
		monthlyBillParams.setTenantId(sessionUser.getTenantId());
		// 只能查当前网点
		monthlyBillParams.setBranchCode(sessionUser.getBranchCode());
		monthlyBillParams.setMonthlyBillNo(monthlyBillNo);
		// 未核销
		monthlyBillParams.setVerifyState(MonthlyBill.VERIFY_STATE_UNVERIFY);
		MonthlyBill monthlyBill = monthlyBillManageService.findMonthlyBillInfo(monthlyBillParams);
		DynamicExchangeEntity returnEntity = new DynamicExchangeEntity();
		Map<String, Object> returnMap = new HashMap<>();
		if (monthlyBill != null) {
			returnMap = PropertyUtils.describe(monthlyBill);
		}
		returnEntity.setExtraInfo(returnMap);
		return returnEntity;
	}

	/**
	 * 获取未核销信息
	 *
	 * @param entity
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/getbackpaidlistunverifyinfo", method = RequestMethod.POST)
	public DynamicExchangeEntity getBackPaidListUnVerifyInfo(HttpServletRequest request,
			@RequestParam(value = "backPaidListNo", required = true) String backPaidListNo) throws Exception {
		// 获取会话信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		IDynamicEntity entityParams = new DynamicEntity();
		// 租户
		entityParams.setValue("tenantId", sessionUser.getTenantId());
		// 只能查当前网点
		entityParams.setValue("branchCode", sessionUser.getBranchCode());
		entityParams.setValue("backPaidListNo", backPaidListNo);
		// 未核销
		entityParams.setValue("verifyState", 0);
		Map<String, Object> entity = backpaidService.findBackPaid(entityParams);
		if (entity == null) {
			entity = new HashMap<>();
		}
		DynamicExchangeEntity returnEntity = new DynamicExchangeEntity();
		returnEntity.setExtraInfo(entity);
		return returnEntity;
	}

	/**
	 * 查询 ---根据编号 查询 此编号是否已确认
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 * 
	 * @return main
	 */
	@RequestMapping(value = "/finddeliveryno", method = RequestMethod.POST)
	public DynamicExchangeEntity findDeliveryNo(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		if (simpleCriteria != null) {
			String deliveryNo = (String) simpleCriteria.get("deliveryNo");
			Integer confirmType = (Integer) simpleCriteria.get("confirmType");

			// 从会话中获取租户信息
			SessionUser sessionUser = RedisCacheUtils.getUser(request);
			List<IDynamicEntity> deliveryNoEntity = cashInoutConfirmService.findDeliveryNo(deliveryNo, confirmType, sessionUser.getBranchCode(),
					sessionUser.getTenantId());

			DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
			reEntity.setMain(deliveryNoEntity);
			return reEntity;
		} else {
			return entity;
		}
	}

	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}
}

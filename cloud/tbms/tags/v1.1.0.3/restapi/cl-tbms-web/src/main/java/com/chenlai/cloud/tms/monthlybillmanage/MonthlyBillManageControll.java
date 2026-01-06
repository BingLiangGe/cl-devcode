/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monthlybillmanage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 月结单管理控制类
 * 
 * @author Summer.Wu
 */
@RestController
public class MonthlyBillManageControll {

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private IMonthlyBillManageService monthlyBillManageService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 查询运单
	 *
	 * @param condition - 查询数据
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/monthlybillmanage/findwaybill", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> findWayBill(@RequestBody StaticExchangeEntity<WayBill> condition, HttpServletRequest request) {

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String innerCode = sessionUser.getInnerCode();

		WayBill wayBill = new WayBill();
		wayBill.setTenantId(tenantId);
		wayBill.setInnerCode(innerCode);

		List<WayBill> wayBills = monthlyBillManageService.findWayBills(wayBill, condition);
		StaticExchangeEntity<WayBill> result = new StaticExchangeEntity<WayBill>();
		result.setMain(wayBills);
		return result;
	}

	/**
	 * 保存月结单数据
	 *
	 * @param condition - 保存数据
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/monthlybillmanage/save", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> save(@RequestBody StaticExchangeEntity<WayBill> condition, HttpServletRequest request) {
		Map<String, Object> result = null;
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		int userId = sessionUser.getUserId();
		String branchCode = sessionUser.getBranchCode();
		String innerCode = sessionUser.getInnerCode();

		if (condition != null) {
			if (condition.getMain().size() > 0) {
				try {
					result = monthlyBillManageService.save(tenantId, branchCode, innerCode, userId, condition);
				} catch (Exception e) {
					log.error("月结单保存失败！");
					condition.setErrorMessage(e.getMessage());
					condition.setMain(null);
					return condition;
				}
				condition.setExtraInfo(result);
			} else {
				condition.setErrorMessage("无内容可以保存！");
			}
		}
		return condition;
	}

	/**
	 * 查询月结单-月结单修改
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/monthlybillmanage/findmonthlybillforupdate", method = RequestMethod.POST)
	public StaticExchangeEntity<MonthlyBill> findMonthlyBillForUpdate(@RequestBody StaticExchangeEntity<MonthlyBill> condition,
			HttpServletRequest request) {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();

		List<MonthlyBill> monthlyBills = new ArrayList<MonthlyBill>();
		try {
			monthlyBills = monthlyBillManageService.findMonthlyBillForUpdate(tenantId, branchCode, condition);
		} catch (Exception e) {
			log.error("月结单查询失败！", e.getMessage());
			condition.setInfo("月结单查询失败！");
		}
		StaticExchangeEntity<MonthlyBill> result = new StaticExchangeEntity<MonthlyBill>();
		result.setMain(monthlyBills);
		return result;
	}

	/**
	 * 查询月结单对应的运单集合
	 *
	 * @param condition - 查询数据
	 * @param request
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/monthlybillmanage/findmonthlywaybills", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> findMonthlyBillWayBills(@RequestBody StaticExchangeEntity<WayBill> condition, HttpServletRequest request) {
		StaticExchangeEntity<WayBill> result = new StaticExchangeEntity<WayBill>();
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();

		WayBill wayBill = new WayBill();
		wayBill.setTenantId(tenantId);
		wayBill.setBranchCode(branchCode);
		wayBill.setInnerCode(sessionUser.getInnerCode());

		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
			List<String> wayBillNos = (List<String>) simpleCriteria.get("wayBillNos");
			if (CollectionUtils.isNotEmpty(wayBillNos)) {
				wayBill.setWayBillNos((List<String>) simpleCriteria.get("wayBillNos"));
			} else {
				List<WayBill> wayBills = null;
				result.setMain(wayBills);
				return result;
			}
		}

		List<WayBill> wayBills = monthlyBillManageService.findMonthlyBillWayBills(wayBill);
		result.setMain(wayBills);
		return result;
	}

	/**
	 * 修改月结单
	 *
	 * @param condition - 数据
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/monthlybillmanage/updatemonthlybill", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> updateMonthlyBill(@RequestBody StaticExchangeEntity<WayBill> condition, String monthlyBillNo,
			HttpServletRequest request) {
		Map<String, Object> result = new HashMap<String, Object>();
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		try {
			result = monthlyBillManageService.updateMonthlyBill(tenantId, branchCode, monthlyBillNo, condition);
		} catch (CLException e) {
			log.error("修改月结单失败！");
			condition.setErrorMessage(e.getMessage());
			return condition;
		}
		condition.setExtraInfo(result);
		return condition;
	}

	/**
	 * 查询月结单-月结单核销
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/monthlybillmanage/findmonthlybillforverifycancel", method = RequestMethod.POST)
	public StaticExchangeEntity<MonthlyBill> findMonthlyBillForVerifyCancel(@RequestBody StaticExchangeEntity<MonthlyBill> condition,
			HttpServletRequest request) {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();

		List<MonthlyBill> monthlyBills = new ArrayList<MonthlyBill>();
		try {
			monthlyBills = monthlyBillManageService.findMonthlyBillForVerifyCancel(tenantId, branchCode, condition);
		} catch (Exception e) {
			log.error("月结单查询失败！", e.getMessage());
			condition.setInfo("月结单查询失败！");
		}
		StaticExchangeEntity<MonthlyBill> result = new StaticExchangeEntity<MonthlyBill>();
		result.setMain(monthlyBills);
		return result;
	}

	/**
	 * 查询月结单对应的收款单
	 *
	 * @param condition - 查询数据
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/monthlybillmanage/findcollectororder", method = RequestMethod.POST)
	public DynamicExchangeEntity findMonthlyBillCollectorOrder(@RequestBody DynamicExchangeEntity condition, HttpServletRequest request) {

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();

		String monthlyBillNo = null;
		Integer monthlyBillId = null;

		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
			if (simpleCriteria.get("monthlyBillNo") != null) {
				monthlyBillNo = (String) simpleCriteria.get("monthlyBillNo");
			}
			if (simpleCriteria.get("monthlyBillId") != null) {
				monthlyBillId = Integer.parseInt(simpleCriteria.get("monthlyBillId").toString());
			}
		}

		// String collectType = "2";// 单号类型为月结
		List<DynamicEntity> result = monthlyBillManageService.findCollectorOrderByMonthlyBillNo(tenantId, monthlyBillNo, monthlyBillId);
		condition.setMain(result);
		return condition;
	}

	@RequestMapping(value = "/monthlybillmanage/verifycancel", method = RequestMethod.POST)
	public StaticExchangeEntity<MonthlyBill> verifiyCancelMonthlyBill(@RequestBody StaticExchangeEntity<MonthlyBill> entity,
			HttpServletRequest request) {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		int userId = sessionUser.getUserId();

		List<MonthlyBill> monthlyBills = entity.getMain();
		Object forceCancel = entity.getExtraInfo().get("forceCancel");
		try {
			if (forceCancel == null) {// 判断是否为强制核销
				String hasDiff = entity.getExtraInfo().get("hasDiff").toString();
				monthlyBillManageService.verifyCancelMonthlyBill(tenantId, branchCode, userId, monthlyBills, hasDiff);
			} else {
				monthlyBillManageService.forceVerifyCancelMonthlyBill(tenantId, branchCode, userId, monthlyBills);
			}

		} catch (CLException e) {
			log.error("月结单核销失败！", e.getMessage());
		}
		return entity;
	}
}

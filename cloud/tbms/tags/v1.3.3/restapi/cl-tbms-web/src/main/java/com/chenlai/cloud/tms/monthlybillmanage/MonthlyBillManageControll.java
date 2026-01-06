/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monthlybillmanage;

import java.sql.SQLException;
import java.util.ArrayList;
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

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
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

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	/**
	 * 查询运单
	 *
	 * @param condition - 查询数据
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/monthlybillmanage/findwaybill", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> findWayBill(@RequestBody StaticExchangeEntity<WayBill> condition) {

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();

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
	public StaticExchangeEntity<WayBill> save(@RequestBody StaticExchangeEntity<WayBill> condition) {
		Map<String, Object> result = null;
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		String innerCode = userSession.getInnerCode();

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
	public StaticExchangeEntity<MonthlyBill> findMonthlyBillForUpdate(@RequestBody StaticExchangeEntity<MonthlyBill> condition) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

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
	public StaticExchangeEntity<WayBill> findMonthlyBillWayBills(@RequestBody StaticExchangeEntity<WayBill> condition) {
		StaticExchangeEntity<WayBill> result = new StaticExchangeEntity<WayBill>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		WayBill wayBill = new WayBill();
		wayBill.setTenantId(tenantId);
		wayBill.setBranchCode(branchCode);
		wayBill.setInnerCode(userSession.getInnerCode());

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
	public StaticExchangeEntity<WayBill> updateMonthlyBill(@RequestBody StaticExchangeEntity<WayBill> condition, String monthlyBillNo) {
		Map<String, Object> result = new HashMap<String, Object>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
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
	public StaticExchangeEntity<MonthlyBill> findMonthlyBillForVerifyCancel(@RequestBody StaticExchangeEntity<MonthlyBill> condition) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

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
	public DynamicExchangeEntity findMonthlyBillCollectorOrder(@RequestBody DynamicExchangeEntity condition) {

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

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

	/**
	 * 月结单核销
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/monthlybillmanage/verifycancel", method = RequestMethod.POST)
	public StaticExchangeEntity<MonthlyBill> verifiyCancelMonthlyBill(@RequestBody StaticExchangeEntity<MonthlyBill> entity) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		List<MonthlyBill> monthlyBills = entity.getMain();
		Object forceCancel = entity.getExtraInfo().get("forceCancel");
		try {
			if (forceCancel == null) {
				// 核销
				String hasDiff = entity.getExtraInfo().get("hasDiff").toString();
				monthlyBillManageService.verifyCancelMonthlyBill(tenantId, branchCode, userId, monthlyBills, hasDiff);
			} else {
				// 强制核销
				monthlyBillManageService.forceVerifyCancelMonthlyBill(tenantId, branchCode, userId, monthlyBills);
			}

		} catch (CLException e) {
			log.error("月结单核销失败！", e.getMessage());
		}
		return entity;
	}

	/**
	 * 打印
	 *
	 * @param request
	 * @param condition
	 * @return
	 * @throws SQLException
	 */
	@RequestMapping(value = "/monthlybillmanage/printdata", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody Map<String, Object> condition) throws SQLException {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		try {
			paramsMap.put("monthlyBillNo", condition.get("monthlyBillNo"));
			paramsMap.put("tenantId", tenantId);
			List<IDynamicEntity> backPaidDetailList = dynamicEntityService.find(tenantId, "view_monthlybill", paramsMap);
			reEntity.setMain(backPaidDetailList);
		} catch (Exception e) {
			reEntity.setErrorMessage(e.getMessage());
			reEntity.setMain(null);
			log.error("月结清单打印失败！", e.getMessage());
			return reEntity;
		}
		return reEntity;
	}
}

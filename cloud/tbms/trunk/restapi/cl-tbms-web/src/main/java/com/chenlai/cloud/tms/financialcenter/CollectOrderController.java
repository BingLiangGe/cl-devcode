/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 中心收款管理Controller
 *
 * @author infi.wang
 */
@RestController
@RequestMapping("/collectorder")
public class CollectOrderController {
	@Autowired
	private ICollectOrderService collectOrderService;

	/**
	 *
	 * 查询回付单数据
	 *
	 * @param entity 动态实体对象
	 * @param request HttpServletRequest对象
	 * @return 回付单数据
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(@RequestBody DynamicExchangeEntity entity) {
		// 1. 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		// 2. 中心收款单业务代码
		String collectOrderBoCode = "fin_collectorder";

		String collectOrderNo = collectOrderService.save(tenantId, branchCode, userId, collectOrderBoCode, entity);
		Map<String, Object> info = new HashMap<>();
		info.put("collectOrderNo", collectOrderNo);
		entity.setExtraInfo(info);
		return entity;
	}

	/**
	 *
	 * 查询中心收款单数据
	 *
	 * @param entity 静态对象
	 * @param request HttpServletRequest对象
	 * @return 中心收款数据
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity<CollectOrderStaticEntity> findCollectOrderByCriteria(
			@RequestBody StaticExchangeEntity<CollectOrderStaticEntity> entity) {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		String collectBranch = userSession.getSettlementCenter();

		// 1.如果页面没有传值过来，就抛出异常
		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("8200", MessageHelper.getMessage("t2034"));
		}

		// 2.获取查询条件
		Map<String, Object> simpleCriteriaMap = entity.getSimpleCriteria();

		// 查询时是否包括下级网点编码
		Integer includeChildBranch = 0;

		// detailBranchCode不空时，请求来自于中心收款统计查询
		String branchCode = StringUtils.isEmpty(simpleCriteriaMap.get("detailBranchCode")) ? null : (String) simpleCriteriaMap
				.get("detailBranchCode");
		if (branchCode == null) {
			// 只有中心才有查询功能
			if (userSession.getIsSettlementCenter() == 0) {
				entity.setMain(null);
				return entity;
			}

			branchCode = (String) simpleCriteriaMap.get("branchCode");
		}
		if (branchCode == null) {
			// 默认查询当前网点并显示子网点
			branchCode = userSession.getBranchCode();
			includeChildBranch = 1;
		}

		// 收款编号集合参数
		List<String> collectOrderNos = null;
		String collectOrderNo = (String) simpleCriteriaMap.get("collectOrderNo");
		if (!StringUtils.isEmpty(collectOrderNo)) {
			// 实例化对象
			collectOrderNos = new ArrayList<String>();

			// 拆分收款编号
			String arrays[] = collectOrderNo.split("\n");
			for (String string : arrays) {
				// 判断List集合中是否存再重复
				if (collectOrderNos.contains(string)) {
					continue;
				}
				collectOrderNos.add(string);
			}
		}

		// 查询时间参数
		Date collectTimeStart = new Date();
		Date collectTimeEnd = new Date();
		if (simpleCriteriaMap.get("collectTime") != null) {
			List<String> times = (List<String>) simpleCriteriaMap.get("collectTime");
			if (times.size() > 0) {
				collectTimeStart = DateUtil.parseISODate(times.get(0));
				if (times.size() > 1) {
					collectTimeEnd = DateUtil.parseISODate(times.get(1));
				}
			}
		}
		Integer collectType = simpleCriteriaMap.get("collectType") == null ? 0 : Integer.parseInt(simpleCriteriaMap.get("collectType").toString());
		Integer payMethod = (Integer) simpleCriteriaMap.get("payMethod");

		// 3.执行查询
		List<CollectOrderStaticEntity> collectList = collectOrderService.findCollectOrderByCriteria(userSession.getTenantId(), branchCode,
				includeChildBranch, collectOrderNos, collectType, payMethod, collectTimeStart, collectTimeEnd, collectBranch);
		entity.setMain(collectList);

		return entity;
	}

	/**
	 *
	 * 查询客户数据
	 *
	 * @param entity 动态实体对象
	 * @param request HttpServletRequest对象
	 * @return 客户数据
	 */
	@RequestMapping(value = "/customer/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findCustomerByMonthlyBillAndBackpaid(@RequestBody DynamicEntity entity) {
		DynamicExchangeEntity returnEntity = new DynamicExchangeEntity();
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		returnEntity.setMain(collectOrderService.findCustomerByMonthlyBillAndBackpaid(userSession.getTenantId()));
		return returnEntity;
	}

	/**
	 *
	 * 查询月结单数据
	 *
	 * @param entity 动态实体对象
	 * @param request HttpServletRequest对象
	 * @return 月结单数据
	 */
	@RequestMapping(value = "/monthlybill/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findMonthlyBill(@RequestBody DynamicEntity entity) {
		DynamicExchangeEntity returnEntity = new DynamicExchangeEntity();
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		returnEntity.setMain(collectOrderService.findMonthlyBill(userSession.getTenantId()));
		return returnEntity;
	}

	/**
	 *
	 * 查询月结单数据(中心收款管理核销时找最后一条数据)
	 *
	 * @param monthlyBillNo 月结单号
	 * @return 月结单数据
	 */
	@RequestMapping(value = "/monthlybill/findMonthlyLast", method = RequestMethod.POST)
	public DynamicExchangeEntity findLastMonthlyBill(@RequestParam(value = "monthlyBillNo", required = true) String monthlyBillNo) {
		DynamicExchangeEntity returnEntity = new DynamicExchangeEntity();
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();

		returnEntity.setMain(collectOrderService.findLastMonthlyBill(monthlyBillNo, userSession.getTenantId()));
		return returnEntity;
	}

	/**
	 *
	 * 查询回付单数据(中心收款管理核销时找最后一条数据)
	 *
	 * @param backPaidNo 回付单号
	 * @return 回付单数据
	 */
	@RequestMapping(value = "/monthlybill/findBackPaidLast", method = RequestMethod.POST)
	public DynamicExchangeEntity findLastBackPaid(@RequestParam(value = "backPaidNo", required = true) String backPaidNo) {
		DynamicExchangeEntity returnEntity = new DynamicExchangeEntity();
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();

		returnEntity.setMain(collectOrderService.findLastBackPaid(backPaidNo, userSession.getTenantId()));
		return returnEntity;
	}

	/**
	 *
	 * 查询回付单数据
	 *
	 * @param entity 动态实体对象
	 * @param request HttpServletRequest对象
	 * @return 回付单数据
	 */
	@RequestMapping(value = "/backpaid/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findBackPaid(@RequestBody DynamicEntity entity) {
		DynamicExchangeEntity returnEntity = new DynamicExchangeEntity();
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		returnEntity.setMain(collectOrderService.findBackPaid(userSession.getTenantId()));
		return returnEntity;
	}

	/**
	 *
	 * 查询中心收款单统计数据
	 *
	 * @param entity 动态实体对象
	 * @param request HttpServletRequest对象
	 * @return 回付单数据
	 */
	@RequestMapping(value = "/count/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findOrderCount(@RequestBody DynamicExchangeEntity entity) {
		DynamicExchangeEntity returnEntity = new DynamicExchangeEntity();

		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		returnEntity.setMain(collectOrderService.findOrderCount(userSession.getTenantId(), userSession.getBranchCode(), entity));
		return returnEntity;
	}
}

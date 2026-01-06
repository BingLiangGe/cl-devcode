/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.backpaid;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.tms.waybill.IWayBillService;

/**
 * 回付核消控制器
 * 
 * @author wolf.lang
 */

@RestController
@RequestMapping(value = "/backpaidcancel")
public class BackPaidController {

	@Autowired
	private IBackPaidService backpaidService;

	@Autowired
	private IWayBillService waybillService;

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 验证数据
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		String customerName = null;
		if (simpleCriteria.get("customerName") != null) {
			customerName = simpleCriteria.get("customerName").toString();
		}
		String verifyState = null;
		if (simpleCriteria.get("verifyState") != null) {
			verifyState = simpleCriteria.get("verifyState").toString();
		}

		Date cancelTimeStart = null;
		Date cancelTimeEnd = null;

		Date createTimeStart = null;
		Date createTimeEnd = null;

		if (simpleCriteria != null) { // 对获得的参数进行处理

			List<String> cancelTime = (List<String>) simpleCriteria.get("timeQuery");
			Integer timeQueryType = Integer.parseInt(simpleCriteria.get("timeQueryType").toString());
			if (CollectionUtils.isNotEmpty(cancelTime)) {
				// 对核消时间的处理
				if (timeQueryType == 1) {
					String cancelTimeStartStr = cancelTime.get(0);
					if (StringUtils.isNotEmpty(cancelTimeStartStr)) {
						cancelTimeStart = DateUtil.parseISODate(cancelTimeStartStr);
					}
					if (cancelTime.size() > 1) {
						String cancelTimeEndStr = cancelTime.get(1);
						if (StringUtils.isNotEmpty(cancelTimeEndStr)) {
							cancelTimeEnd = DateUtil.parseISODate(cancelTimeEndStr);
						}
					}
				}
				// 对清单生成时间处理
				if (timeQueryType == 2) {
					String createTimeStartStr = cancelTime.get(0);
					if (StringUtils.isNotEmpty(createTimeStartStr)) {
						createTimeStart = DateUtil.parseISODate(createTimeStartStr);
					}
					if (cancelTime.size() > 1) {
						String createTimeEndStr = cancelTime.get(1);
						if (StringUtils.isNotEmpty(createTimeEndStr)) {
							createTimeEnd = DateUtil.parseISODate(createTimeEndStr);
						}
					}
				}
			}
		}
		entity.setMain(backpaidService.findBackPaidList(sessionUser.getTenantId(), sessionUser.getBranchCode(), customerName, verifyState,
				cancelTimeStart, cancelTimeEnd, createTimeStart, createTimeEnd));
		return entity;
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/querywaybills", method = RequestMethod.POST)
	public DynamicExchangeEntity queryWaybills(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		List<String> waybillNos = null;
		if (simpleCriteria != null) {
			waybillNos = (List<String>) simpleCriteria.get("waybillNos");
		}
		if (CollectionUtils.isNotEmpty(waybillNos)) {
			List<IDynamicEntity> result = waybillService.findWayBills(sessionUser.getTenantId(), waybillNos);
			entity.setMain(result);
		} else {
			entity.setMain(new ArrayList<IDynamicEntity>());
		}
		return entity;
	}

	@RequestMapping(value = "/submit", method = RequestMethod.POST)
	public DynamicExchangeEntity submit(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		List<? extends IDynamicEntity> main = entity.getMain();
		SessionUser user = RedisCacheUtils.getUser(request);

		Object forceCancel = entity.getExtraInfo().get("forceCancel");

		if (forceCancel == null) { // 判断是否为强制核消
			backpaidService.verifySubmit(main, user.getUserId(), user.getBranchCode(), entity.getExtraInfo().get("hasDiff"));
		} else {
			backpaidService.forceVerifySubmit(main, user.getUserId(), user.getBranchCode());
		}
		return entity;
	}

	@RequestMapping(value = "/querycollector", method = RequestMethod.POST)
	public DynamicExchangeEntity queryCollector(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		if (simpleCriteria != null) {
			String backPaidListNo = (String) simpleCriteria.get("backPaidListNo");
			Integer backPaidListId = Integer.parseInt(simpleCriteria.get("backPaidListId").toString());
			List<IDynamicEntity> result = backpaidService.findCollector(sessionUser.getTenantId(), backPaidListNo, backPaidListId);
			entity.setMain(result);
		} else {
			entity.setMain(new ArrayList<IDynamicEntity>());
		}

		return entity;
	}
}

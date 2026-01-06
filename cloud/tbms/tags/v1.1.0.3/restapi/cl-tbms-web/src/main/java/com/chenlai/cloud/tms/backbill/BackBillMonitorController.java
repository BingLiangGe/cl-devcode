/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.backbill;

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
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 回单监控
 * 
 * @author wolf.lang
 */
@RestController
@RequestMapping("/backbillmonitor")
public class BackBillMonitorController {

	@Autowired
	private IBackBillService backBillService;

	@Autowired
	private IBranchService branchService;

	/**
	 * 查询扫描信息
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/branchquery", method = RequestMethod.POST)
	public DynamicExchangeEntity findMonitorInfo(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String branchCodeStr = null;
		String startSenderTimeStr = null;
		Date startSenderTime = null;
		String endSenderTimeStr = null;
		Date endSenderTime = null;
		if (simpleCriteria != null) {
			branchCodeStr = (String) simpleCriteria.get("branchCode");
			// 获得发车时间
			@SuppressWarnings("unchecked")
			List<String> senderTime = (List<String>) simpleCriteria.get("senderTime");
			if (CollectionUtils.isNotEmpty(senderTime)) {
				startSenderTimeStr = senderTime.get(0);
				if (StringUtils.isNotEmpty(startSenderTimeStr)) {
					startSenderTime = DateUtil.parseISODate(startSenderTimeStr);
				}
				if (senderTime.size() > 1) {
					endSenderTimeStr = senderTime.get(1);
					if (StringUtils.isNotEmpty(endSenderTimeStr)) {
						endSenderTime = DateUtil.parseISODate(endSenderTimeStr);
					}
				}
			}
		}

		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<String> branchCode = new ArrayList<String>();
		if (StringUtils.isEmpty(branchCodeStr)) {// 当前登录人的网点即其子网点的编号
			List<Branch> subBranch = branchService.findBranchAndSubBranch(sessionUser.getBranchCode(), sessionUser.getTenantId());// 如果没有输入网点，默认查询当前登录人所在的网点即其子网点的数据
			if (CollectionUtils.isNotEmpty(subBranch)) {
				for (int i = 0, len = subBranch.size(); i < len; i++) {
					branchCode.add(subBranch.get(i).getBranchCode());
				}
			}
		} else {// 用户输入的网点号
			branchCode.add(branchCodeStr);
		}
		List<IDynamicEntity> result = backBillService.findMonitorInfo(sessionUser.getTenantId(), startSenderTime, endSenderTime, branchCode);
		entity.setMain(result);
		return entity;
	}

	@RequestMapping(value = "/midbranchquery", method = RequestMethod.POST)
	public DynamicExchangeEntity findMidMonitorInfo(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String branchCodeStr = null;
		String startSenderTimeStr = null;
		Date startSenderTime = null;
		String endSenderTimeStr = null;
		Date endSenderTime = null;
		if (simpleCriteria != null) {
			branchCodeStr = (String) simpleCriteria.get("branchCode");
			// 获得发车时间
			@SuppressWarnings("unchecked")
			List<String> senderTime = (List<String>) simpleCriteria.get("senderTime");
			if (CollectionUtils.isNotEmpty(senderTime)) {
				startSenderTimeStr = senderTime.get(0);
				if (StringUtils.isNotEmpty(startSenderTimeStr)) {
					startSenderTime = DateUtil.parseISODate(startSenderTimeStr);
				}
				if (senderTime.size() > 1) {
					endSenderTimeStr = senderTime.get(1);
					if (StringUtils.isNotEmpty(endSenderTimeStr)) {
						endSenderTime = DateUtil.parseISODate(endSenderTimeStr);
					}
				}
			}
		}

		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<String> branchCode = new ArrayList<String>();
		if (StringUtils.isEmpty(branchCodeStr)) {// 当前登录人的网点即其子网点的编号
			List<Branch> subBranch = branchService.findBranchAndSubBranch(sessionUser.getBranchCode(), sessionUser.getTenantId());// 如果没有输入网点，默认查询当前登录人所在的网点即其子网点的数据
			if (CollectionUtils.isNotEmpty(subBranch)) {
				for (int i = 0, len = subBranch.size(); i < len; i++) {
					branchCode.add(subBranch.get(i).getBranchCode());
				}
			}
		} else {// 用户输入的网点号
			branchCode.add(branchCodeStr);
		}
		List<IDynamicEntity> result = backBillService.findMidMonitorInfo(sessionUser.getTenantId(), startSenderTime, endSenderTime, branchCode);
		entity.setMain(result);
		return entity;
	}

	/**
	 * 查询详情
	 *
	 * @param entity 传递数据的entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querydetail", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		Integer tenantId = sessionUser.getTenantId();

		List<IDynamicEntity> result = backBillService.findMidBranchBackBill(tenantId, simpleCriteria);
		entity.setMain(result);
		return entity;
	}
}

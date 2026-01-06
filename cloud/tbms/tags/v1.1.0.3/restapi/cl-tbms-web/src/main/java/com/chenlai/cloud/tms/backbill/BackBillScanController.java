/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.backbill;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 回单扫描
 * 
 * @author wolf.lang
 */
@RestController
@RequestMapping("/backbillscan")
public class BackBillScanController {

	@Autowired
	private IBackBillService backBillService;

	/**
	 * 查询扫描信息
	 *
	 * @param paramEntity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findscaninfo", method = RequestMethod.POST)
	public DynamicExchangeEntity findScanInfo(@RequestBody DynamicExchangeEntity paramEntity, HttpServletRequest request) {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		Map<String, Object> simpleCriteria = paramEntity.getSimpleCriteria();

		Object backBillNoObj = simpleCriteria.get("backBillNo");
		String backBillNo = null;
		if (backBillNoObj != null) {
			backBillNo = backBillNoObj.toString();
		}

		Object scanTypeObj = simpleCriteria.get("scanType");
		String scanType = null;
		if (scanTypeObj != null) {
			scanType = scanTypeObj.toString();
		}

		Object receiverNameObj = simpleCriteria.get("receiverName");
		String receiverName = null;
		if (receiverNameObj != null) {
			receiverName = receiverNameObj.toString();
		}

		Object senderCustomerObj = simpleCriteria.get("senderCustomer");
		String senderCustomer = null;
		if (senderCustomerObj != null) {
			senderCustomer = senderCustomerObj.toString();
		}
		Object preOrNextBranchObj = simpleCriteria.get("preOrNextBranch");
		String preOrNextBranch = null;
		if (preOrNextBranchObj != null) {
			preOrNextBranch = preOrNextBranchObj.toString();
		}

		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<IDynamicEntity> result = backBillService.findScanInfo(backBillNo, sessionUser, scanType, receiverName, senderCustomer, preOrNextBranch);

		entity.setMain(result);
		return entity;
	}

	/**
	 * 查询收件客户
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findreceiver", method = RequestMethod.POST)
	public String findReceiver(HttpServletRequest request) {
		String backBillNo = request.getParameter("backBillNo");
		if (StringUtils.isNotEmpty(backBillNo)) {
			// 从会话中获取租户信息
			SessionUser sessionUser = RedisCacheUtils.getUser(request);
			return backBillService.findReceiver(backBillNo, sessionUser.getTenantId());
		} else {
			return "";
		}
	}

	/**
	 * 查询寄件客户
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findsender", method = RequestMethod.POST)
	public String findSender(HttpServletRequest request) {
		String backBillNo = request.getParameter("backBillNo");

		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		return backBillService.findSender(backBillNo, sessionUser.getTenantId());
	}

	/**
	 * 保存
	 *
	 * @param paramEntity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity saveScanInfo(@RequestBody DynamicExchangeEntity paramEntity, HttpServletRequest request) {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		Map<String, Object> extraInfo = new HashMap<String, Object>();
		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		// 返件，收件时，进行backbillno查重
		Map<String, Object> paramsExtraInfo = paramEntity.getExtraInfo();
		if (paramsExtraInfo != null) {
			Object validateObj = paramsExtraInfo.get("validate");
			if (validateObj != null) { // 需要进行查重校验
				List<String> backBillNos = backBillService.validateBackBillNo(paramEntity.getMain(), sessionUser.getTenantId(),
						validateObj.toString());
				if (backBillNos.size() > 0) {
					extraInfo.put("backBillNos", backBillNos);
					paramEntity.setExtraInfo(extraInfo);
					return paramEntity;
				}
			}
		}

		if (backBillService.saveScanInfo(paramEntity, sessionUser)) {
			extraInfo.put("msg", "success");
		} else {
			extraInfo.put("msg", "error");
		}
		entity.setExtraInfo(extraInfo);
		entity.setMain(new ArrayList<IDynamicEntity>());
		return entity;
	}
}

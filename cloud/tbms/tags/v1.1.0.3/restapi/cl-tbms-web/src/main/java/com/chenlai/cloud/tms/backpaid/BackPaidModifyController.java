/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.backpaid;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 回付清单修改控制器
 * 
 * @author wolf.lang
 */

@RestController
@RequestMapping(value = "/backpaidmodify")
public class BackPaidModifyController {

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
		String backPaidListNo = null;
		Date createTimeStart = null;
		Date createTimeEnd = null;

		if (simpleCriteria != null) { // 对获得的参数进行处理
			customerName = (String) simpleCriteria.get("customer");
			backPaidListNo = (String) simpleCriteria.get("backPaidListNo");

			// 对清单生成时间处理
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
		entity.setMain(backpaidService.findBackPaidModifyList(sessionUser.getTenantId(), sessionUser.getBranchCode(), customerName, backPaidListNo,
				createTimeStart, createTimeEnd));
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

	@RequestMapping(value = "/deletewaybill", method = RequestMethod.POST)
	public DynamicExchangeEntity updateWayBill(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		SessionUser user = RedisCacheUtils.getUser(request);
		Map<String, Object> extraInfo = entity.getExtraInfo();
		if (extraInfo != null) {
			String backPaidListNo = null;
			Object backPaidListNoObj = extraInfo.get("backPaidListNo");
			if (backPaidListNoObj != null) {
				backPaidListNo = backPaidListNoObj.toString();
			}

			String wayBillNo = null;
			Object wayBillNoObj = extraInfo.get("wayBillNo");
			if (wayBillNoObj != null) {
				wayBillNo = wayBillNoObj.toString();
			}

			Double backPaidMount = 0.00;
			Object backPaidMountObj = extraInfo.get("backPaidMount");
			if (backPaidMountObj != null) {
				backPaidMount = NumberUtils.toDouble(backPaidMountObj.toString());
			}

			Map<String, Object> result = backpaidService.deleteWayBill(user.getTenantId(), user.getBranchCode(), backPaidListNo, wayBillNo,
					backPaidMount);
			entity.setExtraInfo(result);
		}

		return entity;
	}

	@RequestMapping(value = "/addwaybill", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> addWayBill(@RequestBody StaticExchangeEntity<WayBill> entity, HttpServletRequest request) {
		Map<String, Object> result = new HashMap<String, Object>();
		SessionUser user = RedisCacheUtils.getUser(request);
		Map<String, Object> extraInfo = entity.getExtraInfo();
		if (extraInfo != null) {
			String backPaidListNo = null;
			Object backPaidListNoObj = extraInfo.get("backPaidListNo");
			if (backPaidListNoObj != null) {
				backPaidListNo = backPaidListNoObj.toString();
			}

			List<WayBill> waybillData = entity.getMain();
			try {
				result = backpaidService.addWayBill(user.getTenantId(), user.getBranchCode(), backPaidListNo, waybillData);
			} catch (CLException e) {
				entity.setErrorMessage(e.getMessage());
				return entity;
			}
			entity.setExtraInfo(result);
		}
		return entity;
	}
}

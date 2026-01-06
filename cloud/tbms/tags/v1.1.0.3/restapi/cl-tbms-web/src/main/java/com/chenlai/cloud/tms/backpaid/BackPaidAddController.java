/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.backpaid;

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
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.tms.waybill.IWayBillService;

/**
 * 生成回付清单控制器
 * 
 * @author wolf.lang
 */

@RestController
@RequestMapping(value = "/backpaidadd")
public class BackPaidAddController {

	@Autowired
	private IBackPaidService backpaidService;

	@Autowired
	private IWayBillService waybillService;

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/findwaybills", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		// 验证数据
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		// 从会话中获取租户信息
		Date sendTimeStart = null;
		Date sendTimeEnd = null;
		String customerName = null;
		String billNo = null;
		String queryType = null;
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		if (simpleCriteria != null) {
			customerName = (String) simpleCriteria.get("customer");
			billNo = (String) simpleCriteria.get("billNo");
			queryType = (String) simpleCriteria.get("queryType");

			if (simpleCriteria != null) { // 对获得的参数进行处理
				// 对寄件时间处理
				List<String> sendDate = (List<String>) simpleCriteria.get("sendDate");
				if (CollectionUtils.isNotEmpty(sendDate)) {
					String sendDateStartStr = sendDate.get(0);
					if (StringUtils.isNotEmpty(sendDateStartStr)) {
						sendTimeStart = DateUtil.parseISODate(sendDateStartStr);
					}
					if (sendDate.size() > 1) {
						String sendDateTimeEndStr = sendDate.get(1);
						if (StringUtils.isNotEmpty(sendDateTimeEndStr)) {
							sendTimeEnd = DateUtil.parseISODate(sendDateTimeEndStr);
						}
					}
				}
			}
		}
		entity.setMain(backpaidService.findWaybills(sessionUser.getTenantId(), sessionUser.getInnerCode(), billNo, queryType, customerName,
				sendTimeStart, sendTimeEnd));

		return entity;
	}

	@RequestMapping(value = "/submit", method = RequestMethod.POST)
	public DynamicExchangeEntity submit(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) {
		List<? extends IDynamicEntity> main = entity.getMain();
		SessionUser user = RedisCacheUtils.getUser(request);
		Map<String, Object> result = null;
		try {
			result = backpaidService.createBackPaidList(main, user.getTenantId(), user.getUserId(), user.getBranchCode());
		} catch (CLException e) {
			entity.setErrorMessage(e.getMessage());
			entity.setMain(null);
			return entity;
		}

		entity.setExtraInfo(result);
		return entity;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.backpaid;

import java.sql.SQLException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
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
	private IDynamicEntityService dynamicEntityService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IWayBillService waybillService;

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/findwaybills", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity) {
		// 验证数据
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		// 从会话中获取租户信息
		Date sendTimeStart = null;
		Date sendTimeEnd = null;
		String customerName = null;
		String billNo = null;
		String queryType = null;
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
		UserSession userSession = UserSessionContext.getSessionContext();
		entity.setMain(backpaidService.findWaybills(userSession.getTenantId(), userSession.getInnerCode(), billNo, queryType, customerName,
				sendTimeStart, sendTimeEnd));

		return entity;
	}

	@RequestMapping(value = "/submit", method = RequestMethod.POST)
	public DynamicExchangeEntity submit(@RequestBody DynamicExchangeEntity entity) {
		List<? extends IDynamicEntity> main = entity.getMain();
		UserSession userSession = UserSessionContext.getSessionContext();
		Map<String, Object> result = null;
		try {
			result = backpaidService.createBackPaidList(main, userSession.getTenantId(), userSession.getUserId(), userSession.getBranchCode());
		} catch (CLException e) {
			entity.setErrorMessage(e.getMessage());
			entity.setMain(null);
			return entity;
		}

		entity.setExtraInfo(result);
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
	@RequestMapping(value = "/printdata", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody Map<String, Object> condition) throws SQLException {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		try {
			paramsMap.put("backPaidListNo", condition.get("backPaidListNo"));
			paramsMap.put("tenantId", tenantId);
			List<IDynamicEntity> backPaidDetailList = dynamicEntityService.find(tenantId, "view_backpaid", paramsMap);
			reEntity.setMain(backPaidDetailList);
		} catch (CLException e) {
			reEntity.setErrorMessage(e.getMessage());
			reEntity.setMain(null);
			log.error("回付清单打印失败！", e.getMessage());
			return reEntity;
		}

		return reEntity;
	}
}

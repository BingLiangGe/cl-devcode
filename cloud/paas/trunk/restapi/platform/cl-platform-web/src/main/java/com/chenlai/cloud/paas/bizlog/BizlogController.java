/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizlog;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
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

import com.chenlai.cloud.paas.auth.AuthenticationImpl;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 操作日志controller
 *
 * @author vincent.deng
 */

@RestController
@RequestMapping("/bizlog")
public class BizlogController {

	@Autowired
	private IBizLogService bizLogService;

	private static Logger logger = LoggerFactory.getLogger(AuthenticationImpl.class);

	/**
	 * 查找操作日志
	 *
	 * @param templateId
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findbizlog", method = RequestMethod.POST)
	public DynamicExchangeEntity findBizLog(@RequestBody DynamicExchangeEntity entity) {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		if (simpleCriteria.isEmpty()) {
			return reEntity;
		}

		Map<String, Object> map = new HashMap<String, Object>();

		String boCode = (String) simpleCriteria.get("boCode");
		String operatorId = (String) simpleCriteria.get("operatorId");
		String action = (String) simpleCriteria.get("action");

		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) simpleCriteria.get("operateTime");
		if (etds != null && etds.size() > 1) {
			map.put("startTime", DateUtil.parseISODate(etds.get(0)));
			map.put("endTime", DateUtil.parseISODate(etds.get(1)));
		}

		map.put("action", action);
		map.put("operatorId", operatorId);
		map.put("boCode", boCode);
		map.put("tenantId", tenantId);

		List<IDynamicEntity> bizLogList = null;
		try {
			logger.info("start find bizlog");

			bizLogList = bizLogService.findBizLog(map);

			logger.info("find bizlog success");
		} catch (SQLException e) {
			logger.error("查找操作日志出错", e);

		}

		reEntity.setMain(bizLogList);

		return reEntity;
	}

	/**
	 * 查找操作日志详情
	 *
	 * @param templateId
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findBizLogDetail", method = RequestMethod.POST)
	public DynamicExchangeEntity findBizLogDetail(@RequestBody DynamicExchangeEntity entity) {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		if (simpleCriteria.isEmpty()) {
			return reEntity;
		}

		Integer logId = (Integer) simpleCriteria.get("logId");

		String operatetime = (String) simpleCriteria.get("operateTime");
		Date operateTime = DateUtil.parseISODate(operatetime);

		String boCode = (String) simpleCriteria.get("boCode");

		List<IDynamicEntity> bizLogList = new ArrayList<IDynamicEntity>();

		try {
			bizLogList = bizLogService.findBizLogDetail(logId, tenantId, operateTime, boCode);
		} catch (SQLException e) {
			logger.error("查找操作日志失败！", e);
		}

		reEntity.setMain(bizLogList);

		return reEntity;
	}

	/**
	 * 操作日志---删除
	 *
	 * @param logId
	 * @return result
	 */
	@RequestMapping(value = "/deletebizlog", method = RequestMethod.POST)
	public DynamicExchangeEntity deleteGoodsPaymentCollect(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> extraInfo = entity.getExtraInfo();

		Integer logId = null;
		if (extraInfo != null) {
			logId = (Integer) extraInfo.get("logId");
		}
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		boolean deleteok = false;
		try {
			logger.info("start delete bizlog");

			deleteok = bizLogService.deleteBizLog(logId, userSession.getTenantId());

			logger.info("delete bizlog success");
		} catch (Exception e) {
			logger.error("删除操作日志出错", e);

		}
		if (deleteok) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");
			entity.setExtraInfo(success);
		}
		return entity;
	}

	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}
}

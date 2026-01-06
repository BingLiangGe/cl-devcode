/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.versionmanagement;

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

import com.chenlai.cloud.boss.versionmanagement.entity.VersionManagement;
import com.chenlai.cloud.boss.versionmanagement.service.IVersionManagementService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 版本管理控制类
 * 
 * @author abin.ge
 */
@RestController
@RequestMapping("/versionmanagement")
public class VersionManagmentController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IVersionManagementService versionManagementService;

	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity<VersionManagement> find(@RequestBody StaticExchangeEntity<VersionManagement> condition) {

		if (log.isInfoEnabled()) {
			log.info("版本 - 查询");
		}

		if (condition == null || condition.getSimpleCriteria() == null) {
			throw new CLException("b0004");// 参数错误！
		}

		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();

		// 版本名称
		String productName = (String) simpleCriteria.get("productName");
		// 版本号
		String versionNo = (String) simpleCriteria.get("versionNo");
		Date startTime = null;
		Date endTime = null;

		if (simpleCriteria.get("publishTime") != null) {
			@SuppressWarnings("unchecked")
			List<String> publisTimes = (List<String>) simpleCriteria.get("publishTime");
			if (publisTimes != null && publisTimes.size() > 0) {
				startTime = DateUtil.parseISODate(publisTimes.get(0));
				if (publisTimes.size() > 1) {
					endTime = DateUtil.parseISODate(publisTimes.get(1));
				}
			}
		}
		VersionManagement versionManagement = new VersionManagement();
		versionManagement.setProductName(productName);
		versionManagement.setVersionNo(versionNo);
		versionManagement.setStartTime(startTime);
		versionManagement.setEndTime(endTime);
		List<VersionManagement> versionManagements = versionManagementService.find(versionManagement);
		condition.setMain(versionManagements);
		return condition;
	}

	/**
	 * 
	 * 版本 增 , 删, 改 保存
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<VersionManagement> save(@RequestBody StaticExchangeEntity<VersionManagement> entities) {

		if (log.isInfoEnabled()) {
			log.info("版本 - 保存");
		}

		if (entities == null || entities.getMain() == null) {
			throw new CLException("b0005");
		}

		List<VersionManagement> versionManagment = entities.getMain();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		versionManagementService.save(tenantId, versionManagment);

		Map<String, Object> info = new HashMap<String, Object>();
		info.put(MessageHelper.getMessage("b0003"), MessageHelper.getMessage("b0003"));
		entities.setExtraInfo(info);
		return entities;
	}

}

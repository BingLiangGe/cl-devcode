/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.Date;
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

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 申购查询
 * 
 * @author hardy.cui
 */
@RestController
@RequestMapping("/materialapplicationquery")
public class MaterialApplicationQueryController {

	@Autowired
	private IMaterialApplicationQueryService materialApplicationQueryService;

	private static Logger logger = LoggerFactory.getLogger(MaterialApplicationQueryController.class);

	/**
	 * 
	 * 物料申购查询
	 *
	 * @param entity 查询条件
	 * @return
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity findMaterialApplications(@RequestBody StaticExchangeEntity entity) {
		if (logger.isInfoEnabled()) {
			logger.info("物料申购查询 - 查询");
		}
		if (entity == null || entity.getSimpleCriteria() == null) {
			throw new CLException("b3001");
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> simpleCriteriaMap = entity.getSimpleCriteria();
		String applyBranch = (String) simpleCriteriaMap.get("applyBranch");
		Integer materialId = (Integer) simpleCriteriaMap.get("materialId");
		Integer payMethod = (Integer) simpleCriteriaMap.get("payMethod");
		Integer auditState = (Integer) simpleCriteriaMap.get("auditState");
		String startDate = null;
		Date applyTimeStart = null;
		String endDate = null;
		Date applyTimeEnd = null;
		Object applyTimeObj = simpleCriteriaMap.get("applyTime");
		if (applyTimeObj != null) {
			List<String> applyTimeList = (List<String>) applyTimeObj;
			startDate = applyTimeList.get(0);
			if (StringUtils.isNotBlank(startDate)) {
				applyTimeStart = DateUtil.parseISODate(startDate);
			}
			if (applyTimeList.size() > 1) {
				endDate = applyTimeList.get(1);
				if (StringUtils.isNotBlank(endDate)) {
					applyTimeEnd = DateUtil.parseISODate(endDate);
				}
			}
		}
		try {
			List<MaterialApplication> materialApplications = materialApplicationQueryService.findMaterialApplications(tenantId, applyBranch,
					materialId, payMethod, auditState, applyTimeStart, applyTimeEnd);
			entity.setMain(materialApplications);
		} catch (Exception e) {
			throw new CLException("b3001");
		}
		return entity;
	}

	/**
	 * 
	 * 保存物料申购记录数据
	 *
	 * @param entitys
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public boolean saveMaterialApplications(@RequestBody StaticExchangeEntity<MaterialApplication> entitys) {
		if (logger.isInfoEnabled()) {
			logger.info("物料申购查询 - 保存");
		}
		if (entitys == null || entitys.getMain() == null) {
			throw new CLException("b3002");
		}
		List<MaterialApplication> main = entitys.getMain();
		try {
			materialApplicationQueryService.saveMaterialApplications(main);
		} catch (Exception e) {
			throw new CLException("b3002");
		}
		return true;
	}
}

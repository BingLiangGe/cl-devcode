/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.complaint.complainttype;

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

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.StringUtil;

/**
 * 投诉类型控制层
 *
 * @author hardy.cui
 */
@RestController
@RequestMapping("/complainttype")
public class ComplaintTypeController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IComplaintTypeService complaintTypeService;

	/**
	 * 投诉类型保查询
	 *
	 * @param condition - 投诉类型查询条件
	 * @return StaticExchangeEntity<ComplaintType>
	 */
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity<ComplaintType> find(@RequestBody StaticExchangeEntity<ComplaintType> condition) {

		if (log.isInfoEnabled()) {
			log.info("投诉类型 - 查询");
		}

		if (condition == null || condition.getSimpleCriteria() == null) {
			throw new CLException("b0002");// 参数错误！
		}

		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String typeName = (String) simpleCriteria.get("typeName");

		ComplaintType complaintType = new ComplaintType();
		complaintType.setTenantId(tenantId);
		complaintType.setTypeName(StringUtil.escapeSql(typeName));
		List<ComplaintType> types = complaintTypeService.find(complaintType);
		condition.setMain(types);
		return condition;
	}

	/**
	 * 投诉类型保存，增、删、改
	 *
	 * @param entities - 投诉类型实体类
	 * @return StaticExchangeEntity<ComplaintType>
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<ComplaintType> save(@RequestBody StaticExchangeEntity<ComplaintType> entities) {

		if (log.isInfoEnabled()) {
			log.info("投诉类型 - 保存");
		}

		if (entities == null || entities.getMain() == null) {
			throw new CLException("b0002");// 参数错误！
		}

		List<ComplaintType> types = entities.getMain();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		complaintTypeService.save(tenantId, types);

		Map<String, Object> info = new HashMap<String, Object>();
		info.put(MessageHelper.getMessage("b0000"), MessageHelper.getMessage("b0001"));
		entities.setExtraInfo(info);
		return entities;
	}
}

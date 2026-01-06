/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.transitbill;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dtms.transitbill.entity.Transitbill;
import com.chenlai.cloud.dtms.transitbill.service.ITransitBillService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 到件、收件、发件扫描控制器
 * 
 * @author gavinzhou
 */
@RestController
public class TransitbillController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private ITransitBillService transitBillService;

	/**
	 * 
	 * 到件、收件、发件扫描数据上传
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/transitbill/upload", method = RequestMethod.POST)
	public StaticExchangeEntity<Transitbill> scanDataUpload(@RequestBody StaticExchangeEntity<Transitbill> entity, HttpServletRequest request) {
		List<Transitbill> transitbills = entity.getMain();
		if (transitbills == null) {
			entity.setErrorCode("dt00001");
			entity.setErrorMessage(MessageHelper.getMessage("dt00001"));
			return entity;
		}
		try {
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();
			// 保存数据
			transitBillService.saveTransitBills(tenantId, transitbills);
		} catch (Exception e) {
			entity.setErrorCode("dt00002");
			entity.setErrorMessage(MessageHelper.getMessage("dt00002"));
			log.error("数据保存异常", e);
		}
		return entity;
	}
}

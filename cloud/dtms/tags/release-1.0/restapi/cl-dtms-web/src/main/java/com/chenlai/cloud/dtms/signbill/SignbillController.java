/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.signbill;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dtms.signbill.entity.PdaSignBill;
import com.chenlai.cloud.dtms.signbill.service.ISignBillService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 签收扫描控制器
 * 
 * @author arvin.yang
 */
@RestController
public class SignbillController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private ISignBillService signBillService;

	/**
	 * 
	 * 签收扫描数据上传
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/signbill/upload", method = RequestMethod.POST)
	public StaticExchangeEntity<PdaSignBill> scanDataUpload(@RequestBody StaticExchangeEntity<PdaSignBill> entity, HttpServletRequest request) {
		List<PdaSignBill> signtbills = entity.getMain();
		if (signtbills == null) {
			entity.setErrorCode("dt00001");
			entity.setErrorMessage(MessageHelper.getMessage("dt00001"));
			return entity;
		}
		try {
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();
			// 保存数据
			signBillService.saveSignBills(tenantId, signtbills);
		} catch (Exception e) {
			entity.setErrorCode("dt00002");
			entity.setErrorMessage(MessageHelper.getMessage("dt00002"));
			log.error("数据保存异常", e);
		}
		return entity;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.padprivilege;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.entity.StaticExchangeEntity;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.pdaprivilege.IPdaPrivilegeService;
import com.chenlai.cloud.ems.pdaprivilege.PdaPrivilege;
import com.chenlai.cloud.ems.util.CacheUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;
import com.chenlai.cloud.ems.util.message.MessageUtils;

/**
 * Pda权限Controller
 * 
 * @author swing.luo
 */
@RestController
@RequestMapping("/pdaprivilege")
public class PdaPrivilegeController {
	/**
	 * log
	 */
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IPdaPrivilegeService pdaPrivilegeService;

	/**
	 * 
	 * 获取权限列表
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/datalist", method = RequestMethod.POST)
	public StaticExchangeEntity<PdaPrivilege> dataList(@RequestBody StaticExchangeEntity<PdaPrivilege> condition) {
		// 获取数据列表
		List<PdaPrivilege> rows = pdaPrivilegeService.findList();
		// 返回数据
		condition.setMain(rows);
		return condition;
	}

	/**
	 * 
	 * 批量保存权限信息
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<PdaPrivilege> save(@RequestBody StaticExchangeEntity<PdaPrivilege> entities) {
		StaticExchangeEntity<PdaPrivilege> resp = new StaticExchangeEntity<PdaPrivilege>();
		try {
			this.pdaPrivilegeService.save(entities.getMain());
			resp.setMain(entities.getMain());
		} catch (ChenLaiException e) {
			resp.setErrorCode(e.getCode());
			resp.setErrorMessage(e.getMessage());
		} catch (Exception e) {
			log.error("权限信息保存失败。", e);
			resp.setErrorCode(MessageConstant.CODE_20002);
			resp.setErrorMessage(MessageUtils.getMessage(MessageConstant.CODE_20002));
		}
		return resp;
	}

	/**
	 * 
	 * 获取租户的权限
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/listbytenant", method = RequestMethod.POST)
	public StaticExchangeEntity<PdaPrivilege> listbytenant(@RequestBody StaticExchangeEntity<PdaPrivilege> condition, HttpServletRequest request) {
		Integer tenantId = CacheUtils.getTenantId(request);
		// 获取数据列表
		List<PdaPrivilege> rows = pdaPrivilegeService.findByTenant(tenantId);
		// 返回数据
		condition.setMain(rows);
		return condition;
	}

}

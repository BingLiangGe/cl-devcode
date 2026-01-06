/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.role;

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
import com.chenlai.cloud.ems.util.CacheUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;
import com.chenlai.cloud.ems.util.message.MessageUtils;

/**
 * 角色Controller
 * 
 * @author swing.luo
 */
@RestController
@RequestMapping("/role")
public class RoleController {

	/**
	 * log
	 */
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IRoleService roleService;

	/**
	 * 
	 * 获取权限列表
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/datalist", method = RequestMethod.POST)
	public StaticExchangeEntity<Role> dataList(@RequestBody StaticExchangeEntity<Role> condition, HttpServletRequest request) {
		Integer tenantId = CacheUtils.getTenantId(request);
		// 获取数据列表
		List<Role> rows = roleService.findByTenant(tenantId, true);
		// 返回数据
		condition.setMain(rows);
		return condition;
	}

	/**
	 * 
	 * 获取权限列表
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/rolelist", method = RequestMethod.POST)
	public StaticExchangeEntity<Role> rolelist(@RequestBody StaticExchangeEntity<Role> condition, HttpServletRequest request) {
		Integer tenantId = CacheUtils.getTenantId(request);
		// 获取数据列表
		List<Role> rows = roleService.findByTenant(tenantId, false);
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
	public StaticExchangeEntity<Role> save(@RequestBody StaticExchangeEntity<Role> entities, HttpServletRequest request) {
		StaticExchangeEntity<Role> resp = new StaticExchangeEntity<Role>();
		Integer tenantId = null;
		try {
			tenantId = CacheUtils.getTenantId(request);
			if (entities.getMain() != null && !entities.getMain().isEmpty()) {
				// 设置租户id
				for (Role role : entities.getMain()) {
					role.setTenantId(tenantId);
				}
			}
			this.roleService.save(entities.getMain());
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
}

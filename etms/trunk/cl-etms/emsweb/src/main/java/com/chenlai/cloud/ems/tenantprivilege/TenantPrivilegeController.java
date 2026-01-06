/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.tenantprivilege;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.pdaprivilege.IPdaPrivilegeService;
import com.chenlai.cloud.ems.pdaprivilege.PdaPrivilege;
import com.chenlai.cloud.ems.tenant.ITenantService;
import com.chenlai.cloud.ems.tenant.Tenant;
import com.chenlai.cloud.ems.util.FormVaild;
import com.chenlai.cloud.ems.util.ResultMapUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;

/**
 * 租户权限Controller
 * 
 * @author swing.luo
 */
@RestController
@RequestMapping("/tenantprivilege")
public class TenantPrivilegeController {
	/**
	 * log
	 */
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IPdaPrivilegeService pdaPrivilegeService;

	@Autowired
	private ITenantService tenantService;

	@Autowired
	private ITenantPrivilegeService tenantPrivilegeService;

	/**
	 * 
	 * 获取所有的租户信息以及权限信息
	 *
	 * @return
	 */
	@RequestMapping(value = "/getdata", method = RequestMethod.POST)
	public Map<String, Object> getData() {
		List<Tenant> tenants = null;
		List<PdaPrivilege> privileges = null;
		try {
			// 获取所有租户信息
			tenants = tenantService.getAll();
			// 获取所有权限数据
			privileges = pdaPrivilegeService.findList();
		} catch (Exception e) {
			log.error("租户授权获取页面信息错误", e);
		}
		// 返回数据
		Map<String, Object> resultMap = ResultMapUtils.getSuccessMap();
		resultMap.put("tenants", tenants);
		resultMap.put("privileges", privileges);
		return resultMap;
	}

	/**
	 * 
	 * 保存租户权限
	 *
	 * @return
	 */
	@RequestMapping(value = "/savedata", method = RequestMethod.POST)
	public Map<String, Object> savedata(Integer tenantId, Integer[] privilegeIds) {
		FormVaild.validNull(tenantId, MessageConstant.CODE_10000, MessageConstant.TENANT_ID);
		tenantPrivilegeService.save(tenantId, privilegeIds);
		return ResultMapUtils.getSuccessMap();
	}

	/**
	 * 
	 * 获取租户权限
	 *
	 * @return
	 */
	@RequestMapping(value = "/getprivilege", method = RequestMethod.POST)
	public Map<String, Object> getdata(Integer tenantId) {
		FormVaild.validNull(tenantId, MessageConstant.CODE_10000, MessageConstant.TENANT_ID);
		Map<String, Object> resultMap = ResultMapUtils.getSuccessMap();
		List<Integer> privilegeIds = tenantPrivilegeService.findByTenant(tenantId);
		resultMap.put("privilegeIds", privilegeIds);
		return resultMap;
	}
}

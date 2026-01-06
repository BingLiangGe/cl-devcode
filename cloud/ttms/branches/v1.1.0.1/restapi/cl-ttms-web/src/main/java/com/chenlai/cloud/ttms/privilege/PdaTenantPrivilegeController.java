/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.privilege;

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
import com.chenlai.cloud.ttms.privilege.entity.PdaTenantPrivilege;
import com.chenlai.cloud.ttms.privilege.service.IPdaPrivilegeService;
import com.chenlai.cloud.ttms.privilege.service.IPdaTenantPrivilegeService;

/**
 * 租户权限Controller
 * 
 * @author swing.luo
 */
@RestController
@RequestMapping("/tenantprivilege")
public class PdaTenantPrivilegeController {
	/**
	 * log
	 */
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IPdaPrivilegeService pdaPrivilegeService;

	@Autowired
	private IPdaTenantPrivilegeService tenantPrivilegeService;

	/**
	 * 
	 * 保存租户权限
	 *
	 * @return
	 */
	@RequestMapping(value = "/savedata", method = RequestMethod.POST)
	public StaticExchangeEntity<PdaTenantPrivilege> savedata(@RequestBody StaticExchangeEntity<PdaTenantPrivilege> entities) {
		StaticExchangeEntity<PdaTenantPrivilege> resp = new StaticExchangeEntity<PdaTenantPrivilege>();
		List<PdaTenantPrivilege> rows = entities.getMain();
		if (rows != null && !rows.isEmpty()) {
			PdaTenantPrivilege row = rows.get(0);
			if (row.getTenantId() == null) {
				throw new CLException("租户编号不能为空.");
			}
			tenantPrivilegeService.save(row.getTenantId(), row.getPrivilegeIds());
		}
		resp.setMain(rows);
		return resp;
	}

	/**
	 * 
	 * 获取租户权限
	 *
	 * @return
	 */
	@RequestMapping(value = "/getprivilege", method = RequestMethod.POST)
	public Map<String, Object> getprivilege(Integer tenantId) {
		if (tenantId == null) {
			throw new CLException("租户编号不能为空.");
		}
		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<Integer> privilegeIds = tenantPrivilegeService.findByTenant(tenantId);
		resultMap.put("privilegeIds", privilegeIds);
		return resultMap;
	}
}

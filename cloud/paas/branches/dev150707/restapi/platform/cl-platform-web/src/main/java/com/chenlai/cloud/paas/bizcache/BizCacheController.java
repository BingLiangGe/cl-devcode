/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizcache.entity.ChangeVersion;
import com.chenlai.cloud.paas.bizcache.entity.ChangeVersionAndData;
import com.chenlai.cloud.paas.bizcache.service.IBizCacheService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.permission.function.entity.Permission;
import com.chenlai.cloud.paas.permission.runtime.IPermissionCallService;

/**
 * TMS缓存数据控制器
 *
 * @author Infi.Wang
 * @author Tony.Tong
 */
@RestController
@RequestMapping("/cache")
public class BizCacheController {

	@Autowired
	private IBizCacheService bizCacheService;

	@Autowired
	private IPermissionCallService permissionCallService;

	/**
	 *
	 * 获取增量缓存数据
	 *
	 * @param tenantid 租户编号
	 * @param tabVersion 本地浏览器缓存表版本数据
	 * @return 增量缓存数据
	 */
	@RequestMapping(value = "/refresh", method = RequestMethod.POST)
	public DynamicExchangeEntity refreshBizCache(@RequestBody DynamicExchangeEntity exchangeEntity) {
		// 取得网点参数，参数不空则表示只查询该网点的数据
		String branchCode = null;

		// 1.转换页面传递过来的缓存表版本数据
		List<? extends IDynamicEntity> cacheVersionData = exchangeEntity.getMain();
		List<ChangeVersion> clientVersions = new ArrayList<ChangeVersion>();
		for (int i = 0, len = cacheVersionData.size(); i < len; i++) {
			IDynamicEntity entity = cacheVersionData.get(i);
			if (entity != null) {
				branchCode = (String) entity.get("branchCode");
				clientVersions.add(new ChangeVersion(entity));
			}
		}

		// 取得会话信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String clientType = userSession.getClientType();
		Integer userId = userSession.getUserId();
		List<String> productCodes = userSession.getProductCodes();

		// 查询数据
		List<ChangeVersionAndData> result = bizCacheService.findCachedData(tenantId, productCodes, branchCode, clientType, clientVersions, userId);
		if (result == null || result.isEmpty()) {
			exchangeEntity.setMain(result);
			return exchangeEntity;
		}

		/**
		 * add by jerry.chen date:2015/5/6
		 */
		ChangeVersionAndData permisionChangeData = new ChangeVersionAndData(new DynamicEntity());
		permisionChangeData.put("tenantId", tenantId);
		permisionChangeData.put("boCode", "auth_permission");
		permisionChangeData.put("version", 1);

		// 保存用户权限
		List<Permission> permissions = permissionCallService.findAllByUser(tenantId, userId);
		if (permissions != null && permissions.size() > 0) {
			List<IDynamicEntity> cachePermissionData = new ArrayList<IDynamicEntity>();
			DynamicEntity permissionEntity = null;
			for (Permission m : permissions) {
				permissionEntity = new DynamicEntity();
				permissionEntity.put("permissionId", m.getPermissionId());
				permissionEntity.put("tenantId", m.getTenantId());
				permissionEntity.put("ownerType", m.getOwnerType());
				permissionEntity.put("owner", m.getOwner());
				permissionEntity.put("boCode", m.getBoCode());
				permissionEntity.put("actionCode", m.getActionCode());
				permissionEntity.put("state", m.getState());
				cachePermissionData.add(permissionEntity);
			}
			permisionChangeData.setRecords(cachePermissionData);
			result.add(permisionChangeData);
		}

		exchangeEntity.setMain(result);
		return exchangeEntity;
	}
}

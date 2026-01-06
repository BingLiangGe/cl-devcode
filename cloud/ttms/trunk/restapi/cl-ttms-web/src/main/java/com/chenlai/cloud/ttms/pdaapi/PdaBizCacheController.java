/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.pdaapi;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizcache.entity.ChangeVersion;
import com.chenlai.cloud.paas.bizcache.entity.ChangeVersionAndData;
import com.chenlai.cloud.paas.bizcache.service.IBizCacheService;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.staff.entity.Staff;
import com.chenlai.cloud.paas.staff.service.IStaffService;
import com.chenlai.cloud.ttms.util.MessageConstant;
import com.chenlai.cloud.ttms.utils.ResultMapUtils;

/**
 * TMS缓存数据控制器
 *
 * @author Infi.Wang
 * @author Tony.Tong
 */
@RestController
public class PdaBizCacheController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IBizCacheService bizCacheService;

	@Autowired
	private IStaffService staffService;

	/**
	 *
	 * 获取增量缓存数据
	 *
	 * @param tenantid 租户编号
	 * @param tabVersion 本地浏览器缓存表版本数据
	 * @return 增量缓存数据
	 */
	@RequestMapping(value = "/cache/pdarefresh", method = RequestMethod.POST)
	public Map<String, Object> refreshBizCache(Integer tenantId, String boCode, Integer version, String clientType, String userId) {
		// 1.转换页面传递过来的缓存表版本数据
		List<ChangeVersion> clientVersions = new ArrayList<ChangeVersion>();
		ChangeVersion changeVersion = new ChangeVersion();
		changeVersion.setBoCode(boCode);
		changeVersion.setTenantId(tenantId);
		changeVersion.setVersion(version);
		clientVersions.add(new ChangeVersion(changeVersion));
		Staff staff = staffService.findByCode(tenantId, userId);
		if (staff == null) {
			// 登录失败,用户名不存在
			if (log.isInfoEnabled()) {
				log.info("用户名不存在：" + userId);
			}
			throw new CLException(MessageConstant.CODE_100004);
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		// 调用接口更新缓存
		List<ChangeVersionAndData> result = bizCacheService.findCachedData(tenantId, userSession.getProductCodes(), null, clientType, clientVersions,
				staff.getStaffId());
		Map<String, Object> resultMap = ResultMapUtils.getSuccessMap();
		resultMap.put("main", result);
		return resultMap;
	}
}

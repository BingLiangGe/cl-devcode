/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service;

import java.util.List;

import com.chenlai.cloud.paas.bizcache.entity.ChangeVersion;

/**
 * 版本变更的Service接口
 *
 * @auther Terry.Zhong
 */
public interface IChangeVersionService {
	/**
	 * 根据租户ID查询WEB客户端缓存的数据表信息
	 *
	 * @param tenantId 租户ID
	 * @param productCodes 产品编码列表
	 * @param location S-Server端，B-Browser端，M-Android端
	 * @return
	 */
	List<ChangeVersion> find(Integer tenantId, List<String> productCodes, String location);

	/**
	 * 
	 * 根据租户ID和业务对象编码获取版本号
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月14日-下午3:54:18
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return ChangeVersion
	 * @exception
	 */
	Integer findByBoCode(Integer tenantId, String boCode);
}

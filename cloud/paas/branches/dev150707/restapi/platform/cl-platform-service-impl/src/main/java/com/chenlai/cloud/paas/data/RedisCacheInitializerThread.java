/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.data;

import java.sql.SQLException;
import java.util.List;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntitySplitter;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 重新加载缓存中读取不取的数据
 * 
 * @author Terry.Zhong
 *
 */
public class RedisCacheInitializerThread implements Runnable {

	/**
	 * 动态查询的接口
	 */
	private IDynamicEntityService dynamicEntityService;

	/**
	 * 产品编码
	 */
	private String productCode;

	/**
	 * 租户ID
	 */
	private Integer tenantId;

	/**
	 * 业务对象编码
	 */
	private String boCode;

	/**
	 * 构造函数
	 *
	 * @param productCode 产品编码
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param service 接口
	 */
	public RedisCacheInitializerThread(String productCode, Integer tenantId, String boCode, IDynamicEntityService service) {
		this.productCode = productCode;
		this.tenantId = tenantId;
		this.boCode = boCode;
		this.dynamicEntityService = service;
	}

	@Override
	public void run() {
		try {
			// 查询数据
			List<IDynamicEntity> entities = dynamicEntityService.find(tenantId, boCode);

			// 把数据按租户进行分隔
			DynamicEntitySplitter.split(productCode, boCode, entities);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.orderimport;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * 数据导入radis缓存接口，保存部分频繁访问数据库查询到的数据
 * 
 * @author infi.wang 2015-10-22
 */
public interface IImportCacheService {

	/**
	 * 
	 * 查询导入模板的所有lookup字段的数据集数据
	 *
	 * @param tenantId 租户id
	 * @param boCode 业务对象
	 * @return lookup字段的数据集
	 * @throws Exception TODO
	 * @throws SQLException 异常抛出
	 */
	public List<Map<String, Object>> findAllLookupData(Integer tenantId, String boCode) throws Exception;

}

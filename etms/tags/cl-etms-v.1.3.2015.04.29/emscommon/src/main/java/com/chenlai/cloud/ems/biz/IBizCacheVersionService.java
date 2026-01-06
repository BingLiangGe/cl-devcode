/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

import java.sql.SQLException;
import java.util.List;

/**
 * 业务对象更新接口
 * 
 * @auther piano.pi
 */
public interface IBizCacheVersionService {

	/**
	 * 
	 * 增量更新.
	 *
	 * @param tenantId
	 * @param version
	 * @param tableName
	 * @return
	 * @throws SQLException
	 */
	List<BizRecord> findBizCacheRecordVersion(Integer tenantId, Integer version, String tableName) throws SQLException;

	/**
	 * 
	 * 全表更新.
	 *
	 * @param tenantId
	 * @param tableName
	 * @return
	 */
	BizContent findBizSiteContentByTenantId(Integer tenantId, String tableName);

}

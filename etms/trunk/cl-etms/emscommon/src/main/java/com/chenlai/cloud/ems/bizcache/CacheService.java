/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.bizcache;

import java.util.Date;
import java.util.List;

/**
 * 基础资料缓存数据
 * 
 * @author swing.luo
 */
public interface CacheService {

	/**
	 * 
	 * 获取增量基础资料更新接口
	 *
	 * @param tenantId
	 * @param synTime 同步时间
	 * @param tableName
	 * @return
	 */
	public List<CacheRecord> findBizCacheRecordVersion(Integer tenantId, String siteCode, Date synTime, String tableName);
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

import java.util.List;

/**
 * 业务对象版本更新记录接口
 * 
 * @auther piano.pi
 */
public interface IBizCacheRecordVersionService {

	List<String> findBizCacheRecordVersion(Integer tenantId, String version, String tableName);

}

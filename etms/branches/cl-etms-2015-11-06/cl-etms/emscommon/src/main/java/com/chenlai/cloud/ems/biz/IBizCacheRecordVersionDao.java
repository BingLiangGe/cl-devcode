/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 *  增量更新DAO接口
 * 
 * @auther piano.pi	
 */
public interface IBizCacheRecordVersionDao extends IMybatisDao {
	
	public BizCacheRecordVersion findUniqueBizCacheRecordVersion(@Param("tenantId")Integer tenantId,@Param("keyField")String keyField,@Param("keyValue")Integer keyValue,@Param("boId")Integer boId);
	
	public List<BizCacheRecordVersion> findBizCacheRecordVersionList(@Param("tenantId")Integer tenantId,@Param("boId")Integer boId,@Param("keyField")String keyField);
	
	public void addBizCacheRecordVersion(BizCacheRecordVersion bizCacheRecordVersion);
	
	public void updateBizCacheRecordVersion(BizCacheRecordVersion bizCacheRecordVersion);

}


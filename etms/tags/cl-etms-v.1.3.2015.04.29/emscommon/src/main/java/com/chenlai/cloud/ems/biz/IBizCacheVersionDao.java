/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 *  增量更新DAO接口
 * 
 * @auther piano.pi	
 */
public interface IBizCacheVersionDao extends IMybatisDao {
	
	public BizCacheVersion findUniqueBizCacheVersion(@Param("tenantId")Integer tenantId,@Param("version")Integer version,@Param("boId")Integer boId);
	
	public void addBizCacheVersion(BizCacheVersion bizCacheVersion);
	
	public void updateBizCacheVersion(BizCacheVersion bizCacheVersion);

}


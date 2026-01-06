/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 *  Meta表单DAO接口
 * 
 * @auther piano.pi	
 */
public interface IBizObjectMetaDao extends IMybatisDao {

	/**
	 * 
	 * 添加Meta表单数据.
	 *
	 * @param bizObjectMeta
	 */
	public void addBizObjectMeta(BizObjectMeta bizObjectMeta);
	
	/**
	 * 
	 * 查询Meta表单唯一结果集.至少一个条件为非NULL
	 *
	 * @param bizObjectMeta
	 * @return
	 */
	public BizObjectMeta findBizObjectMetaByTenantIdAndBoId(@Param("tenantId")Integer tenantId,@Param("boId")Integer boId,@Param("tableName")String tableName);
	

	/**
	 * 
	 * TODO.
	 *
	 * @param bizObjectMeta
	 * @return
	 */
	public List<BizObjectMeta> findBizObjectMetaByQueryModel(BizObjectMeta bizObjectMeta);
	
	
}


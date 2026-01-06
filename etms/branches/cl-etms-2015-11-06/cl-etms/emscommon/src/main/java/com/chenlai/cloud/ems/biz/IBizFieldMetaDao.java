/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 *  Meta字段属性DAO接口
 * 
 * @auther piano.pi	
 */
public interface IBizFieldMetaDao extends IMybatisDao {

	/**
	 * 
	 * 添加Meta字段属性数据.
	 *
	 * @param bizFieldMeta
	 */
	public void addBizFieldMeta(BizFieldMeta bizFieldMeta);
	
	/**
	 * 
	 * 根据Meta表单ID查询表单下的字段属性.
	 *
	 * @param boId
	 * @return
	 */
	public List<BizFieldMeta> findBizFieldMetaListByBoId(@Param("boId")Integer boId);
	
	/**
	 * 
	 * 查询唯一Meta字段属性结果,fieldId条件为非NULL.
	 *
	 * @param fieldId
	 * @param tenantId
	 * @return
	 */
	public BizFieldMeta findUniqueBizFieldMetaByFieldIdAndTenantId(@Param("fieldId")Integer fieldId,@Param("tenantId")Integer tenantId);
	
	/**
	 * 
	 * 根据Meta表单字段属性表ID删除字段属性.
	 *
	 * @param fieldId
	 */
	public void delBizFieldMetaByFieldId(@Param("fieldId")Integer fieldId);
	
	/**
	 * 
	 * 根据Meta表单ID删除Meta字段属性.
	 *
	 * @param boId
	 */
	public void delBizFieldMetaByBoId(@Param("boId")Integer boId);

	/**
	 * 
	 * 查询唯一Meta字段属性结果,输入条件为Meta表boId和Meta查询表主键字段名.
	 *
	 * @param boId
	 * @param keyField
	 * @return
	 */
	public BizFieldMeta findUniqueBizFieldMetaListByBoIdAndKeyField(
			@Param("boId")Integer boId, @Param("keyField")String keyField);
	
	
}


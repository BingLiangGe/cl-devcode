/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;

/**
 * Meta字段属性DAO接口
 *
 * @auther Terry.Zhong
 */
public interface IBizFieldMetaDao extends IPaasMarker {

	/**
	 * 添加Meta字段属性数据
	 *
	 * @param bizFieldMeta
	 * @return 返回受影响的行数
	 */
	public Integer insertBizFieldMeta(BizFieldMeta bizFieldMeta);

	/**
	 *
	 * 更新Meta字段属性数据.
	 *
	 * @param bizFieldMeta
	 */
	public Integer updateBizFieldMeta(BizFieldMeta bizFieldMeta);

	/**
	 * 根据租户ID、业务对象编码、字段属性编码、字段类型判断组合主键是否存在
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 字段属性编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @return 返回统计的行数
	 */
	public Integer findBizFieldMetaCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "fieldCode") String fieldCode, @Param(value = "fieldType") Integer fieldType);

	/**
	 * 根据租户ID、业务对象编码、字段类型查询所有的字段列表
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @return 返回实体对象列表
	 */
	public List<BizFieldMeta> findBizFieldMeta(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "fieldType") Integer fieldType);

	/**
	 * 根据租户ID、业务对象编码、字段属性编码、字段类型查询唯一的记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 字段属性编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @return 返回唯一的记录
	 */
	public BizFieldMeta findSingleBizFieldMeta(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "fieldCode") String fieldCode, @Param(value = "fieldType") Integer fieldType);

	/**
	 * 根据租户ID、业务对象编码、字段类型查询所有的字段列表
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @param productCode 产品代码
	 * @return 返回实体对象列表
	 */
	public List<BizFieldMeta> findBizFieldMetaByProductCode(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "fieldType") Integer fieldType, @Param(value = "productCode") String productCode);

	/**
	 * 根据租户ID、业务对象编码查询所有的字段列表
	 *
	 * @param tenantId 租户ID
	 * @param boCode lookupsource或者realsource中被使用的业务对象名称
	 * @param productCodes 产品代码列表
	 * @return 返回键值对列表
	 */
	public List<Map<String, Object>> findByLookupSource(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "productCodes") List<String> productCodes);

	/**
	 * 根据租户ID、业务对象编码、字段属性编码、字段类型删除对应的字段信息
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 字段属性编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @return 返回受影响的行数
	 */
	public Integer deleteBizFieldMeta(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "fieldCode") String fieldCode, @Param(value = "fieldType") Integer fieldType);
}

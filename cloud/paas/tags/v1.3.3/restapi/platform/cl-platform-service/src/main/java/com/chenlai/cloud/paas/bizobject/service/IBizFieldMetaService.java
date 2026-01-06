/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.service;

import java.util.List;

import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;

/**
 * Meta字段属性Service接口
 *
 * @auther Terry.Zhong
 */
public interface IBizFieldMetaService {

	/**
	 *
	 * 添加Meta字段属性数据
	 *
	 * @param bizFieldMeta
	 */
	boolean insert(BizFieldMeta bizFieldMeta);

	/**
	 *
	 * 更新Meta字段属性数据
	 *
	 * @param bizFieldMeta
	 */
	boolean update(BizFieldMeta bizFieldMeta);

	/**
	 *
	 * 将表单数据更新回数据库中
	 *
	 * @param list 列表数据，包括新增、修改及删除的数据
	 */
	boolean save(List<BizFieldMeta> list);

	/**
	 * 根据租户ID、业务对象编码、字段属性编码、字段类型判断组合主键是否存在
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 字段属性编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @return false：主键不重复 true：主键重复
	 */
	boolean exists(Integer tenantId, String boCode, String fieldCode, Integer fieldType);

	/**
	 * 根据租户ID、业务对象编码、字段类型查询所有的字段列表
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @return
	 */
	List<BizFieldMeta> find(Integer tenantId, String boCode, Integer fieldType);

	/**
	 * 根据租户ID、业务对象编码、字段类型查询所有的字段列表
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @param productCode 产品名称
	 * @return
	 */
	List<BizFieldMeta> find(Integer tenantId, String boCode, Integer fieldType, String productCode);

	/**
	 * 根据租户ID、业务对象编码、字段类型查询所有的字段列表
	 *
	 * @param tenantId 租户ID
	 * @param boCode lookupsource或者realsource中被使用的业务对象名称
	 * @return
	 */
	List<BizFieldMeta> findByLookupSource(Integer tenantId, String boCode);

	/**
	 * 根据租户ID、业务对象编码、字段属性编码、字段类型查询字段信息
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 字段属性编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @return
	 */
	BizFieldMeta find(Integer tenantId, String boCode, String fieldCode, Integer fieldType);

	/**
	 * 根据租户ID、业务对象编码、字段属性编码、字段类型删除对应的字段信息
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 字段属性编码
	 * @param fieldType 字段类型，0-业务字段,1-查询条件字段
	 * @return false：删除失败 true：删除成功
	 */
	boolean delete(Integer tenantId, String boCode, String fieldCode, Integer fieldType);
}

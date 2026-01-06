/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 动态实体的业务操作接口
 *
 * @auther Terry.Zhong
 */
public interface IDynamicEntityService {

	/**
	 * 将数据更改保存到数据库
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param entities 记录列表，每条记录即为一个entity对象，格式如<属性名称,字段值>
	 * @return false: 失败 true: 成功
	 * @throws SQLException
	 */
	boolean save(Integer tenantId, String boCode, List<? extends IDynamicEntity> entities) throws SQLException;

	/**
	 * 保存动态数据到数据库
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param entities 记录列表，每条记录即为一个entity对象，格式如<属性名称,字段值>
	 * @return false: 失败 true: 成功
	 * @throws SQLException
	 */
	boolean insert(Integer tenantId, String boCode, List<IDynamicEntity> entities) throws SQLException;

	/**
	 * 更新动态数据到数据库
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param entities 记录列表，每条记录即为一个entity对象，格式如<属性名称,字段值>
	 * @return false: 失败 true: 成功
	 * @throws SQLException
	 */
	List<Integer> update(Integer tenantId, String boCode, List<IDynamicEntity> entities) throws SQLException;

	/**
	 * 更新动态数据到数据库
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param entities 记录列表，每条记录即为一个entity对象，格式如<属性名称,字段值>
	 * @param paramsMaps 参数列表，格式如<属性名称,字段值>
	 * @return false: 失败 true: 成功
	 * @throws SQLException
	 */
	List<Integer> update(Integer tenantId, String boCode, List<IDynamicEntity> entities, List<Map<String, Object>> paramsMaps) throws SQLException;

	/**
	 * 根据动态数据删除满足条件的记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param entities 记录列表，每条记录即为一个entity对象，格式如<属性名称,字段值>
	 * @return false: 失败 true: 成功
	 * @throws SQLException
	 */
	boolean delete(Integer tenantId, String boCode, List<IDynamicEntity> entities) throws SQLException;

	/**
	 * 检测基础资料的数据是否已经被使用
	 *
	 * @param tenantId 租户ID
	 * @param productCodes 产品代码列表
	 * @param boCode 业务对象编码
	 * @param entities 记录列表，每条记录即为一个entity对象，格式如<属性名称,字段值>
	 * @return false: 未使用 true: 已使用
	 * @throws SQLException
	 */
	boolean check(Integer tenantId, List<String> productCodes, String boCode, List<IDynamicEntity> entities) throws SQLException;

	/**
	 * 检测新增的数据是否违反唯一性约束
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param entities 记录列表，每条记录即为一个entity对象，格式如<属性名称,字段值>
	 * @return false: 不存在 true: 已经存在
	 * @throws SQLException
	 */
	boolean exists(Integer tenantId, String boCode, List<IDynamicEntity> entities) throws SQLException;

	/**
	 * 根据业务对象编码查询所有的数据
	 *
	 * @param boCode 业务对象编码
	 * @return 返回entity对象列表，每个entity对象格式如<属性名称,字段值>
	 * @throws SQLException
	 */
	List<IDynamicEntity> find(String boCode) throws SQLException;

	/**
	 * 根据租户ID、业务对象编码查询所有的数据
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return 返回entity对象列表，每个entity对象格式如<属性名称,字段值>
	 * @throws SQLException
	 */
	List<IDynamicEntity> find(Integer tenantId, String boCode) throws SQLException;

	/**
	 * 根据租户ID、业务对象编码查询所有的数据
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param includeFields 查询包含的字段属性列表
	 * @param excludeFields 查询排除的字段属性列表
	 * @return 返回entity对象列表，每个entity对象格式如<属性名称,字段值>
	 * @throws SQLException
	 */
	List<IDynamicEntity> find(Integer tenantId, String boCode, List<String> includeFields, List<String> excludeFields) throws SQLException;

	/**
	 * 根据条件查询数据
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param paramsMap 参数列表，格式如<属性名称,字段值>
	 * @return
	 * @throws SQLException
	 */
	List<IDynamicEntity> find(Integer tenantId, String boCode, Map<String, Object> paramsMap) throws SQLException;

	/**
	 * 根据条件查询数据
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param paramsMap 参数列表，格式如<属性名称,字段值>
	 * @param useQueryField 是否使用查询字段 true:使用查询字段 false:使用业务字段
	 * @return
	 * @throws SQLException
	 */
	List<IDynamicEntity> find(Integer tenantId, String boCode, Map<String, Object> paramsMap, boolean useQueryField) throws SQLException;

	/**
	 * 根据条件查询数据
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param paramsMap 参数列表，格式如<属性名称,字段值>
	 * @param useQueryField 是否使用查询字段 true:使用查询字段 false:使用业务字段
	 * @param includeFields 查询包含的字段属性列表
	 * @param excludeFields 查询排除的字段属性列表
	 * @return
	 * @throws SQLException
	 */
	List<IDynamicEntity> find(Integer tenantId, String boCode, Map<String, Object> paramsMap, boolean useQueryField, List<String> includeFields,
			List<String> excludeFields) throws SQLException;

	/**
	 * 根据租户ID、业务对象编码、记录ID查询一条记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param recordId 记录ID
	 * @return
	 * @throws SQLException
	 */
	IDynamicEntity findById(Integer tenantId, String boCode, Integer recordId) throws SQLException;

	/**
	 * 根据租户ID、业务对象编码、记录ID查询一条记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param recordId 记录ID
	 * @param includeFields 查询包含的字段属性列表
	 * @param excludeFields 查询排除的字段属性列表
	 * @return
	 * @throws SQLException
	 */
	IDynamicEntity findById(Integer tenantId, String boCode, Integer recordId, List<String> includeFields, List<String> excludeFields)
			throws SQLException;

	/**
	 * 变更某一业务对象的版本号
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 */
	public void changeBOVersion(Integer tenantId, String boCode);
}

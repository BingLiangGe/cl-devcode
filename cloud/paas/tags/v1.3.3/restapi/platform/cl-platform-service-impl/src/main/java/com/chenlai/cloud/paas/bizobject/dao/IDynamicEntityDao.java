/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 动态实体类入库DAO接口
 * 
 * @auther Terry.Zhong
 */
public interface IDynamicEntityDao {

	/**
	 * 
	 * 根据输入SQL,条件参数list, 返回查询结果集
	 *
	 * @param productCode 产品名称
	 * @param sql 带占位符的SQL语句
	 * @param list 填充占位符的参数值列表
	 * @return 每条记录即为一个map对象，map的格式如<属性名称,字段值>
	 * @throws SQLException
	 */
	List<Map<String, Object>> findBySQL(String productCode, String sql, List<Object> list) throws SQLException;

	/**
	 * 执行更新的SQL语句
	 *
	 * @param productCode 产品名称
	 * @param sql 带占位符的SQL语句
	 * @param list 填充占位符的参数值列表
	 * @throws SQLException
	 */
	Integer updateBySQL(String productCode, String sql, List<Object> queryList) throws SQLException;

	/**
	 * 执行统计的SQL语句
	 *
	 * @param productCode 产品名称
	 * @param sql 带占位符的SQL语句
	 * @param list 填充占位符的参数值列表
	 * @return
	 * @throws SQLException
	 */
	Integer countBySQL(String productCode, String sql, List<Object> queryList) throws SQLException;

	/**
	 * 执行新增的SQL语句并返回主键ID
	 *
	 * @param productCode 产品名称
	 * @param sql 带占位符的SQL语句
	 * @param list 填充占位符的参数值列表
	 * @return 返回主键值
	 * @throws SQLException
	 */
	Integer insertBySQL(String productCode, String sql, List<Object> queryList) throws SQLException;

	/**
	 * 执行删除的SQL语句
	 *
	 * @param productCode 产品名称
	 * @param sql 带占位符的SQL语句
	 * @param list 填充占位符的参数值列表
	 * @throws SQLException
	 */
	Integer deleteBySQL(String productCode, String sql, List<Object> queryList) throws SQLException;

	/**
	 * 动态生成统计的SQL语句
	 *
	 * @param bizFieldMeta 业务对象属性列表
	 * @param value 参数值
	 * @return 返回了带占位符的SQL语句、填充占位符的参数值列表、主键的属性名称
	 */
	Map<String, Object> createCountSQL(BizFieldMeta bizFieldMeta, Object value);

	/**
	 * 根据Field表字段唯一性的配置，动态生成统计的SQL语句
	 *
	 * @param bizObjectMeta 表对象
	 * @param bizFieldMetaList 业务列对象
	 * @param entity 实体对象即为一条记录，其格式如<属性名称,字段值>，不在entity里面的字段将不会被保存
	 * @return 返回了带占位符的SQL语句、填充占位符的参数值列表、主键的属性名称
	 */
	Map<String, Object> createCountSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity entity);

	/**
	 * 动态构造新增的sql语句
	 *
	 * @param bizObjectMeta 表对象
	 * @param bizFieldMetaList 业务列对象
	 * @param entity 实体对象即为一条记录，其格式如<属性名称,字段值>，不在entity里面的字段将不会被保存
	 * @return 返回了带占位符的SQL语句、填充占位符的参数值列表、主键的属性名称
	 */
	Map<String, Object> createInsertSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity entity);

	/**
	 * 动态构造更新的SQL语句
	 *
	 * @param bizObjectMeta 表对象
	 * @param bizFieldMetaList 业务列对象
	 * @param entity 实体对象即为一条记录，其格式如<属性名称,字段值>，不在entity里面的字段将不会被更新
	 * @return 返回了带占位符的SQL语句、填充占位符的参数值列表
	 */
	Map<String, Object> createUpdateSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity entity);

	/**
	 * 动态构造更新的SQL语句
	 *
	 * @param bizObjectMeta 表对象
	 * @param bizFieldMetaList 业务列对象
	 * @param entity 实体对象即为一条记录，其格式如<属性名称,字段值>，不在entity里面的字段将不会被更新
	 * @param paramsMap 参数列表，格式如<属性名称,字段值>
	 * @return 返回了带占位符的SQL语句、填充占位符的参数值列表
	 */
	Map<String, Object> createUpdateSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity entity,
			Map<String, Object> paramsMap);

	/**
	 * 动态构造删除的SQL语句
	 *
	 * @param bizObjectMeta 表对象
	 * @param bizFieldMetaList 业务列对象
	 * @param condition 参数键值对，其格式如<属性名称,字段值>，删除时将会以condition里面的字段作为条件
	 * @return 返回了带占位符的SQL语句、填充占位符的参数值列表
	 */
	Map<String, Object> createDeleteSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity condition);

	/**
	 * 动态构造查询的SQL语句
	 *
	 * @param bizObjectMeta 表对象
	 * @param bizFieldMetaList 业务列对象
	 * @param condition 参数键值对，其格式如<属性名称,字段值>，查询时将会以condition里面的字段作为条件
	 * @return 返回了带占位符的SQL语句、填充占位符的参数值列表
	 */
	Map<String, Object> createSelectSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, IDynamicEntity condition);

	/**
	 * 动态构造查询的SQL语句
	 *
	 * @param bizObjectMeta 表对象
	 * @param bizFieldMetaList 业务列对象
	 * @param queryFieldMetaList 查询列对象
	 * @param condition 参数键值对，其格式如<属性名称,字段值>，查询时将会以condition里面的字段作为条件
	 * @return 返回了带占位符的SQL语句、填充占位符的参数值列表
	 */
	Map<String, Object> createSelectSQL(BizObjectMeta bizObjectMeta, List<BizFieldMeta> bizFieldMetaList, List<BizFieldMeta> queryFieldMetaList,
			IDynamicEntity condition);
}

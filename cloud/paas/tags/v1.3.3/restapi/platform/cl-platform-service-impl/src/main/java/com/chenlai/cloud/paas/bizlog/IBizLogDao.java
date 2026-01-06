/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizlog;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.bizlog.entity.BizLog;
import com.chenlai.cloud.paas.bizlog.entity.BizLogDetail;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 回单DAO
 * 
 * @author vincent.deng
 */
public interface IBizLogDao extends IPaasMarker {

	/**
	 * 查找操作日志
	 *
	 * @param map
	 * @return
	 */
	List<IDynamicEntity> findBizLog(Map<String, Object> map);

	/**
	 * 保存操作日志
	 * 
	 * @param bizLog
	 * 
	 * @param
	 * @return void
	 */
	void saveBizLog(BizLog bizLog);

	/**
	 * 保存操作日志详情
	 * 
	 * @param bizLogDetail
	 * 
	 * @param
	 * @return void
	 */
	void saveBizLogDetail(BizLogDetail bizLogDetail);

	/**
	 * 保存操作日志
	 * 
	 * @param logId,tenantId
	 * 
	 * @param
	 * @return void
	 */
	void deleteBizLog(@Param(value = "logId") Integer logId, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 保存操作日志详情
	 * 
	 * @param logId,tenantId
	 * 
	 * @param
	 * @return void
	 */
	void deleteBizLogDetail(@Param(value = "logId") Integer logId, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 根据日志ID 查找操作日志
	 * 
	 * @param logId,tenantId
	 * 
	 * @param
	 * @return int
	 */
	Map<String, Object> findBizLogCountById(@Param(value = "logId") Integer logId, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 获取对象值
	 *
	 * @param boCode 业务对象编码
	 * @param tenantId 租户ID
	 * @param tableName 数据库表名
	 * @param keyField 对象主键名
	 * @param recordId 对象主键值
	 * @return
	 */
	Map<String, Object> findObjectValue(@Param(value = "boCode") String boCode, @Param(value = "tenantId") Integer tenantId,
			@Param(value = "tableName") String tableName, @Param(value = "keyFields") List<String> keyFields,
			@Param(value = "keyValues") List<Object> keyValues);

	/**
	 * 查找操作日志
	 *
	 * @param logId, tenantId,operateTime
	 * @return List<IDynamicEntity>
	 */

	List<IDynamicEntity> findBizLogDetail(@Param(value = "logId") Integer logId, @Param(value = "tenantId") Integer tenantId,
			@Param(value = "operateTime") Date operateTime, @Param(value = "boCode") String boCode);

	/**
	 * 查找字段名称
	 *
	 * @param logId, tenantId,operateTime
	 * @return List<IDynamicEntity>
	 */
	List<IDynamicEntity> findBizfieldName(Integer tenantId, String boCode);

	/**
	 * 查找日志表的bocode,fieldcode,fieldvalue,oldvalue
	 *
	 * @param
	 * @return List<IDynamicEntity>
	 */
	List<Map<String, Object>> findLogBoCode();

	/**
	 * 查找枚举
	 *
	 * @param
	 * @return Map<String, Object>
	 */
	List<Map<String, Object>> findEnumvalues();

	/**
	 * 查找日志表的LookupSource
	 *
	 * @param
	 * @return Map<String, Object>
	 */
	Map<String, Object> findLookupSource(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "fieldCode") String fieldCode);

	/**
	 * 判断表中是否有租户ID
	 *
	 * @param
	 * @return List
	 */
	List<Map<String, Object>> findAllFieldValue(@Param(value = "tableName") String tableName, @Param(value = "keyfield") String keyfield,
			@Param(value = "codefield") String codefield, @Param(value = "fieldValue") String fieldValue);

	/**
	 * 查找日志表的值得中文 且表中有tenantId
	 * 
	 * @param tenantId
	 * @param tableName
	 * @param lowerCase
	 * @param
	 * @return Map<String, Object>
	 */
	Map<String, Object> findFieldValuebytenantId(@Param(value = "tenantId") Integer tenantId, @Param(value = "tableName") String tableName,
			@Param(value = "keyfield") String keyfield, @Param(value = "codefield") String codefield, @Param(value = "namefield") String namefield,
			@Param(value = "fieldValue") String fieldValue);

	/**
	 * 查找日志表的值得中文 且表中 无tenantId
	 * 
	 * @param
	 *
	 * @param
	 * @return Map<String, Object>
	 */
	Map<String, Object> findFieldValue(@Param(value = "tableName") String tableName, @Param(value = "keyfield") String keyfield,
			@Param(value = "codefield") String codefield, @Param(value = "namefield") String namefield, @Param(value = "fieldValue") String fieldValue);

	/**
	 * 查找日志
	 *
	 * @param
	 * @return Map<String, Object>
	 */
	Map<String, Object> findFieldName(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode);

	/**
	 * 更新日志表中的新值
	 *
	 * @param
	 * @return Map<String, Object>
	 */
	void update(@Param(value = "logId") Integer logId, @Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "fieldCode") String fieldCode, @Param(value = "name") String name);

	/**
	 * 更新日志表中的旧值
	 *
	 * @param
	 * @return Map<String, Object>
	 */
	void updateOld(@Param(value = "logId") Integer logId, @Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode,
			@Param(value = "fieldCode") String fieldCode, @Param(value = "oldname") String oldname);

}

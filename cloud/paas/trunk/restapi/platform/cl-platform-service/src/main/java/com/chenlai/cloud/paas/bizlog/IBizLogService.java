/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizlog;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.bizlog.entity.BizLog;
import com.chenlai.cloud.paas.bizlog.model.BizLogAction;
import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 操作日志
 * 
 * @author vincent.deng
 */
public interface IBizLogService {

	/**
	 * 查找操作日志
	 *
	 * @param map 参数Map
	 * @return List<IDynamicEntity>
	 * @throws SQLException
	 * 
	 */
	List<IDynamicEntity> findBizLog(Map<String, Object> map) throws SQLException;

	/**
	 * 查找操作日志详情
	 *
	 * @param tenantId 租户ID
	 * @param logId 日志ID
	 * @param operateTime 操作时间
	 * @param boCode 业务对象编号
	 * @return List<IDynamicEntity>
	 * 
	 */
	List<IDynamicEntity> findBizLogDetail(Integer logId, Integer tenantId, Date operateTime, String boCode) throws SQLException;

	/**
	 * 删除操作日志
	 *
	 * @param tenantId 租户ID
	 * @param logId 操作日志ID
	 * @param operateTime 操作时间
	 * @return boolean
	 */
	boolean deleteBizLog(Integer logId, Integer tenantId) throws SQLException;

	/**
	 * 获取业务对象
	 *
	 * @param tenantId 租户ID
	 * @param logId 操作日志ID
	 * @param operateTime 操作时间
	 * @return BizObjectMeta
	 */
	public BizObjectMeta getBizObjectMeta(Integer tenantId, String boCode);

	/**
	 * 通过业务对象 获取旧值
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param BizObjectMeta 业务对象元素
	 * @param values key
	 * @return BizObjectMeta
	 */
	public List<Map<String, Object>> getOldValues(Integer tenantId, String boCode, BizObjectMeta bizObjectMeta,
			List<? extends Map<String, Object>> values);

	/**
	 * 保存日志
	 *
	 * @param bizLog 日志表实体类
	 * @return BizLog
	 */
	public BizLog saveBizLog(BizLog bizLog);

	/**
	 * 保存日志
	 * 
	 * @param value 参数值
	 * @param tenantId 租户ID
	 * @param boCode 业务编码
	 * @return List<Map<String, Object>> 旧值Map
	 */
	public List<Map<String, Object>> bizLogBefore(Object value, Integer tenantId, String boCode);

	/**
	 * 保存日志
	 *
	 * @param value 参数值
	 * @param tenantId 租户ID
	 * @param boCode 业务编码
	 * @return List<Map<String, Object>> 旧值Map
	 */
	public List<Map<String, Object>> bizLogBefore(List<? extends Object> values, Integer tenantId, String boCode);

	/**
	 * 保存日志
	 *
	 * @param oldValues 旧值
	 * @param values 新值
	 * @param tenantId 租户ID
	 * @param boCode 业务编码
	 * @param operatorId 操作人ID
	 * @param operator操作人编码
	 * @param action 操作动作
	 * @return
	 */
	public void bizLogAfter(List<Map<String, Object>> oldValues, Object values, Integer tenantId, String boCode, Integer operatorId, String operator,
			BizLogAction action);

	/**
	 * 保存日志
	 *
	 * @param oldValues 旧值
	 * @param values 新值
	 * @param tenantId 租户ID
	 * @param boCode 业务编码
	 * @param operatorId 操作人ID
	 * @param operator操作人编码
	 * @param action 操作动作
	 * @param excludeFileNames 需要过滤不展示的字段
	 * @return
	 */
	public void bizLogAfter(List<Map<String, Object>> oldValues, Object values, Integer tenantId, String boCode, Integer operatorId, String operator,
			BizLogAction action, List<String> excludeFileNames);

	/**
	 * 保存日志
	 *
	 * @param oldValues 旧值
	 * @param values 新值集合
	 * @param tenantId 租户ID
	 * @param operatorId 操作人ID
	 * @param operator操作人编码
	 * @param action 操作动作
	 * @return
	 */
	public void bizLogAfter(List<Map<String, Object>> oldValues, List<? extends Object> values, Integer tenantId, String boCode, Integer operatorId,
			String operator, BizLogAction action);

	/**
	 * 保存日志
	 *
	 * @param oldValues 旧值
	 * @param values 新值集合
	 * @param tenantId 租户ID
	 * @param boCode 业务编码
	 * @param operatorId 操作人ID
	 * @param operator操作人编码
	 * @param action 操作动作
	 * @param excludeFileNames 需要过滤不展示的字段
	 * @return
	 */
	public void bizLogAfter(List<Map<String, Object>> oldValues, List<? extends Object> values, Integer tenantId, String boCode, Integer operatorId,
			String operator, BizLogAction action, List<String> excludeFileNames);

}

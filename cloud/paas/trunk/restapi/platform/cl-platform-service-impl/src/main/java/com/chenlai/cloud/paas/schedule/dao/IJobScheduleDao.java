/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.schedule.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.schedule.entity.JobSchedule;

/**
 * 任务调度配置Dao
 * 
 * @author gavinzhou
 */
public interface IJobScheduleDao extends IPaasMarker {
	/**
	 * 
	 * 获取任务调度列表
	 *
	 * @param tenantId 租户ID
	 * @param productCodes 产品编码列表
	 * @return
	 */
	public List<JobSchedule> findJobSchedules(@Param("tenantId") Integer tenantId, @Param("productCodes") List<String> productCodes);

	/**
	 * 
	 * 添加调度任务
	 *
	 * @param jobSchedule
	 */
	public void addJobSchedule(JobSchedule jobSchedule);

	/**
	 * 
	 * 更新调度任务
	 *
	 * @param jobSchedule
	 */
	public void upJobSchedule(JobSchedule jobSchedule);

	/**
	 * 
	 * 删除调度任务
	 *
	 * @param scheduleId
	 */
	public void delJobScheduleById(Integer scheduleId);

	/**
	 * 
	 * 根据任务ID查找所有任务调度数据
	 *
	 * @param taskId
	 * @return
	 */
	public List<JobSchedule> findJobScheduleByTaskId(@Param("taskId") Integer taskId);

	/**
	 * 
	 * 更新调度任务的状态
	 *
	 * @param scheduleId
	 * @param newStatus
	 */
	public void upStatusById(@Param("scheduleId") Integer scheduleId, @Param("newStatus") Integer newStatus);

	/**
	 * 
	 * 根据任务ID和租户ID查询任务调度，并排除指定的任务调度
	 *
	 * @param taskId 任务ID
	 * @param tenantId 租户ID
	 * @param notJobScheduleId 需要排除的任务调度ID，null表示不排除
	 * @return
	 */
	public JobSchedule findByTaskIdAndTenantId(@Param("taskId") Integer taskId, @Param("tenantId") Integer tenantId,
			@Param("notJobScheduleId") Integer notJobScheduleId);

	/**
	 * 
	 * 根据ID查找任务调度
	 *
	 * @param scheduleId
	 * @return
	 */
	public JobSchedule findJobScheduleById(@Param("scheduleId") Integer scheduleId);
}

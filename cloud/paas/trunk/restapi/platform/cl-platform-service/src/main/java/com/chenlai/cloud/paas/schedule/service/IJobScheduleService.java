/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.schedule.service;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.schedule.entity.JobDefination;
import com.chenlai.cloud.paas.schedule.entity.JobSchedule;

/**
 * 任务调度服务接口
 * 
 * @author gavinzhou
 */
public interface IJobScheduleService {
	/**
	 * 
	 * 获取任务调度配置列表
	 *
	 * @param jobSchedule 条件对象
	 * @param productCodes 产品编码列表
	 * @return
	 */
	public List<JobSchedule> findJobSchedules(JobSchedule jobSchedule, List<String> productCodes);

	/**
	 * 
	 * 添加调度配置
	 *
	 * @param jobSchedule
	 */
	public void addJobSchedule(JobSchedule jobSchedule);

	/**
	 * 
	 * 修改调度配置
	 *
	 * @param jobSchedule
	 */
	public void upJobSchedule(JobSchedule jobSchedule);

	/**
	 * 
	 * 根据ID删除调度配置
	 *
	 * @param schedule
	 */
	public boolean delJobScheduleById(JobSchedule jobSchedule);

	/**
	 * 
	 * 分发操作，根据参数决定具体执行什么操作逻辑
	 *
	 * @param tasks
	 */
	public StaticExchangeEntity<JobSchedule> operationDispense(List<JobSchedule> jobSchedules, StaticExchangeEntity<JobSchedule> result);

	/**
	 * 
	 * 根据任务ID查找所有任务调度数据
	 *
	 * @param taskId 任务ID
	 * @return
	 */
	public List<JobSchedule> findJobScheduleByTaskId(Integer taskId);

	/**
	 * 
	 * 任务定义删除后，任务调度的状态改为失效
	 *
	 * @param schedule
	 * @param jobDefination
	 */
	public void upJobScheduleByTaskId(JobSchedule schedule, JobDefination jobDefination);

	/**
	 * 
	 * 根据ID查找数据
	 *
	 * @param scheduleId
	 * @return
	 */
	public JobSchedule findJobScheduleById(Integer scheduleId);
}

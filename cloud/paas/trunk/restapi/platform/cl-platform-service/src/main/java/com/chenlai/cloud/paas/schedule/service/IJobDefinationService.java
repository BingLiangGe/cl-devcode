/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.schedule.service;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.schedule.entity.JobDefination;

/**
 * 任务定义服务接口
 * 
 * @author gavinzhou
 */
public interface IJobDefinationService {
	/**
	 * 
	 * 获取任务列表
	 *
	 * @return
	 */
	public List<JobDefination> findTaskList(JobDefination task);

	/**
	 * 
	 * 保存任务
	 *
	 * @param task
	 */

	public void saveTask(JobDefination task);

	/**
	 * 
	 * 根据ID删除任务
	 *
	 * @param taskId
	 */
	public void deleteTask(Integer taskId);

	/**
	 * 
	 * 分发操作，根据参数决定具体执行什么操作逻辑
	 *
	 * @param tasks
	 */
	public StaticExchangeEntity<JobDefination> operationDispense(List<JobDefination> tasks, StaticExchangeEntity<JobDefination> result);

	/**
	 * 更新任务
	 *
	 * @param task
	 */
	public void updateByTask(JobDefination task);

	/**
	 * 
	 * 根据ID查找数据
	 *
	 * @param taskId
	 * @return
	 */
	public JobDefination findTaskById(Integer taskId);
}

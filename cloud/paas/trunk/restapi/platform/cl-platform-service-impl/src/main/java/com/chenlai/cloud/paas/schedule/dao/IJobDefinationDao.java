/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.schedule.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.schedule.entity.JobDefination;

/**
 * 调度任务Dao
 * 
 * @author gavinzhou
 */
public interface IJobDefinationDao extends IPaasMarker {
	/**
	 * 
	 * 获取任务列表
	 *
	 * @param task 条件
	 * @return
	 */
	public List<JobDefination> findTaskList(JobDefination task);

	/**
	 * 
	 * 更新任务
	 *
	 * @param task
	 */
	public void updateByTask(JobDefination task);

	/**
	 * 
	 * 保存或修改任务
	 *
	 * @param task
	 */
	public void saveTask(JobDefination task);

	/**
	 * 
	 * 删除任务
	 *
	 * @param taskId 任务ID
	 */
	public void deleteTask(@Param("taskId") Integer taskId);

	/**
	 * 
	 * 根据任务ID修改状态
	 *
	 * @param taskId 任务ID
	 * @param status 状态
	 */
	public JobDefination findTaskById(@Param("taskId") Integer taskId);

	/**
	 * 
	 * 根据任务名称查找任务
	 *
	 * @param taskName 任务名称
	 * @param noTaskId 需要排除的任务Id,null表示不排除
	 * @return
	 */
	public JobDefination findTaskByTaskName(@Param("taskName") String taskName, @Param("noTaskId") Integer noTaskId);
}

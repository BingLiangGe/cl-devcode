/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.schedule.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.schedule.dao.IJobDefinationDao;
import com.chenlai.cloud.paas.schedule.entity.JobDefination;
import com.chenlai.cloud.paas.schedule.entity.JobSchedule;

/**
 * 任务调度服务实现
 * 
 * @author gavinzhou
 */
@Service
public class JobDefinationServiceImpl implements IJobDefinationService {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IJobDefinationDao taskDao;

	@Autowired
	private IJobScheduleService jobScheduleService;

	@Override
	public List<JobDefination> findTaskList(JobDefination task) {
		return taskDao.findTaskList(task);
	}

	@Override
	public void saveTask(JobDefination task) {
		if (task != null) {
			taskDao.saveTask(task);
		}
	}

	@Override
	public void deleteTask(Integer taskId) {
		if (null != taskId) {
			taskDao.deleteTask(taskId);
		}
	}

	@Override
	public StaticExchangeEntity<JobDefination> operationDispense(List<JobDefination> tasks, StaticExchangeEntity<JobDefination> result) {
		if (tasks != null && !tasks.isEmpty()) {
			List<JobDefination> insetList = new ArrayList<JobDefination>();
			List<JobDefination> upTaskList = new ArrayList<JobDefination>();
			List<JobDefination> deleteTaskList = new ArrayList<JobDefination>();
			for (JobDefination task : tasks) {
				if (task.inserted()) {
					insetList.add(task);
					continue;
				}
				if (task.updated()) {
					upTaskList.add(task);
					continue;
				}
				if (task.deleted()) {
					deleteTaskList.add(task);
					continue;
				}
			}
			// 添加
			for (JobDefination addtask : insetList) {
				JobDefination jobDefination = taskDao.findTaskByTaskName(addtask.getTaskName(), null);
				if (jobDefination == null) {
					// 补全任务信息
					addtask.setStrategyName(addtask.getTaskName() + "-strategy");
					addtask.setMaxThreadGroup(1);
					addtask.setAllMaxThreadGroup(1);
					// 保存任务
					saveTask(addtask);
				} else {
					result.setErrorCode("schedule_0002");
					result.setErrorMessage(MessageHelper.getMessage("schedule_0002", new Object[] { addtask.getTaskName() }));
					return result;
				}
			}
			// 更新
			for (JobDefination uptask : upTaskList) {
				JobDefination jobDefination = taskDao.findTaskByTaskName(uptask.getTaskName(), uptask.getTaskId());
				if (jobDefination == null) {
					updateByTask(uptask);
					// 更新zookeeper数据
					List<JobSchedule> jobSchedules = jobScheduleService.findJobScheduleByTaskId(uptask.getTaskId());
					if (!jobSchedules.isEmpty()) {
						for (int i = 0; i < jobSchedules.size(); i++) {
							jobScheduleService.upJobSchedule(jobSchedules.get(i));
						}
					}
				} else {
					result.setErrorCode("schedule_0002");
					result.setErrorMessage(MessageHelper.getMessage("schedule_0002", new Object[] { uptask.getTaskName() }));
					return result;
				}
			}
			// 删除
			for (JobDefination deltask : deleteTaskList) {
				Integer taskId = deltask.getTaskId();
				// 删除zookeeper数据
				List<JobSchedule> jobSchedules = jobScheduleService.findJobScheduleByTaskId(taskId);
				if (!jobSchedules.isEmpty()) {
					result.setErrorCode("schedule_0004");
					result.setErrorMessage(MessageHelper.getMessage("schedule_0004", new Object[] { deltask.getTaskName() }));
					return result;
				} else {
					deleteTask(taskId);
				}
			}
		}
		return result;
	}

	@Override
	public void updateByTask(JobDefination task) {
		if (task != null) {
			taskDao.updateByTask(task);
		}
	}

	@Override
	public JobDefination findTaskById(Integer taskId) {
		JobDefination defination = new JobDefination();
		if (null != taskId) {
			defination = taskDao.findTaskById(taskId);
		}
		return defination;
	}

}

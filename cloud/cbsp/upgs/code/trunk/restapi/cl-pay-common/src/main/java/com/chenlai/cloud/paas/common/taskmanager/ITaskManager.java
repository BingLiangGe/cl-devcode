/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.taskmanager;

/**
 * 任务管理
 * 
 * @author Swing.Luo
 */
public interface ITaskManager {

	/**
	 * 
	 * 任务处理
	 *
	 * @param task
	 */
	public void executeTask(ITask task);
}

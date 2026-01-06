/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.taskmanager;

/**
 * 任务对象
 * 
 * @author Administrator
 */
public interface ITask extends Runnable {

	/**
	 * 释放内存
	 */
	public void release();

	/**
	 * 释放内存
	 */
	public void execute();
}

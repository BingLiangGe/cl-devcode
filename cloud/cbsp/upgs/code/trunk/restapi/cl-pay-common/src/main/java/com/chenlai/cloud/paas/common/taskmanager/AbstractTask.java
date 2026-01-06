/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.taskmanager;

/**
 * 
 * 
 * @author Administrator
 */
public abstract class AbstractTask implements ITask {

	@Override
	public void run() {
		try {
			// 执行任务
			execute();
		} finally {
			// 是否内存
			release();
		}
	}
}

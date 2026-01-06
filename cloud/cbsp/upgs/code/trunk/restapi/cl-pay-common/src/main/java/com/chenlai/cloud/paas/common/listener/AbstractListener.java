/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 监听服务基类
 * 
 * @author Swing
 */
public abstract class AbstractListener {

	protected Logger logger = LoggerFactory.getLogger(this.getClass());

	/**
	 * 运行状态
	 */
	protected boolean isRunning = false;

	public AbstractListener() {
		init();
	}

	/**
	 * 定时任务线程
	 */
	private Thread timeThread = null;

	/**
	 * 
	 * 设置线程
	 *
	 * @param runner
	 */
	protected void setRunnable(Runnable runner) {
		timeThread = new Thread(runner);
	}

	/**
	 * 
	 * 设置
	 *
	 */
	protected abstract void init();

	/**
	 * 
	 * 启动任务
	 *
	 */
	public void start() {
		isRunning = true;
		timeThread.start();
	}

	/**
	 * 
	 * 停止
	 *
	 */
	public void stop() {
		isRunning = false;
	}
}

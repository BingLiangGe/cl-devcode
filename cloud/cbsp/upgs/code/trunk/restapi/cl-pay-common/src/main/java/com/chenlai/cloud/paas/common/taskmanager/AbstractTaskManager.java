/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.taskmanager;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * 多线程任务处理基类
 * 
 * @author Swing
 */
public abstract class AbstractTaskManager implements ITaskManager {

	protected ThreadPoolExecutor executor;

	/**
	 * 线程池维护线程的最少数量
	 */
	protected int corePoolSize = 5;

	/**
	 * 线程池维护线程的最大数量
	 */
	protected int maximumPoolSize = 5;

	/**
	 * 线程池维护线程所允许的空闲时间
	 */
	protected int keepAliveTime = 5;

	/**
	 * 工作现场数量
	 */
	protected int workSize = 5000;

	private BlockingQueue<Runnable> workQueue = null;

	public void init() {
		workQueue = new ArrayBlockingQueue<Runnable>(workSize);
		executor = new ThreadPoolExecutor(corePoolSize, maximumPoolSize, keepAliveTime, TimeUnit.SECONDS, workQueue);
	}
}

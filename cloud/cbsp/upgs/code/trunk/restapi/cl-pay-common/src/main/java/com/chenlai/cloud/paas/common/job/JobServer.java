/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.job;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 定时任务基类
 * 
 * @author swing.luo
 */
public abstract class JobServer {

	protected Logger logger = LoggerFactory.getLogger(this.getClass());

	/**
	 * 
	 * 业务处理
	 *
	 */
	public abstract void handler();

}

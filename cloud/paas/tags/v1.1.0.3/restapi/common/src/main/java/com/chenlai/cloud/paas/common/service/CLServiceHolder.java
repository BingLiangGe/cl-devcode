/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.service;

/**
 * 数据源操作
 * 
 * @author Terry.Zhong
 */
public class CLServiceHolder {

	/**
	 * 线程本地环境
	 */
	private static final ThreadLocal<CLServiceContext> CONTEXTS = new ThreadLocal<CLServiceContext>();

	/**
	 * 设置上下文
	 *
	 * @param datasource 上下文对象
	 */
	public static void setServiceContext(CLServiceContext context) {
		CONTEXTS.set(context);
	}

	/**
	 * 获取上下文
	 *
	 * @return 上下文
	 */
	public static CLServiceContext getServiceContext() {
		return (CLServiceContext) CONTEXTS.get();
	}

	/**
	 * 清除上下文
	 * 
	 */
	public static void clearServiceContext() {
		CONTEXTS.remove();
	}
}

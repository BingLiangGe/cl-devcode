/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizlog.model;

/**
 * 日志操作
 * 
 * @author vincent.deng
 */
public enum BizLogAction {
	/**
	 * 修改
	 */
	UPDATE("update"),
	/**
	 * 删除
	 */
	DELETE("delete"),
	/**
	 * 所有
	 */
	ALL("all");

	private String value;

	/**
	 * @param value
	 */
	private BizLogAction(String value) {
		this.value = value;
	}

	/**
	 * @return the value
	 */
	public String getValue() {
		return value;
	}
}

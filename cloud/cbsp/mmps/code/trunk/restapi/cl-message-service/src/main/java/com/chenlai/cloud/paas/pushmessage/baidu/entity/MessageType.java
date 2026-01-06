/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.pushmessage.baidu.entity;

/**
 * 消息推送实体，参考百度云定义
 * 
 * @author gavinzhou
 */
public enum MessageType {

	/**
	 * 通知 - 1
	 */
	NOTIFICATION("通知", 1),

	/**
	 * 公告 - 0
	 */
	NOTICE("公告", 0);

	/**
	 * 名称
	 */
	private String name;

	/**
	 * 值
	 */
	private int value;

	/**
	 * 构造函数
	 *
	 * @param name 名称
	 * @param value 值
	 */
	private MessageType(String name, int value) {
		this.name = name;
		this.value = value;
	}

	/**
	 * 获取名称
	 *
	 * @return name 名称
	 */
	public String getName() {
		return name;
	}

	/**
	 * 设置名称
	 * 
	 * @param name 名称
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * 获取值
	 *
	 * @return value 值
	 */
	public int getValue() {
		return value;
	}

	/**
	 * 设置值
	 * 
	 * @param value 值
	 */
	public void setValue(int value) {
		this.value = value;
	}
}

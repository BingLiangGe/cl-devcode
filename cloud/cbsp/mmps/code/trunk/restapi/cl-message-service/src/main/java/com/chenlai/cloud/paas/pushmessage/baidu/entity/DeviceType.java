/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.pushmessage.baidu.entity;

/**
 * 设备类型的枚举类
 * 
 * @author Terry.Zhong
 */
public enum DeviceType {

	/**
	 * web - 1
	 */
	WEB("web", 1),

	/**
	 * pc - 2
	 */
	PC("pc", 2),

	/**
	 * android - 3
	 */
	ANDROID("android", 3),

	/**
	 * ios - 4
	 */
	IOS("ios", 4),

	/**
	 * wp - 5
	 */
	WP("wp", 5);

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
	private DeviceType(String name, int value) {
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

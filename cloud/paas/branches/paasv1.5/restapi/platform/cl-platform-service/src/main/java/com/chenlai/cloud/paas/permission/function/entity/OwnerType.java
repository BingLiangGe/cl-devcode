/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.entity;

/**
 * 权限所属类型
 * 
 * @author swing.luo
 */
public enum OwnerType {

	USER(1), ROLE(2), BRACH(3);

	// 定义私有变量
	private int code;

	// 构造函数，枚举类型只能为私有
	private OwnerType(int code) {
		this.code = code;
	}

	/**
	 * 
	 * 获取对象的值
	 *
	 * @return
	 */
	public int getValue() {
		return code;
	}

	/**
	 * 
	 * 匹配是否等于
	 *
	 * @param other
	 * @return
	 */
	public boolean equals(Integer other) {
		if (other == null) {
			return false;
		}
		return other.equals(this.getValue());
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.upload.utils;

/**
 * 揽件、签收件、扫描件上传状态枚举
 * 
 * @author infi.wang
 */
public enum BillStatus {
	UPLOADED(1, "已上传"), ERROR(2, "错误");

	private Integer value;

	private String name;

	private BillStatus(Integer value, String name) {
		this.value = value;
		this.name = name;
	}

	public Integer getValue() {
		return value;
	}

	public String getName() {
		return name;
	}

}

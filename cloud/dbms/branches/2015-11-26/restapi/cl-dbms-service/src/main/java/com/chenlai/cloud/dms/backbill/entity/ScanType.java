/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.backbill.entity;

/**
 * 回单扫描类型的枚举类
 * 
 * @author wolf.lang
 */
public enum ScanType {
	// 1-收件扫描；2-发件扫描；3-到件扫描；4-返件扫描
	pickup("1"), sender("2"), arrival("3"), back("4");

	private final String value;

	public String getValue() {
		return value;
	}

	ScanType(String value) {
		this.value = value;
	}
}
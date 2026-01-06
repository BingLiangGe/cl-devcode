/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util.enums;

/**
 *  枚举基类
 * 
 * @auther infi.wang	
 */
public interface EnumBase {
	
	/**
	 * 
	 * 获取枚举值
	 *
	 * @return 返回枚举值
	 */
	public int getValue();

	/**
	 * 获取枚举的显示文本。
	 * 
	 * @return 显示文本。
	 */
	public String getText();
}


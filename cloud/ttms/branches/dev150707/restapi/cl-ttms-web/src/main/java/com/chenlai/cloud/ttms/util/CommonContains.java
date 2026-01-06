/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.util;

/**
 * 常量接口
 * 
 * @auther piano.pi
 */
public interface CommonContains {

	/**
	 * 初始版本
	 */
	public static final Integer INIT_VESION = 0;

	/**
	 * 租户表表名
	 */
	public static final String DB_TABLE_TENANT = "tenant";

	/**
	 * 租户表增量配置boId
	 */
	public static final Integer DB_TABLE_TENANT_BO_ID = 1;

	/**
	 * 目的地表表名
	 */
	public static final String DB_TABLE_DESTINATION = "destination";

	/**
	 * 目的地表增量配置boId
	 */
	public static final Integer DB_TABLE_DESTINATION_BO_ID = 2;

	/**
	 * 网点表表名
	 */
	public static final String DB_TABLE_SITE = "site";

	/**
	 * 网点表增量配置boId
	 */
	public static final Integer DB_TABLE_SITE_BO_ID = 3;

	/**
	 * 字典表
	 */
	public static final String DB_TABLE_DICT = "dict";

	/**
	 * 字典表增量配置boId
	 */
	public static final Integer DB_TABLE_DICT_BO_ID = 4;

	/**
	 * 字典表
	 */
	public static final String DB_TABLE_DICITEM = "dicitem";

	/**
	 * 字典表增量配置boId
	 */
	public static final Integer DB_TABLE_DICITEM_BO_ID = 5;

	/**
	 * 用户表
	 */
	public static final String DB_TABLE_USER = "user";

	/**
	 * 用户表增量配置boId
	 */
	public static final Integer DB_TABLE_USER_BO_ID = 6;

	/**
	 * 客户表
	 */
	public static final String DB_TABLE_CUSTOMER = "customer";

	/**
	 * 客户表增量配置boId
	 */
	public static final Integer DB_TABLE_CUSTOMER_BO_ID = 7;

	/**
	 * 购买
	 */
	public static final Integer DEVICE_STATUS_0 = 0;

	/**
	 * 借用
	 */
	public static final Integer DEVICE_STATUS_1 = 1;

	/**
	 * 测试
	 */
	public static final Integer DEVICE_STATUS_2 = 2;

	/**
	 * 归还
	 */
	public static final Integer DEVICE_STATUS_3 = 3;

	/**
	 * 作废
	 */
	public static final Integer DEVICE_STATUS_4 = 4;

	/**
	 * 是否是多租户
	 */
	public static final String MULTITENANT = "multi.tenant";

	/**
	 * 删除标记
	 */
	public static final Integer DELETE_TRUE = 0;

	/**
	 * 非删除标记
	 */
	public static final Integer DELETE_FALSE = 1;

	/**
	 * 验证码
	 */
	public static final String SESSION_VALIDATECODE = "VALIDATIONCODE:";// 验证码

	/**
	 * 用户信息
	 */
	public static final String SESSION_USER = "ems:session:user:";

	/**
	 * 用户信息
	 */
	public static final String SESSION = "SESSION:";

	/**
	 * EMS终端管理系统
	 */
	public static final String ETMS = "ETMS:";

	/**
	 * EMS扫描应用APP
	 */
	public static final String ESA = "ESA:";

	/**
	 * EMS扫描应用APP
	 */
	public static final String TSA = "TSA:";

	/**
	 * token参数名
	 */
	public final static String PARAM_TOKEN = "token";

}

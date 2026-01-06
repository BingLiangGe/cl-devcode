/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.service;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 数据源的注解标签
 *
 * @author Terry.Zhong
 */
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface CLProduct {

	String name() default CLProduct.DB_CHENLAI_PAAS;

	/**
	 * PASS数据库
	 */
	public static String DB_CHENLAI_PAAS = "PAAS";

	/**
	 * TMS数据库
	 */
	public static String DB_CHENLAI_TMS = "TMS";

	/**
	 * TTMS数据库
	 */
	public static String DB_CHENLAI_TTMS = "TTMS";

	/**
	 * WMS数据库
	 */
	public static String DB_CHENLAI_WMS = "WMS";
}
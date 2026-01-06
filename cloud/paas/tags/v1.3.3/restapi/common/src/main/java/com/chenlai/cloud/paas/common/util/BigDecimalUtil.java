/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import java.math.BigDecimal;

import org.apache.log4j.Logger;

/**
 * BigDecimal 数据计算工具类
 * 
 * @author Summer.Wu
 */
public class BigDecimalUtil {

	/**
	 * log
	 */
	private final static Logger log = Logger.getLogger(BigDecimalUtil.class);

	/**
	 * 加法 d1 + d2
	 *
	 * @param d1
	 * @param d2
	 * @return
	 */
	public static Double add(Double d1, Double d2) {
		if (d1 == null || d2 == null) {
			return null;
		}
		BigDecimal d1BD = new BigDecimal(d1);
		BigDecimal d2BD = new BigDecimal(d2);
		try {
			return d1BD.add(d2BD).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 减法 d1 - d2
	 *
	 * @param d1
	 * @param d2
	 * @return
	 */
	public static Double subtract(Double d1, Double d2) {
		if (d1 == null || d2 == null) {
			return null;
		}
		BigDecimal d1BD = new BigDecimal(d1);
		BigDecimal d2BD = new BigDecimal(d2);
		try {
			return d1BD.subtract(d2BD).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 乘法 d1 X d2
	 *
	 * @param d1
	 * @param d2
	 * @return
	 */
	public static Double multiply(Double d1, Double d2) {
		if (d1 == null || d2 == null) {
			return null;
		}
		BigDecimal d1BD = new BigDecimal(d1);
		BigDecimal d2BD = new BigDecimal(d2);
		try {
			return d1BD.multiply(d2BD).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 除法 d1 / d2
	 *
	 * @param d1
	 * @param d2
	 * @return
	 */
	public static Double divide(Double d1, Double d2) {
		if (d1 == null || d2 == null) {
			return null;
		}
		try {
			BigDecimal d1BD = new BigDecimal(d1);
			BigDecimal d2BD = new BigDecimal(d2);
			return d1BD.divide(d2BD).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}
}

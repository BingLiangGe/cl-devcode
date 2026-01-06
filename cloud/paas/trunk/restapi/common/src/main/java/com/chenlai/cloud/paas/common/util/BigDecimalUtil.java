/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import java.math.BigDecimal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * BigDecimal 数据计算工具类
 * 
 * @author Summer.Wu
 */
public class BigDecimalUtil {

	/**
	 * log
	 */
	private final static Logger log = LoggerFactory.getLogger(BigDecimalUtil.class);

	/**
	 * 加法 bigDecimal + augend
	 *
	 * @param bigDecimal ：加数
	 * @param augend ：被加数
	 * @return
	 */
	public static Double add(Double bigDecimal, Double augend) {
		if (bigDecimal == null || augend == null) {
			return null;
		}
		BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
		BigDecimal augendBD = new BigDecimal(augend);
		try {
			return bigDecimalBD.add(augendBD).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 减法 bigDecimal - subtrahend
	 *
	 * @param bigDecimal ： 减数
	 * @param subtrahend ： 被减数
	 * @return
	 */
	public static Double subtract(Double bigDecimal, Double subtrahend) {
		if (bigDecimal == null || subtrahend == null) {
			return null;
		}
		BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
		BigDecimal subtrahendBD = new BigDecimal(subtrahend);
		try {
			return bigDecimalBD.subtract(subtrahendBD).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 乘法 bigDecimal X multiplicand
	 *
	 * @param bigDecimal ：乘数
	 * @param multiplicand ： 被乘数
	 * @return
	 */
	public static Double multiply(Double bigDecimal, Double multiplicand) {
		if (bigDecimal == null || multiplicand == null) {
			return null;
		}
		BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
		BigDecimal multiplicandBD = new BigDecimal(multiplicand);
		try {
			return bigDecimalBD.multiply(multiplicandBD).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 除法 bigDecimal / divisor
	 *
	 * @param bigDecimal ：除数
	 * @param divisor ： 被除数
	 * @return
	 */
	public static Double divide(Double bigDecimal, Double divisor) {
		if (bigDecimal == null || divisor == null) {
			return null;
		}
		try {
			BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
			BigDecimal divisorBD = new BigDecimal(divisor);
			return bigDecimalBD.divide(divisorBD).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 加法 bigDecimal + augend
	 *
	 * @param bigDecimal ：加数
	 * @param augend ：被加数
	 * @param newScale ：小数后面的位数
	 * @return
	 */
	public static Double add(Double bigDecimal, Double augend, int newScale) {
		if (bigDecimal == null || augend == null) {
			return null;
		}
		BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
		BigDecimal augendBD = new BigDecimal(augend);
		try {
			return bigDecimalBD.add(augendBD).setScale(newScale).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 减法 bigDecimal - subtrahend
	 *
	 * @param bigDecimal ： 减数
	 * @param subtrahend ： 被减数
	 * @param newScale ：小数后面的位数
	 * @return
	 */
	public static Double subtract(Double bigDecimal, Double subtrahend, int newScale) {
		if (bigDecimal == null || subtrahend == null) {
			return null;
		}
		BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
		BigDecimal subtrahendBD = new BigDecimal(subtrahend);
		try {
			return bigDecimalBD.subtract(subtrahendBD).setScale(newScale).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 乘法 bigDecimal X multiplicand
	 *
	 * @param bigDecimal ：乘数
	 * @param multiplicand ： 被乘数
	 * @param newScale ：小数后面的位数
	 * @return
	 */
	public static Double multiply(Double bigDecimal, Double multiplicand, int newScale) {
		if (bigDecimal == null || multiplicand == null) {
			return null;
		}
		BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
		BigDecimal multiplicandBD = new BigDecimal(multiplicand);
		try {
			return bigDecimalBD.multiply(multiplicandBD).setScale(newScale).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 除法 bigDecimal / divisor
	 *
	 * @param bigDecimal ：除数
	 * @param divisor ： 被除数
	 * @param newScale ：小数后面的位数
	 * @return
	 */
	public static Double divide(Double bigDecimal, Double divisor, int newScale) {
		if (bigDecimal == null || divisor == null) {
			return null;
		}
		try {
			BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
			BigDecimal divisorBD = new BigDecimal(divisor);
			return bigDecimalBD.divide(divisorBD).setScale(newScale).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 加法 bigDecimal + augend
	 *
	 * @param bigDecimal ：加数
	 * @param augend ：被加数
	 * @param newScale ：小数后面的位数
	 * @param roundingMode：舍入模式
	 * @return
	 */
	public static Double add(Double bigDecimal, Double augend, int newScale, int roundingMode) {
		if (bigDecimal == null || augend == null) {
			return null;
		}
		BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
		BigDecimal augendBD = new BigDecimal(augend);
		try {
			return bigDecimalBD.add(augendBD).setScale(newScale, roundingMode).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 减法 bigDecimal - subtrahend
	 *
	 * @param bigDecimal ： 减数
	 * @param subtrahend ： 被减数
	 * @param newScale ：小数后面的位数
	 * @param roundingMode：舍入模式
	 * @return
	 */
	public static Double subtract(Double bigDecimal, Double subtrahend, int newScale, int roundingMode) {
		if (bigDecimal == null || subtrahend == null) {
			return null;
		}
		BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
		BigDecimal subtrahendBD = new BigDecimal(subtrahend);
		try {
			return bigDecimalBD.subtract(subtrahendBD).setScale(newScale, roundingMode).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 乘法 bigDecimal X multiplicand
	 *
	 * @param bigDecimal ：乘数
	 * @param multiplicand ： 被乘数
	 * @param newScale ：小数后面的位数
	 * @param roundingMode：舍入模式
	 * @return
	 */
	public static Double multiply(Double bigDecimal, Double multiplicand, int newScale, int roundingMode) {
		if (bigDecimal == null || multiplicand == null) {
			return null;
		}
		BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
		BigDecimal multiplicandBD = new BigDecimal(multiplicand);
		try {
			return bigDecimalBD.multiply(multiplicandBD).setScale(newScale, roundingMode).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}

	/**
	 * 除法 bigDecimal / divisor
	 *
	 * @param bigDecimal ：除数
	 * @param divisor ： 被除数
	 * @param newScale ：小数后面的位数
	 * @param roundingMode：舍入模式
	 * @return
	 */
	public static Double divide(Double bigDecimal, Double divisor, int newScale, int roundingMode) {
		if (bigDecimal == null || divisor == null) {
			return null;
		}
		try {
			BigDecimal bigDecimalBD = new BigDecimal(bigDecimal);
			BigDecimal divisorBD = new BigDecimal(divisor);
			return bigDecimalBD.divide(divisorBD).setScale(newScale, roundingMode).doubleValue();
		} catch (Exception e) {
			log.error("数据计算异常！");
		}
		return null;
	}
}

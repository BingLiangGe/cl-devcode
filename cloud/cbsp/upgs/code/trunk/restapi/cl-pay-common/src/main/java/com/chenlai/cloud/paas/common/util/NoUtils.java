/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import java.util.Random;

/**
 * 单号工具类，支付订单号，退款订单号，通知ID等
 * 
 * @author swing.luo
 */
public class NoUtils {

	private final static String PAY_NO = "Z";

	private final static String REFUND_NO = "T";

	private final static String NOTIFY_NO = "N";

	/**
	 * 
	 * 时间搓 ：yyyyMMddHHmmss
	 * 
	 * @return
	 */
	private static String timeStr() {
		return DateUtils.dateToStr(DateUtils.getNow(), "yyyyMMddHHmmss");
	}

	/**
	 * 
	 * 生成5位随机数字
	 * 
	 * @return
	 */
	private static String randomStr() {
		StringBuffer result = new StringBuffer();
		Random random = new Random();
		for (int i = 0; i < 5; i++) {
			result.append(random.nextInt(10));
		}
		return result.toString();
	}

	/**
	 * 
	 * 生成订单号
	 * 
	 * @return
	 */
	private static String builderNo(String prefix) {
		StringBuilder builder = new StringBuilder(prefix);
		builder.append(timeStr()).append(randomStr()).append(randomStr());
		return builder.toString();
	}

	/**
	 * 
	 * 生成支付订单号 <br>
	 * 单号由四个部分组成，前缀+时间搓+随机串1+随机串2<br>
	 * 
	 * @return 完整样例：Z211510101259591234567890
	 */
	public static String payNo() {
		return builderNo(PAY_NO);
	}

	/**
	 * 
	 * 生成退款订单号 <br>
	 * 单号由四个部分组成，前缀+时间搓+随机串1+随机串2<br>
	 * 
	 * @return 完整样例：T211510101259591234567890
	 */
	public static String refundNo() {
		return builderNo(REFUND_NO);
	}

	/**
	 * 
	 * 生成通知ID <br>
	 * 单号由四个部分组成，前缀+时间搓+随机串1+随机串2<br>
	 * 
	 * @return 完整样例：N211510101259591234567890
	 */
	public static String notifyNo() {
		return builderNo(NOTIFY_NO);
	}

	/**
	 * 
	 * 支付宝 退款需要的批次号<br>
	 * 单号由三个部分组成，时间搓+随机串1+随机串2<br>
	 * 
	 * @return 完整样例：N211510101259591234567890
	 */
	public static String aliBatchNo() {
		return builderNo("");
	}

	public static void main(String[] args) {
		String no = NoUtils.payNo();
		no = NoUtils.refundNo();
		System.out.println(no);
		// for (int i = 0; i < 100; i++)
		// System.out.println(randomStr());
	}

}

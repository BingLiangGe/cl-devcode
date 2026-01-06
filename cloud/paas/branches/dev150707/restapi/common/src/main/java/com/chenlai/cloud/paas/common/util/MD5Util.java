/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import java.security.MessageDigest;

import org.apache.commons.lang.StringUtils;

/**
 * MD5加密工具
 * 
 * @author swing.luo
 */
public class MD5Util {

	private final static String CHARTSETNAME = "UTF-8";

	/**
	 * MD5 加密 转成成大写
	 *
	 * @param origin
	 * @return
	 */
	public static String MD5(String origin) {
		if (StringUtils.isBlank(origin)) {
			return null;
		}
		String resultString = MD5Encode(origin, CHARTSETNAME);
		if (resultString != null && !resultString.isEmpty()) {
			return resultString.toUpperCase();
		}
		return resultString;
	}

	/**
	 * MD5 加密
	 *
	 * @param origin
	 * @return
	 */
	public static String md5(String origin) {
		if (StringUtils.isBlank(origin)) {
			return null;
		}
		String resultString = MD5Encode(origin, CHARTSETNAME);
		return resultString;
	}

	/**
	 * MD5 比较 匹配origin 加密后是否等于md5
	 * 
	 * @param origin 密码， 未加密
	 * @param md5 已加密字符串
	 * @return
	 */
	public static boolean compareMD5(String origin, String md5) {
		String result = MD5(origin);
		return md5.equals(result);
	}

	/**
	 * MD5加密
	 * 
	 * @param str
	 * @param charsetname
	 * @return
	 */
	public static String MD5Encode(String str, String charsetname) {
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			md.update(str.getBytes(charsetname));
			byte[] byteDigest = md.digest();
			int i;
			StringBuffer buf = new StringBuffer("");
			for (int offset = 0; offset < byteDigest.length; offset++) {
				i = byteDigest[offset];
				if (i < 0)
					i += 256;
				if (i < 16)
					buf.append("0");
				buf.append(Integer.toHexString(i));
			}
			return buf.toString();
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
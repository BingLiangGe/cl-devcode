package com.chenlai.cloud.ems.util;

import java.security.MessageDigest;
import java.util.Random;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * MD5加密,解密 2015-03-11 为了满足忘记密码,找回密码的功能, 将原来的swing luo编写的不可解密的类,改为了现在的可逆的MD5功能
 * 
 * @author demo
 *
 */
public class MD5Utils {
	/**
	 * /** log
	 */
	private static Logger log = LoggerFactory.getLogger(MD5Utils.class);

	/***
	 * MD5加码 生成32位md5码
	 */
	public static String encodeStr(String inStr) {
		if (StringUtils.isBlank(inStr)) {
			return null;
		}
		MessageDigest md5 = null;
		try {
			md5 = MessageDigest.getInstance("MD5");
		} catch (Exception e) {
			log.error("加密失败", e);
			return "";
		}
		char[] charArray = inStr.toCharArray();
		byte[] byteArray = new byte[charArray.length];

		for (int i = 0; i < charArray.length; i++)
			byteArray[i] = (byte) charArray[i];
		byte[] md5Bytes = md5.digest(byteArray);
		StringBuffer hexValue = new StringBuffer();
		for (int i = 0; i < md5Bytes.length; i++) {
			int val = (md5Bytes[i]) & 0xff;
			if (val < 16)
				hexValue.append("0");
			hexValue.append(Integer.toHexString(val));
		}
		return hexValue.toString();

	}

	/**
	 * MD5 比较 匹配origin 加密后是否等于md5
	 * 
	 * @param origin 密码， 未加密
	 * @param md5 已加密字符串
	 * @return
	 */
	public static boolean compareMD5(String origin, String md5) {
		String result = encodeStr(origin);
		return md5.equals(result);
	}

	/**
	 * 获取count个随机数
	 * 
	 * @param count 随机数个数
	 * @return
	 */
	public static String randomFour(int count) {
		StringBuffer sb = new StringBuffer();
		String str = "0123456789";
		Random r = new Random();
		for (int i = 0; i < count; i++) {
			int num = r.nextInt(str.length());
			sb.append(str.charAt(num));
			str = str.replace((str.charAt(num) + ""), "");
		}
		return sb.toString();
	}

	public static void main(String[] args) {

		System.out.println(MD5Utils.randomFour(4));
	}

	/**
	 * 加密解密算法 执行一次加密，两次解密
	 */
	public static String decodeStr(String inStr) {
		if (StringUtils.isBlank(inStr)) {
			return null;
		}
		char[] a = inStr.toCharArray();
		for (int i = 0; i < a.length; i++) {
			a[i] = (char) (a[i] ^ 't');
		}
		String s = new String(a);
		return s;

	}

	// 测试主函数
	// public static void main(String args[]) {
	// String s = new String("123456");
	// String enstr = encodeStr("123456");
	// System.out.println("原始：" + s);
	// System.out.println("MD5后：" + enstr); //chenlai2014(MD5)=>8a306c7d982c57db7639f163e35ba0ae
	// //123456(MD5)=>e10adc3949ba59abbe56e057f20f883e
	// System.out.println("解密的：" + decodeStr(decodeStr(enstr)));//chenlai2014(解密)=>8a306c7d982c57db7639f163e35ba0ae
	// }

}

// ================以下代码为原来swing luo编写的代码====================
/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved. package com.chenlai.cloud.ems.util; import java.security.MessageDigest; import
 * org.apache.commons.lang.StringUtils;
 *//**
 * 
 * MD5加密工具
 * 
 * @auther swing.luo
 */
/*
 * public class CopyOfMD5Utils{
 *//**
 * 编码
 */
/*
 * private final static String CHARTSETNAME = "UTF-8";
 *//**
 * MD5 加密 转成成大写
 *
 * @param origin
 * @return
 */
/*
 * public static String MD5(String origin) { if(StringUtils.isBlank(origin)){ return null; } String resultString = MD5Encode(origin,CHARTSETNAME);
 * if(resultString != null && !resultString.isEmpty()){ return resultString.toUpperCase(); } return resultString; }
 *//**
 * 
 * MD5 加密
 *
 * @param origin
 * @return
 */
/*
 * public static String md5(String origin) { if(StringUtils.isBlank(origin)){ return null; } String resultString = MD5Encode(origin,CHARTSETNAME);
 * return resultString; }
 *//**
 * MD5 比较 匹配origin 加密后是否等于md5
 * 
 * @param origin 密码， 未加密
 * @param md5 已加密字符串
 * @return
 */
/*
 * public static boolean compareMD5(String origin,String md5) { String result =MD5(origin); return md5.equals(result); }
 *//**
 * MD5加密
 * 
 * @param str
 * @param charsetname
 * @return
 */
/*
 * public static String MD5Encode(String str,String charsetname) { try { MessageDigest md = MessageDigest.getInstance("MD5");
 * md.update(str.getBytes(charsetname)); byte[] byteDigest = md.digest(); int i; StringBuffer buf = new StringBuffer(""); for (int offset = 0; offset
 * < byteDigest.length; offset++) { i = byteDigest[offset]; if (i < 0) i += 256; if (i < 16) buf.append("0"); buf.append(Integer.toHexString(i)); }
 * return buf.toString(); } catch (Exception e) { e.printStackTrace(); return null; } } }
 */


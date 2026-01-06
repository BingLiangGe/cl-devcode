/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.pay.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 签名帮助类 功能：签名工具类生成<br>
 * 修改日期：2015-10-26 <br>
 * 说明： 以下代码只是为了方便业务系统测试而提供的样例代码，业务可以根据自己网站的需要，按照技术文档编写,并非一定要使用该代码。 该代码仅供参考
 * 
 * @author Swing.luo
 */
public class SignHelper {

	// 字符编码格式 utf-8 ，不要修改此编码集
	public static String input_charset = "utf-8";

	/**
	 * 生成签名结果
	 * 
	 * @param sPara 请求前的参数
	 * @param productKey 产品秘钥
	 * @return 签名结果字符串
	 */
	public static String buildMysign(Map<String, String> paramMap, String productKey) {
		// 除去数组中的空值和签名参数
		Map<String, String> signPara = paraFilter(paramMap);
		// 如果参数为空则直接返回
		if (signPara.isEmpty()) {
			return "";
		}
		String prestr = createLinkString(signPara); // 把数组所有元素，按照“参数=参数值”的模式用“&”字符拼接成字符串
		String mysign = MD5Helper.sign(prestr, productKey, input_charset);
		return mysign.toUpperCase();
	}

	/**
	 * 
	 * 验证签名是否正确
	 *
	 * @param paramMap 需要签名的参数
	 * @param productKey 产品秘钥
	 * @param sign 需要对比的签名串
	 * @return 成功返回true，失败返回false
	 */
	public static boolean verifySign(Map<String, String> paramMap, String productKey, String sign) {
		String mysign = buildMysign(paramMap, productKey);
		return mysign.equals(sign);
	}

	/**
	 * 除去数组中的空值和签名参数
	 * 
	 * @param paramMap 签名参数组
	 * @return 去掉空值与签名参数后的新签名参数组
	 */
	private static Map<String, String> paraFilter(Map<String, String> paramMap) {
		Map<String, String> result = new HashMap<String, String>();
		if (paramMap == null || paramMap.size() <= 0) {
			return result;
		}
		for (String key : paramMap.keySet()) {
			String value = paramMap.get(key);
			if (value == null || value.equals("") || key.equalsIgnoreCase("sign") || key.equalsIgnoreCase("sign_type")) {
				continue;
			}
			result.put(key, value);
		}
		return result;
	}

	/**
	 * 把数组所有元素排序，并按照“参数=参数值”的模式用“&”字符拼接成字符串
	 * 
	 * @param params 需要排序并参与字符拼接的参数组
	 * @return 拼接后字符串
	 */
	private static String createLinkString(Map<String, String> params) {
		List<String> keys = new ArrayList<String>(params.keySet());
		Collections.sort(keys);
		StringBuffer prestr = new StringBuffer();
		int size = keys.size(), last = size - 1;
		for (int i = 0; i < size; i++) {
			String key = keys.get(i);
			String value = params.get(key);
			prestr.append(key).append("=").append(value);
			if (i < last) {// 拼接时，不包括最后一个&字符
				prestr.append("&");
			}
		}
		return prestr.toString();
	}

	public static void main(String[] args) {
		Map<String, String> paramMap = new HashMap<String, String>();
		paramMap.put("body", "Apple");
		paramMap.put("totalFee", "0.01");
		paramMap.put("productCode", "DMS");
		paramMap.put("subject", "iPhone6s");
		paramMap.put("businessNo", "B00001");
		paramMap.put("returnUrl", "http://localhost:8081/demo/return.do");
		paramMap.put("notifyUrl", "http://localhost:8081/demo/notify.do");
		String sign = SignHelper.buildMysign(paramMap, "123456");
		System.out.println(sign);
	}
}

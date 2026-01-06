/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.helper;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

/**
 * 
 * 参数相关的工具类<br>
 * 修改日期：2015-10-26 <br>
 * 说明： 以下代码只是为了方便业务系统测试而提供的样例代码，业务可以根据自己网站的需要，按照技术文档编写,并非一定要使用该代码。 该代码仅供参考
 * 
 * @author Swing.luo
 */
public class ParameterHelper {

	/**
	 * 
	 * 获取Request的参数信息
	 *
	 * @param request
	 * @return
	 */
	public static Map<String, String> getRequestParam(HttpServletRequest request) {
		// 获取支付宝POST过来反馈信息
		Map<String, String> params = new HashMap<String, String>();
		Map<String, String[]> requestParams = request.getParameterMap();
		for (Iterator<String> iter = requestParams.keySet().iterator(); iter.hasNext();) {
			String name = iter.next();
			String[] values = requestParams.get(name);
			String valueStr = joinArray(values);
			// 乱码解决，这段代码在出现乱码时使用。如果mysign和sign不相等也可以使用这段代码转化
			// valueStr = new String(valueStr.getBytes("ISO-8859-1"), "gbk");
			params.put(name, valueStr);
		}
		return params;
	}

	/**
	 * 把数组所有元素按照","分隔进行拼接：如：["1","2","3"] 输出："1,2,3"
	 * 
	 * @param params 需要参与字符拼接的参数组
	 * @return 拼接后字符串
	 */
	public static String joinArray(String[] paramArray) {
		int size = paramArray != null ? paramArray.length : 0;
		if (size == 0) {
			return "";
		}
		if (size == 1) {
			return paramArray[0];
		}
		StringBuffer result = new StringBuffer("");
		int last = size - 1;
		for (int i = 0; i < size; i++) {
			String param = paramArray[i];
			result.append(param);
			if (i < last) {
				result.append(",");
			}
		}
		return result.toString();
	}
}

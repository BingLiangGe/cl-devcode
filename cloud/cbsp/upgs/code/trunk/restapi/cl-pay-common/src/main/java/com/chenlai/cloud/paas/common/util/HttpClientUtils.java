/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.chenlai.cloud.paas.common.exception.PAYException;

/**
 * HttpClient请求工具类
 * 
 * @author swing.luo
 */
public class HttpClientUtils {

	/**
	 * log
	 */
	private static Logger logger = LoggerFactory.getLogger(HttpClientUtils.class);

	/**
	 * URL第一个参数拼接的问号标识
	 */
	private final static String W = "?";

	/**
	 * URL 参数拼接的=标识
	 */
	private final static String D = "=";

	/**
	 * URL 参数拼接的&标识
	 */
	private final static String Y = "&";

	/**
	 * 字符编码
	 */
	private final static String CHARSET_UTF8 = "utf-8";

	/**
	 * 
	 * Get请求 参数名称与参数值的长度必须保持一致
	 * 
	 * @param _url 请求的URL
	 * @param paramNames 参数名称
	 * @param paramValues 参数值
	 * @return
	 */
	public static String post(String _url, Map<String, String> paramMap) {
		logger.debug("COMMON : http post url : {}", _url);
		HttpPost httpPost = new HttpPost(_url);
		HttpEntity formEntity = null;
		List<NameValuePair> params = null;
		try {
			params = new ArrayList<NameValuePair>();
			// 参数拼接
			for (Map.Entry<String, String> entiry : paramMap.entrySet()) {
				params.add(new BasicNameValuePair(entiry.getKey(), entiry.getValue()));
			}
			formEntity = new UrlEncodedFormEntity(params);
			httpPost.setEntity(formEntity);
			return commonRequest(httpPost);
		} catch (UnsupportedEncodingException e) {
			logger.error("COMMON : http UrlEncodedFormEntity error", e);
			return null;
		}
	}

	/**
	 * 
	 * Get请求 参数名称与参数值的长度必须保持一致
	 * 
	 * @param _url 请求的URL
	 * @param paramNames 参数名称
	 * @param paramValues 参数值
	 * @return
	 */
	public static String post(String _url, String[] paramNames, String[] paramValues) {
		logger.debug("COMMON : http post url : {}", _url);
		HttpPost httpPost = new HttpPost(_url);
		HttpEntity formEntity = null;
		List<NameValuePair> params = null;
		try {
			// 参数名称和参数值不能为空
			if (paramNames == null || paramNames.length == 0 || paramValues == null || paramValues.length == 0) {
				throw new PAYException("HCU1001");
			}
			// 参数名称与参数值不匹配
			if (paramNames.length != paramValues.length) {
				throw new PAYException("HCU1002");
			}
			params = new ArrayList<NameValuePair>();
			int size = paramNames.length;
			// 参数拼接
			for (int i = 0; i < size; i++) {
				params.add(new BasicNameValuePair(paramNames[i], paramValues[i]));
			}
			formEntity = new UrlEncodedFormEntity(params);
			httpPost.setEntity(formEntity);
			return commonRequest(httpPost);
		} catch (UnsupportedEncodingException e) {
			logger.error("COMMON : http UrlEncodedFormEntity error", e);
			return null;
		}
	}

	/**
	 * 
	 * Get请求 参数名称与参数值的长度必须保持一致
	 * 
	 * @param _url 请求的URL
	 * @param paramNames 参数名称
	 * @param paramValues 参数值
	 * @return
	 */
	public static String get(String _url, String[] paramNames, String[] paramValues) {
		return get(builderURL(_url, paramNames, paramValues));
	}

	/**
	 * 
	 * Get请求
	 *
	 * @param _url 请求URL
	 * @return 返回内容
	 */
	public static String get(String _url) {
		logger.debug("COMMON : http get url : {}", _url);
		HttpGet httpGet = new HttpGet(_url);
		return commonRequest(httpGet);
	}

	/**
	 * 
	 * 公共的请求方法
	 *
	 * @param httpRequest 请求方式：HttpGet ，HttpPost
	 * @return
	 */
	private static String commonRequest(HttpRequestBase httpRequest) {
		CloseableHttpClient httpclient = null;
		CloseableHttpResponse response = null;
		HttpEntity responseEntity = null;
		String content = null;
		try {
			httpclient = HttpClients.createDefault();
			response = httpclient.execute(httpRequest);
			responseEntity = response.getEntity();
			content = EntityUtils.toString(responseEntity, CHARSET_UTF8);
			logger.debug("COMMON : http resonse text: {}", content);
			EntityUtils.consume(responseEntity);
		} catch (Exception e) {
			logger.error("COMMON : http request error", e);
			return null;
		} finally {
			try {
				httpRequest.abort();
				if (response != null) {
					response.close();
				}
				if (httpclient != null) {
					httpclient.close();
				}
				httpRequest = null;
				response = null;
				httpclient = null;
			} catch (IOException e) {
				logger.debug("COMMON : httpclient close error.", e);
			}
		}
		return content;
	}

	/**
	 * 
	 * 构建请求URL
	 *
	 * @param _url
	 * @param paramNames
	 * @param paramValues
	 * @return
	 */
	private static String builderURL(String _url, String[] paramNames, String[] paramValues) {
		StringBuffer urlBuffer = new StringBuffer();
		try {
			// 参数名称和参数值不能为空
			if (paramNames == null || paramNames.length == 0 || paramValues == null || paramValues.length == 0) {
				throw new PAYException("HCU1001");
			}
			// 参数名称与参数值不匹配
			if (paramNames.length != paramValues.length) {
				throw new PAYException("HCU1002");
			}
			urlBuffer.append(_url).append(W);
			int i = 0;
			int size = paramNames.length;
			// 参数拼接
			for (;;) {
				urlBuffer.append(paramNames[i]).append(D).append(paramValues[i]);
				i++;
				if (i == size) {
					break;
				}
				urlBuffer.append(Y);
			}
			return urlBuffer.toString();
		} finally {
			urlBuffer = null;
		}
	}

	public static void main(String[] args) {
		String _url = "http://127.0.0.1:8080/pay/addNotify.do?notifyId=10001&notifyNum=1&notifyType=1&success=1";
		HttpClientUtils.get(_url);
	}
}
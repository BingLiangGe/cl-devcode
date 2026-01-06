/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util;

import java.util.HashMap;
import java.util.Map;

import com.chenlai.cloud.ems.util.message.MessageUtils;

/**
 * ResultMap工具类
 * 
 * @auther swing.luo
 */
public class ResultMapUtils {

	/**
	 * 操作成功
	 */
	public static final String SUCCESS = "1";

	/**
	 * 
	 */
	public static final String SYSTEM_ERROR = "9999";

	/**
	 * 状态
	 */
	private final static String STATUS = "status";

	/**
	 * 信息
	 */
	private final static String MESSAGE = "message";

	/**
	 * 
	 * 获取ResultMap
	 *
	 * @return 空Map对象
	 */
	public static Map<String, Object> getResultMap() {
		return new HashMap<String, Object>();
	}

	/**
	 * 
	 * 返回操作成功Map status : 1 messsage : 操作成功
	 * 
	 * @return 操作成功Map对象
	 */
	public static Map<String, Object> getSuccessMap() {
		return getResultMap(SUCCESS);
	}

	/**
	 * 
	 * 返回操作成功Map status : 1 message : 传入message值
	 * 
	 * @param message 显示的信息
	 * @return 操作成功Map对象
	 */
	public static Map<String, Object> getSuccessMap(String message) {
		Map<String, Object> resultMap = getResultMap();
		resultMap.put(STATUS, SUCCESS);
		resultMap.put(MESSAGE, message);
		return resultMap;
	}

	/**
	 * 
	 * 返回Map对象
	 *
	 * @param code 消息编码
	 * @param datas 消息参数
	 * @return @return 返回的map包含status，以及对应的code消息
	 */
	public static Map<String, Object> getResultMap(String code, String... datas) {
		Map<String, Object> resultMap = getResultMap();
		resultMap.put(STATUS, code);
		resultMap.put(MESSAGE, MessageUtils.getMessage(code, datas));
		return resultMap;
	}
}

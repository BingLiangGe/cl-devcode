/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util.message;

import org.apache.commons.lang.StringUtils;

/**
 *  消息工具类
 * 
 * @auther swing.luo	
 */
public class MessageUtils {
	
	

	/**
	 * 左括号
	 */
	private final static String LEFT_BRACE = "{";
	
	/**
	 * 右括号
	 */
	private final static String RIGHT_BRACE = "}";
	
	/**
	 * 消息数据对象
	 */
	private static MessageSession session = MessageSession.getInstance();
	
	

	/**
	 * 
	 * 根据key获取Name
	 *
	 * @param key 消息编号
	 * @return	消息信息
	 */
	public static String getName(String key){
		return session.get(key);
	}
	
	
	
	/**
	 * 
	 * 根据code获取消息
	 *
	 * @param code 消息编号
	 * @param datas 参数
	 * @return	消息信息
	 */
	public static String getMessage(String code,String... datas){
		String msg = session.get(code);
		if(StringUtils.isBlank( msg)){
			return msg;
		} 
		if(datas == null || datas.length < 0){
			return msg;
		}
		String replaceName = null;
		String searchStr = null;
		for(int i = 0 ; i < datas.length ; i++){
			//在消息Session中获取。
			replaceName = getName(datas[i]);
			//判断数据是否为空，为空则直接将参数名设置为替换的值
			if(StringUtils.isBlank(replaceName)){
				replaceName = datas[i];
			}
			searchStr = LEFT_BRACE + i +RIGHT_BRACE;
			msg = StringUtils.replace(msg, searchStr, replaceName);
		}
		return msg;
	}
}


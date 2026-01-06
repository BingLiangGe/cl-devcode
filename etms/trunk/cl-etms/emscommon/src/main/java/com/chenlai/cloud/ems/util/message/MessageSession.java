/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util.message;

import java.util.concurrent.ConcurrentHashMap;

/**
 *  消息数据
 * 
 * @auther swing.luo	
 */
public class MessageSession {
	
	/**
	 * 该类禁止被外部实例化
	 *
	 */
	private MessageSession(){}
	
	/**
	 * 消息数据存放
	 */
	private ConcurrentHashMap<String,String> sessionMap  = new ConcurrentHashMap<String,String>() ;
	
	/**
	 * 单例类
	 */
	private static MessageSession instance = new MessageSession();
	
	
	
	/**
	 * 返回单例对象
	 *
	 * @return 返回单例对象
	 */
	public static MessageSession getInstance(){
		return instance;
	} 
	
	
	/**
	 * 
	 * 添加消息
	 *
	 * @param code    消息编号
	 * @param message	消息内容
	 */
	public void put(String code,String message){
		sessionMap.put(code, message);
	}
	
	/**
	 * 
	 * 获取消息
	 *
	 * @param code 消息编号
	 * @return 消息内容
	 */
	public String get(String code){
		return sessionMap.get(code);
	}
	 
	
	/**
	 * 
	 * 根据code删除消息
	 *
	 * @param code 消息编号
	 * 
	 */
	public void delete(String code){
		sessionMap.remove(code);
	}
	
	
	/**
	 *
	 * 获取消息数量
	 *
	 * @param code
	 * @return
	 */
	public int size(String code){
		return sessionMap.size();
	}
	
	
	
	
	/**
	 * 
	 * 清理所有的数据
	 *
	 */
	public void clear(){
		sessionMap.clear();
	}
}


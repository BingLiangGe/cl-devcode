/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util.message;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *  消息的初始化
 * 
 * @auther swing.luo	
 */
public class MessageManager {
	
	/**
	 * log
	 */
	private Logger log = LoggerFactory.getLogger(this.getClass()); 
	
	/**
	 * 资源文件路径
	 */
	private static final String MESSAGE_RESOURCE = "message/message";
	
	/**
	 * 读取资源配置
	 */
	private static final ResourceBundle RESOURCE_BUNDLE = ResourceBundle.getBundle(MESSAGE_RESOURCE,Locale.getDefault());     
	
	/**
	 * Message
	 */
	private static MessageSession session = MessageSession.getInstance();

	/**
	 * 
	 * 加载启动,如果加载异常，最多加载3次
	 *
	 */
	public void start(){
		//最多加载3次
		for(int i = 0 ; i < 3 ; i++){
			try{
				if(log.isDebugEnabled()){
					log.debug("Message第一次"+(i+1)+"开始加载。");
				}
				handler();
				if(log.isDebugEnabled()){
					log.debug("Message第一次"+(i+1)+"加载成功。");
				}
				//加载成功则退出循环
				return;
			}catch(Exception e){
				 log.error("第一次["+(i+1)+"]加载message.properties异常",e);
			}
		}
		
	}
	
	/**
	 *
	 * 处理方法:将properties的配置消息读取到MessageSession中
	 *
	 */
	public void handler(){
		//获取properties中key
		Set<String> keys = RESOURCE_BUNDLE.keySet();
		//为空则返回
		if(keys == null  || keys.isEmpty()){
			return;
		}
		for (String code : keys) {
			session.put(StringUtils.trim(code), StringUtils.trim(RESOURCE_BUNDLE.getString(code)));
		}
	}

}


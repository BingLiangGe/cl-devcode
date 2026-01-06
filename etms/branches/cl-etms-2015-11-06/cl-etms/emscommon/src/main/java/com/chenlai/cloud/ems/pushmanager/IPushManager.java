/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.pushmanager;

import com.chenlai.cloud.ems.push.PushMessage;

/**
 *  百度推送接口
 * 
 * @auther piano.pi	
 */
public interface IPushManager {
	
	/**
	 * 
	 * 针对单个推送消息.
	 *
	 */
	public void pushSingleMessage(Integer deviceType,String message,Integer messageType,String userId);
	
	
	/**
	 * 
	 * 推送消息给所有.
	 *
	 * @param deviceType
	 * @param message
	 * @param messageType
	 */
	public void pushMessage(Integer deviceType,String message,Integer messageType);
	
	
	/**
	 * 
	 * 添加属性.
	 *
	 * @param title
	 * @param content
	 */
	public void setMessage(PushMessage pushMessage);
	
	
}


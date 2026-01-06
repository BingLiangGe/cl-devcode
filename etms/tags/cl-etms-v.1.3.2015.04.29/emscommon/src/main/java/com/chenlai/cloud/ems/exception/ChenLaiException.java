/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.exception;

import com.chenlai.cloud.ems.util.message.MessageUtils;

/**
 *  自定义系统异常类
 * 
 * @auther swing.luo	
 */
public class ChenLaiException extends RuntimeException {
	
	/**
	 * 序列化id
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 异常编码
	 */
	protected String code;
	
	/**
	 * 异常信息
	 */
	protected String message;

	/**
	 * 
	 * 构造方法 
	 *
	 */
	public ChenLaiException(){}
	
	
	/**
	 * 
	 * 辰来自定义业务异常 
	 * @param e    异常信息
	 * @param code 消息编号
	 * @param  datas 占位符中参数
	 */
	public ChenLaiException(Exception e,String code,String... datas){
		super(e);
		this.setCode(code);
		this.setMessage(MessageUtils.getMessage(code,datas));
	}
	
	
	/**
	 * 
	 * 辰来自定义业务异常 
	 *
	 * @param code 消息编号
	 * @param  datas 占位符中参数
	 */
	public ChenLaiException(String code,String... datas){
		this.setCode(code);
		this.setMessage(MessageUtils.getMessage(code,datas));
	}
	
	
	
	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getMessage() {
		return message;
	}
}


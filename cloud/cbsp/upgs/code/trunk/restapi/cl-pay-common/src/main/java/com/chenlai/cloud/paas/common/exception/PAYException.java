/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.exception;

import com.chenlai.cloud.paas.common.message.MessageHelper;

/**
 * 支付系统异常
 * 
 * @author Swing.Luo
 */
public class PAYException extends RuntimeException {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 错误编码, 与pay_zh_CN.properties配置文件key
	 */
	private String code;

	/**
	 * 
	 * PAYException Constructor.
	 *
	 * @param code
	 */
	public PAYException(String code) {
		super(MessageHelper.getMessage(code));
		setCode(code);
	}

	/**
	 * 
	 * PAYException Constructor.
	 *
	 * @param code
	 */
	public PAYException(String code, Throwable cause) {
		super(MessageHelper.getMessage(code), cause);
		setCode(code);
	}

	/**
	 * 
	 * PAYException Constructor.
	 *
	 * @param code
	 */
	public PAYException(String code, Object[] args) {
		super(MessageHelper.getMessage(code, args));
		setCode(code);
	}

	/**
	 * 
	 * PAYException Constructor.
	 *
	 * @param code
	 */
	public PAYException(String code, Object[] args, Throwable cause) {
		super(MessageHelper.getMessage(code, args), cause);
		setCode(code);
	}

	/**
	 * 
	 * 获取 错误编码
	 *
	 * @return
	 */
	public String getCode() {
		return code;
	}

	/**
	 * 
	 * 设置 错误编码
	 *
	 * @param code
	 */
	public void setCode(String code) {
		this.code = code;
	}

}

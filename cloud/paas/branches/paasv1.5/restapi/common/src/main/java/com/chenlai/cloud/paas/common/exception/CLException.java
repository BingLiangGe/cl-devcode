/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.exception;

import java.sql.SQLException;

import com.chenlai.cloud.paas.common.message.MessageHelper;

/**
 * 自定义系统异常类
 *
 * @author swing.luo
 */
public class CLException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	private static final String SQLERROR_CODE = "p0001";

	protected String code;

	/**
	 * 构造方法
	 *
	 */
	public CLException() {
	}

	/**
	 * 辰来自定义业务异常
	 *
	 * @param code 消息编号
	 */
	public CLException(String code) {
		super(MessageHelper.getMessage(code));
		this.setCode(code);
	}

	/**
	 * 辰来自定义业务异常
	 *
	 * @param code 消息编号
	 * @param args 消息占位符
	 */
	public CLException(String code, Object[] args) {
		super(MessageHelper.getMessage(code, args));
		this.setCode(code);
	}

	/**
	 * 辰来自定义业务异常
	 *
	 * @param code 消息编号
	 * @param message 消息
	 */
	public CLException(String code, String message) {
		super(message);
		this.setCode(code);
	}

	/**
	 * 构造方法
	 */
	public CLException(SQLException e) {
		this(SQLERROR_CODE, MessageHelper.getMessage(SQLERROR_CODE, new Object[] { e.getSQLState() }));// 数据处理错误！\n请与系统管理员联系！
	}

	/**
	 * 辰来自定义业务异常
	 *
	 * @param e 异常信息
	 * @param code 消息编号
	 * @param datas 占位符中参数
	 */
	public CLException(Exception e, String code, String message) {
		super(message, e);
		this.setCode(code);
	}

	/**
	 * 获取异常编码
	 *
	 * @return code 异常编码
	 */
	public String getCode() {
		return code;
	}

	/**
	 * 设置异常编码
	 *
	 * @param code 异常编码
	 */
	public void setCode(String code) {
		this.code = code;
	}

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api.result;

/**
 * 返回的结果信息
 * 
 * @author swing.luo
 */
public abstract class Result {

	private boolean success = true;

	private String errorCode = null;

	private String errorMessage = null;

	/**
	 * 
	 * 获取请求状态
	 *
	 * @return 成功=true,失败=false
	 */
	public boolean isSuccess() {
		return success;
	}

	/**
	 * 
	 * 设置请求状态
	 *
	 * @param success 成功=true,失败=false
	 */
	public void setSuccess(boolean success) {
		this.success = success;
	}

	/**
	 * 
	 * 获取错误编码 success=false 时有值
	 *
	 * @return 错误编码
	 */
	public String getErrorCode() {
		return errorCode;
	}

	/**
	 * 
	 * 设置错误编码 success=false 时有值
	 *
	 * @param errorCode 错误编码
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * 
	 * 获取错误信息 success=false 时有值
	 *
	 * @return 错误信息
	 */
	public String getErrorMessage() {
		return errorMessage;
	}

	/**
	 * 
	 * 设置错误信息 success=false 时有值
	 *
	 * @param errorMessage 错误信息
	 */
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

}

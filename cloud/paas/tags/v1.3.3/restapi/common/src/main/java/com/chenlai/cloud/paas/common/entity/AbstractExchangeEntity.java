/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

import java.util.List;
import java.util.Map;

/**
 * 与Client端交互用的实体类，可用于查询请求、查询结果、变更提交。
 *
 * @author Tony.Tong
 */
public class AbstractExchangeEntity {

	private String boCode;

	private String csrfToken;

	private int pageNo;

	private int pageSize;

	private int pageCount;

	private Map<String, Object> simpleCriteria;

	private List<QueryCriteria> criteria;

	private String errorCode;

	private String errorMessage;

	private String info;

	private Map<String, Object> extraInfo;

	/**
	 * 获取业务对象编码，用于标识当前操作的业务对象
	 *
	 * @return boCode 业务对象编码
	 */
	public String getBoCode() {
		return boCode;
	}

	/**
	 * 设置业务对象编码
	 *
	 * @param boCode 业务对象编码
	 */
	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	/**
	 * 获取用于防止CSRF攻击的令牌
	 *
	 * @return csrfToken 用于防止CSRF攻击的令牌
	 */
	public String getCsrfToken() {
		return csrfToken;
	}

	/**
	 * 设置用于防止CSRF攻击的令牌
	 *
	 * @param csrfToken 用于防止CSRF攻击的令牌
	 */
	public void setCsrfToken(String csrfToken) {
		this.csrfToken = csrfToken;
	}

	/**
	 * 获取分页查询时的页号，用于查询请求
	 *
	 * @return pageNo 分页查询时的页号，用于查询请求
	 */
	public int getPageNo() {
		return pageNo;
	}

	/**
	 * 设置分页查询时的页号，用于查询请求
	 *
	 * @param pageNo 分页查询时的页号，用于查询请求
	 */
	public void setPageNo(int pageNo) {
		this.pageNo = pageNo;
	}

	/**
	 * 获取分页查询时的每页记录数，用于查询请求
	 *
	 * @return pageSize 分页查询时的每页记录数
	 */
	public int getPageSize() {
		return pageSize;
	}

	/**
	 * 设置分页查询时的每页记录数，用于查询请求
	 *
	 * @param pageSize 分页查询时的每页记录数
	 */
	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	/**
	 * 获取分页查询时用于返回总页数
	 *
	 * @return pageCount 分页查询时用于返回总页数
	 */
	public int getPageCount() {
		return pageCount;
	}

	/**
	 * 设置分页查询时用于返回总页数
	 *
	 * @param pageCount 分页查询时用于返回总页数
	 */
	public void setPageCount(int pageCount) {
		this.pageCount = pageCount;
	}

	/**
	 * 获取简单形式的查询条件（键值对），其中key为字段名，value为字段值
	 *
	 * @return simpleCriteria 简单形式的查询条件（键值对），其中key为字段名，value为字段值
	 */
	public Map<String, Object> getSimpleCriteria() {
		return simpleCriteria;
	}

	/**
	 * 设置简单形式的查询条件（键值对），其中key为字段名，value为字段值
	 *
	 * @param simpleCriteria 简单形式的查询条件（键值对），其中key为字段名，value为字段值
	 */
	public void setSimpleCriteria(Map<String, Object> simpleCriteria) {
		this.simpleCriteria = simpleCriteria;
	}

	/**
	 * 获取查询条件
	 *
	 * @return criteria 查询条件
	 */
	public List<QueryCriteria> getCriteria() {
		return criteria;
	}

	/**
	 * 设置查询条件
	 *
	 * @param criteria 查询条件
	 */
	public void setCriteria(List<QueryCriteria> criteria) {
		this.criteria = criteria;
	}

	/**
	 * 获取错误代码
	 *
	 * @return errorCode 错误代码
	 */
	public String getErrorCode() {
		return errorCode;
	}

	/**
	 * 设置错误代码
	 *
	 * @param errorCode 错误代码
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * 获取错误消息
	 *
	 * @return errorMessage 错误消息
	 */
	public String getErrorMessage() {
		return errorMessage;
	}

	/**
	 * 设置错误消息
	 *
	 * @param errorMessage 错误消息
	 */
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	/**
	 * 获取提示信息
	 *
	 * @return info 提示信息
	 */
	public String getInfo() {
		return info;
	}

	/**
	 * 设置提示信息
	 *
	 * @param info 提示信息
	 */
	public void setInfo(String info) {
		this.info = info;
	}

	/**
	 * 获取附加信息，可通过此属性向Client端传递附加信息
	 *
	 * @return extraInfo 附加信息，可通过此属性向Client端传递附加信息
	 */
	public Map<String, Object> getExtraInfo() {
		return extraInfo;
	}

	/**
	 * 设置附加信息，可通过此属性向Client端传递附加信息
	 *
	 * @param extraInfo 附加信息，可通过此属性向Client端传递附加信息
	 */
	public void setExtraInfo(Map<String, Object> extraInfo) {
		this.extraInfo = extraInfo;
	}

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

/**
 * 查询条件定义
 * 
 * @author Tony.Tong
 */
public class QueryCriteria {

	private String leftParenthesis;

	private String fieldName;

	private String operator = "=";

	private Object value;

	private String rightParenthesis;

	private String logicalSymbol = "and";

	/**
	 * 获取左括号
	 *
	 * @return leftParenthesis 左括号
	 */
	public String getLeftParenthesis() {
		return leftParenthesis;
	}

	/**
	 * 设置左括号
	 * 
	 * @param leftParenthesis 左括号
	 */
	public void setLeftParenthesis(String leftParenthesis) {
		this.leftParenthesis = leftParenthesis;
	}

	/**
	 * 获取字段名
	 *
	 * @return fieldName 字段名
	 */
	public String getFieldName() {
		return fieldName;
	}

	/**
	 * 设置字段名
	 * 
	 * @param fieldName 字段名
	 */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	/**
	 * 获取操作符,如：=,>,>=,<,<=,like,in等
	 *
	 * @return operator 操作符,如：=,>,>=,<,<=,like,in等
	 */
	public String getOperator() {
		return operator;
	}

	/**
	 * 设置操作符,如：=,>,>=,<,<=,like,in等
	 * 
	 * @param operator 操作符,如：=,>,>=,<,<=,like,in等
	 */
	public void setOperator(String operator) {
		this.operator = operator;
	}

	/**
	 * 获取字段值，如果有多个值，则多值之间用逗号分隔（,）
	 *
	 * @return value 字段值，如果有多个值，则多值之间用逗号分隔（,）
	 */
	public Object getValue() {
		return value;
	}

	/**
	 * 设置字段值，如果有多个值，则多值之间用逗号分隔（,）
	 * 
	 * @param value 字段值，如果有多个值，则多值之间用逗号分隔（,）
	 */
	public void setValue(Object value) {
		this.value = value;
	}

	/**
	 * 获取右括号
	 *
	 * @return rightParenthesis 右括号
	 */
	public String getRightParenthesis() {
		return rightParenthesis;
	}

	/**
	 * 设置右括号
	 * 
	 * @param rightParenthesis 右括号
	 */
	public void setRightParenthesis(String rightParenthesis) {
		this.rightParenthesis = rightParenthesis;
	}

	/**
	 * 获取逻辑符号,如：and,or
	 *
	 * @return logicalSymbol 逻辑符号,如：and,or
	 */
	public String getLogicalSymbol() {
		return logicalSymbol;
	}

	/**
	 * 设置逻辑符号,如：and,or
	 * 
	 * @param logicalSymbol 逻辑符号,如：and,or
	 */
	public void setLogicalSymbol(String logicalSymbol) {
		this.logicalSymbol = logicalSymbol;
	}

}

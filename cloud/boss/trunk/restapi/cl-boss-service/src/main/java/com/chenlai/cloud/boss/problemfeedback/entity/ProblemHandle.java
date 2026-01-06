/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.problemfeedback.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 问题处理实体类
 *
 * @author Tenny.Peng
 */
public class ProblemHandle extends AbstractStaticEntity {
	
	private static final long serialVersionUID = 8049361569905100558L;

	private Integer handleId;
	
	private Integer questionId;
	
	private Integer handler;
	
	private Date handleTime;
	
	private Integer handleMethod;
	
	private String handleContent;
	
	private Integer nextHandler;
	
	
	/**
	 * 问题状态枚举值
	 * 
	 * @author tenny.peng
	 */
	public enum ProblemHandleMethod {

		/**
		 * 问题状态
		 */
		HANDLE(1, "处理"), SUBMITTED(2, "转发"), HANDLED(3, "已解决");

		private int value;

		private String name;

		private ProblemHandleMethod(int value, String name) {
			this.value = value;
			this.name = name;
		}

		public int getValue() {
			return value;
		}

		public String getName() {
			return name;
		}
	}
	
	
	/**
	 * 获取问题处理ID
	 * 
	 * @return handleId 问题处理ID
	 */
	public Integer getHandleId() {
		return handleId;
	}
	
	/**
	 * 设置问题处理ID
	 * 
	 * @param handleId 问题处理ID
	 */
	public void setHandleId(Integer handleId) {
		this.handleId = handleId;
	}

	/**
	 * 获取问题ID
	 * 
	 * @return questionId 问题ID
	 */
	public Integer getQuestionId() {
		return questionId;
	}

	/**
	 * 设置问题ID
	 * 
	 * @param questionId 问题ID
	 */
	public void setQuestionId(Integer questionId) {
		this.questionId = questionId;
	}
	
	/**
	 * 获取处理人
	 * 
	 * @return handler 处理人
	 */
	public Integer getHandler() {
		return handler;
	}
	
	/**
	 * 设置处理人
	 * 
	 * @param handler 处理人
	 */
	public void setHandler(Integer handler) {
		this.handler = handler;
	}

	/**
	 * 获取处理时间
	 * 
	 * @return handleTime 处理时间
	 */
	public Date getHandleTime() {
		return handleTime;
	}

	/**
	 * 设置处理时间
	 * 
	 * @param handler 处理时间
	 */
	public void setHandleTime(Date handleTime) {
		this.handleTime = handleTime;
	}

	/**
	 * 获取处理方式
	 * 
	 * @return handleMethod 处理方式
	 */
	public Integer getHandleMethod() {
		return handleMethod;
	}

	/**
	 * 设置处理方式
	 * 
	 * @Param handleMethod 处理方式
	 */
	public void setHandleMethod(Integer handleMethod) {
		this.handleMethod = handleMethod;
	}
	
	/**
	 * 获取处理内容
	 * 
	 * @return handleContent 处理内容
	 */
	public String getHandleContent() {
		return handleContent;
	}

	/**
	 * 设置处理内容
	 * 
	 * @Param handleContent 处理内容
	 */
	public void setHandleContent(String handleContent) {
		this.handleContent = handleContent;
	}

	/**
	 * 获取转发对象
	 * 
	 * @return nextHandler 转发对象
	 */
	public Integer getNextHandler() {
		return nextHandler;
	}

	/**
	 * 设置转发对象
	 * 
	 * @Param nextHandler 转发对象
	 */
	public void setNextHandler(Integer nextHandler) {
		this.nextHandler = nextHandler;
	}
}

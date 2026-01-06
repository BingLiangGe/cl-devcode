/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.problemfeedback.entity;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 问题实体类
 *
 * @author Tenny.Peng
 */
public class Problem extends AbstractStaticEntity {
	
	private static final long serialVersionUID = -4144168507536812078L;

	private Integer questionId;
	
	private Integer tenantId;
	
	private String productCode;
	
	private String topMenuCode;
	
	private String menuCode;
	
	private Integer questionType;
	
	private String questionContent;
	
	private String questioner;
	
	private Date proposeTime;
	
	private String questionerTel;
	
	private Integer booker;
	
	private Date bookTime;
	
	private Integer state;
	
	private Integer currHandler;
	
	
	/**
	 * 问题状态枚举值
	 * 
	 * @author tenny.peng
	 */
	public enum ProblemState {

		/**
		 * 问题状态
		 */
		CANCELLED(1, "已注销"), SUBMITTED(2, "已提交"), PENDING(3, "待处理"), PROCESSING(4, "处理中"), PROCESSED(5, "已处理");

		private int value;

		private String name;

		private ProblemState(int value, String name) {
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
	 * 获取租户ID
	 * 
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 * 
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取产品编码
	 * 
	 * @return productCode 产品编码
	 */
	public String getProductCode() {
		return productCode;
	}

	/**
	 * 设置产品编码
	 * 
	 * @param productCode 产品编码
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	
	/**
	 * 获取顶级菜单编码
	 * 
	 * @return topMenuCode 顶级菜单编码
	 */
	public String getTopMenuCode() {
		return topMenuCode;
	}

	/**
	 * 设置顶级菜单编码
	 * 
	 * @param topMenuCode 顶级菜单编码
	 */
	public void setTopMenuCode(String topMenuCode) {
		this.topMenuCode = topMenuCode;
	}

	/**
	 * 获取菜单项编码
	 * 
	 * @return menuCode 菜单项编码
	 */
	public String getMenuCode() {
		return menuCode;
	}

	/**
	 * 设置菜单项编码
	 * 
	 * @param menuCode 菜单项编码
	 */
	public void setMenuCode(String menuCode) {
		this.menuCode = menuCode;
	}

	/**
	 * 获取问题类型
	 * 
	 * @return questionType 问题类型
	 */
	public Integer getQuestionType() {
		return questionType;
	}

	/**
	 * 设置问题类型
	 * 
	 * @param questionType 问题类型
	 */
	public void setQuestionType(Integer questionType) {
		this.questionType = questionType;
	}


	/**
	 * 获取问题描述
	 * 
	 * @return questionContent 问题描述
	 */
	public String getQuestionContent() {
		return questionContent;
	}

	/**
	 * 设置问题描述
	 * 
	 * @param questioncontent 问题描述
	 */
	public void setQuestionContent(String questionContent) {
		this.questionContent = questionContent;
	}

	/**
	 * 获取提出人
	 * 
	 * @return questioner 提出人
	 */
	public String getQuestioner() {
		return questioner;
	}

	/**
	 * 设置提出人
	 * 
	 * @param questioner 提出人
	 */
	public void setQuestioner(String questioner) {
		this.questioner = questioner;
	}


	/**
	 * 获取提出时间
	 * 
	 * @return proposeTime 提出时间
	 */
	public Date getProposeTime() {
		return proposeTime;
	}

	/**
	 * 设置提出时间
	 * 
	 * @param proposetime 提出时间
	 */
	public void setProposeTime(Date proposeTime) {
		this.proposeTime = proposeTime;
	}

	/**
	 * 获取提出人电话
	 * 
	 * @return questionerTel 提出人电话
	 */
	public String getQuestionerTel() {
		return questionerTel;
	}

	/**
	 * 设置提出人电话
	 * 
	 * @param questionerTel 提出人电话
	 */
	public void setQuestionerTel(String questionerTel) {
		this.questionerTel = questionerTel;
	}

	/**
	 * 获取登记人
	 * 
	 * @return booker 登记人
	 */
	public Integer getBooker() {
		return booker;
	}

	/**
	 * 设置登记人
	 * 
	 * @param booker 登记人
	 */
	public void setBooker(Integer booker) {
		this.booker = booker;
	}

	/**
	 * 获取登记时间
	 * 
	 * @return bookTime 登记时间
	 */
	public Date getBookTime() {
		return bookTime;
	}

	/**
	 * 设置登记时间
	 * 
	 * @param bookTime 登记时间
	 */
	public void setBookTime(Date bookTime) {
		this.bookTime = bookTime;
	}

	/**
	 * 获取状态
	 * 
	 * @return state 状态
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置状态
	 * 
	 * @param state 状态
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取当前处理人
	 * 
	 * @return currHandler 当前处理人
	 */
	public Integer getCurrHandler() {
		return currHandler;
	}

	/**
	 * 设置当前处理人
	 * 
	 * @param currHandler 当前处理人
	 */
	public void setCurrHandler(Integer currHandler) {
		this.currHandler = currHandler;
	}

}

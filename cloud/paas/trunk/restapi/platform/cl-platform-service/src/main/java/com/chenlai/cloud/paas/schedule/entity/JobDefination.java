/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.schedule.entity;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

public class JobDefination extends AbstractStaticEntity {
	private static final long serialVersionUID = 6773343735791832536L;

	private Integer taskId;

	private String description;

	private String taskName;

	private String taskObject;

	private int threadNum;

	private String productCode;

	private String strategyName;

	private String taskType;

	private Integer maxThreadGroup;

	private Integer allMaxThreadGroup;

	private List<String> productCodes;

	/**
	 * 
	 * 任务ID
	 *
	 * @return
	 */
	public Integer getTaskId() {
		return taskId;
	}

	/**
	 * 
	 * 任务ID
	 *
	 * @param taskId
	 */
	public void setTaskId(Integer taskId) {
		this.taskId = taskId;
	}

	/**
	 * 
	 * 任务描述
	 *
	 * @return
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * 
	 * 任务描述
	 *
	 * @param description
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * 
	 * 任务名称
	 *
	 * @return
	 */
	public String getTaskName() {
		return taskName;
	}

	/**
	 * 
	 * 任务名称
	 *
	 * @param taskName
	 */
	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}

	/**
	 * 
	 * 任务对象
	 *
	 * @return
	 */
	public String getTaskObject() {
		return taskObject;
	}

	/**
	 * 
	 * 任务对象
	 *
	 * @param taskObject
	 */
	public void setTaskObject(String taskObject) {
		this.taskObject = taskObject;
	}

	/**
	 * 
	 * 线程数，执行该任务需要多少个线程
	 *
	 * @return
	 */
	public int getThreadNum() {
		return threadNum;
	}

	/**
	 * 
	 * 线程数，执行该任务需要多少个线程
	 *
	 * @param threadNum
	 */
	public void setThreadNum(int threadNum) {
		this.threadNum = threadNum;
	}

	/**
	 * 
	 * 产品编码
	 *
	 * @return
	 */
	public String getProductCode() {
		return productCode;
	}

	/**
	 * 
	 * 产品编码
	 *
	 * @param productCode
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	/**
	 * 
	 * 任务调度策略名称
	 *
	 * @return
	 */
	public String getStrategyName() {
		return strategyName;
	}

	/**
	 * 
	 * 任务调度策略名称
	 *
	 * @param strategyName
	 */
	public void setStrategyName(String strategyName) {
		this.strategyName = strategyName;
	}

	/**
	 * 
	 * 任务类型
	 *
	 * @return
	 */
	public String getTaskType() {
		return taskType;
	}

	/**
	 * 
	 * 任务类型
	 *
	 * @param taskType
	 */
	public void setTaskType(String taskType) {
		this.taskType = taskType;
	}

	/**
	 * 
	 * 单JVM最大线程组数量
	 *
	 * @return
	 */
	public Integer getMaxThreadGroup() {
		return maxThreadGroup;
	}

	/**
	 * 
	 * 单JVM最大线程组数量
	 *
	 * @param maxThreadGroup
	 */
	public void setMaxThreadGroup(Integer maxThreadGroup) {
		this.maxThreadGroup = maxThreadGroup;
	}

	/**
	 * 
	 * 所有服务器集群最大线程组数量
	 *
	 * @return
	 */
	public Integer getAllMaxThreadGroup() {
		return allMaxThreadGroup;
	}

	/**
	 * 
	 * 所有服务器集群最大线程组数量
	 *
	 * @param allMaxThreadGroup
	 */
	public void setAllMaxThreadGroup(Integer allMaxThreadGroup) {
		this.allMaxThreadGroup = allMaxThreadGroup;
	}

	/**
	 * 获取产品编码列表
	 *
	 * @return productCodes 产品编码列表
	 */
	public List<String> getProductCodes() {
		return productCodes;
	}

	/**
	 * 设置产品编码列表
	 * 
	 * @param productCodes 产品编码列表
	 */
	public void setProductCodes(List<String> productCodes) {
		this.productCodes = productCodes;
	}
}
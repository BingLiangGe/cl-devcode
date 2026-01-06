/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.schedule.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 任务和租户绑定表
 * 
 * @author gavinzhou
 */
public class JobSchedule extends AbstractStaticEntity {

	private static final long serialVersionUID = 6491161398023602098L;

	private Integer scheduleId;

	private Integer taskId;

	private Integer tenantId;

	private String startTimeStr;

	private String endTimeStr;

	private Integer sleepTime;

	private String customparam;

	private Integer status;

	/**
	 * 
	 * 开始执行时间，corn表达式
	 *
	 * @return
	 */
	public String getStartTimeStr() {
		return startTimeStr;
	}

	/**
	 * 
	 * 开始执行时间，corn表达式
	 *
	 * @param startTimeStr
	 */
	public void setStartTimeStr(String startTimeStr) {
		this.startTimeStr = startTimeStr;
	}

	/**
	 * 
	 * 结束执行时间，corn表达式
	 *
	 * @return
	 */
	public String getEndTimeStr() {
		return endTimeStr;
	}

	/**
	 * 
	 * 结束执行时间，corn表达式
	 *
	 * @param endTimeStr
	 */
	public void setEndTimeStr(String endTimeStr) {
		this.endTimeStr = endTimeStr;
	}

	/**
	 * 
	 * 每次处理完数据后休眠时间(秒)
	 *
	 * @return
	 */
	public Integer getSleepTime() {
		return sleepTime;
	}

	/**
	 * 
	 * 每次处理完数据后休眠时间(秒)
	 *
	 * @param sleepTime
	 */
	public void setSleepTime(Integer sleepTime) {
		this.sleepTime = sleepTime;
	}

	/**
	 * 状态
	 *
	 * @return
	 */
	public Integer getStatus() {
		return status;
	}

	/**
	 * 
	 * 状态
	 *
	 * @param status
	 */
	public void setStatus(Integer status) {
		this.status = status;
	}

	/**
	 * 
	 * 主键ID
	 *
	 * @return
	 */
	public Integer getScheduleId() {
		return scheduleId;
	}

	/**
	 * 
	 * 主键ID
	 *
	 * @param scheduleId
	 */
	public void setScheduleId(Integer scheduleId) {
		this.scheduleId = scheduleId;
	}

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
	 * 租户ID
	 *
	 * @return
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 
	 * 租户ID
	 *
	 * @param tenantId
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 
	 * 自定义参数
	 *
	 * @return
	 */
	public String getCustomparam() {
		return customparam;
	}

	/**
	 * 
	 * 自定义参数
	 *
	 * @param customparam
	 */
	public void setCustomparam(String customparam) {
		this.customparam = customparam;
	}

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.syndownload.entity;

import java.util.Date;

/**
 * 调用增量查询时存放增量信息
 * 
 * @author gavinzhou
 */
public class IncrementalVO {

	private Integer Id;

	private Date Date;

	private Integer iFlag;

	/**
	 * 唯一ID，对应code
	 */
	public Integer getId() {
		return Id;
	}

	/**
	 * 唯一ID，对应code
	 */
	public void setId(Integer id) {
		Id = id;
	}

	/**
	 * 删除或修改时间
	 */
	public java.util.Date getDate() {
		return Date;
	}

	/**
	 * 删除或修改时间
	 */
	public void setDate(java.util.Date date) {
		Date = date;
	}

	/**
	 * 操作标识，0:新增,1:修改,2:删除
	 */
	public Integer getiFlag() {
		return iFlag;
	}

	/**
	 * 操作标识，0:新增,1:修改,2:删除
	 */
	public void setiFlag(Integer iFlag) {
		this.iFlag = iFlag;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.basicdata;

import java.util.Date;

/**
 * 
 * 
 * @author swing.luo
 */
public class BasicCacheBiz {

	/**
	 * 数据同步时间
	 */
	private Date synTime;

	/**
	 * 删除标记: 默认为0 = 不删除 ，1 = 删除
	 */
	private Integer deleteFlag;

	public Date getSynTime() {
		return synTime;
	}

	public void setSynTime(Date synTime) {
		this.synTime = synTime;
	}

	public Integer getDeleteFlag() {
		return deleteFlag;
	}

	public void setDeleteFlag(Integer deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

}

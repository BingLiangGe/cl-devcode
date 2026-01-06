/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.complaint;

import java.util.List;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 投诉管理DAO层
 * 
 * @author Summer.Wu
 */
public interface IComplaintDao extends ITbmsMarker {

	/**
	 * 投诉查询
	 *
	 * @param complaint - 投诉实体类
	 * @return List<Complaint>
	 */
	public List<Complaint> findByEntity(Complaint complaint);

	/**
	 * 投诉登记 - 保存
	 *
	 * @param complaint - 投诉实体类
	 */
	public void save(Complaint complaint);
}

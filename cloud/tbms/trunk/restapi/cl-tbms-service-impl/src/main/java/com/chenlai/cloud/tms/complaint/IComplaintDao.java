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
	 * @param complaint -投诉管理对象
	 * @return -List<Complaint>
	 */
	public List<Complaint> findByEntity(Complaint complaint);

	/**
	 * 修改投诉管理信息
	 * 
	 * @param complaint - 投诉实体类
	 * @return
	 */
	public void updateComplaint(Complaint complaint);

	/**
	 * 删除投诉管理信息
	 *
	 * @param complaintId -投诉管理ID
	 * @param tenantId - 租户ID
	 */
	public void deleteById(Integer complaintId, Integer tenantId);

	/**
	 * 投诉处理
	 *
	 * @param complaint
	 */
	public void disposeComplaint(Complaint complaint);

	/**
	 * 投诉登记 - 保存
	 *
	 * @param complaint - 投诉实体类
	 */
	public void save(Complaint complaint);
}

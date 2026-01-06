/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.complaint.complaints;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.complaint.IComplaintMarker;

/**
 * 投诉管理DAO层
 * 
 * @author hardy.cui
 */
public interface IComplaintDao extends IComplaintMarker {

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
	public void deleteById(@Param("complaintId") Integer complaintId, @Param("tenantId") Integer tenantId);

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

	/**
	 * 
	 * 通过租户和投诉类型ID查询
	 *
	 * @param tenantId 租户ID
	 * @param complaintTypeId 投诉类型ID
	 * @return
	 */
	public List<Complaint> findByComplaintTypeId(@Param("tenantId") Integer tenantId, @Param("complaintTypeId") Integer complaintTypeId);

	/**
	 * 
	 * TODO.查询同一网点同一单号是否存在
	 *
	 * @param entity
	 * @return
	 */
	List<Map<String, Object>> findComplaintByNo(Object entity);
}

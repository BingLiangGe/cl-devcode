/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.complaint.complainttype;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.complaint.IComplaintMarker;

/**
 * 投诉类型DAO层
 *
 * @author hardy.cui
 */
public interface IComplaintTypeDao extends IComplaintMarker {

	/**
	 * 保存投诉类型
	 *
	 * @param complaintType
	 */
	public void save(ComplaintType complaintType);

	/**
	 * 更新投诉类型
	 *
	 * @param complaintType
	 */
	public void update(ComplaintType complaintType);

	/**
	 * 删除投诉类型
	 *
	 * @param tenantId - 租户ID
	 * @param typeId - 投诉主键ID
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("typeId") Integer typeId);

	/**
	 * 查询投诉类型
	 *
	 * @param complaintType
	 * @return
	 */
	public List<ComplaintType> find(ComplaintType complaintType);

	/**
	 * 查询投诉类型
	 *
	 * @param complaintType
	 * @return
	 */
	public List<ComplaintType> findByCodeOrName(ComplaintType complaintType);
}

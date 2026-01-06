/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.complaint.complainttype;

import java.util.List;

/**
 * 投诉类型维护接口
 *
 * @author hardy.cui
 */
public interface IComplaintTypeService {

	/**
	 * 保存投诉类型
	 *
	 * @param complaintType
	 */
	public void add(ComplaintType complaintType);

	/**
	 * 保存投诉类型,增删改
	 *
	 * @param complaintType
	 */
	public void save(Integer tenantId, List<ComplaintType> types);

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
	public void delete(Integer tenantId, Integer typeId);

	/**
	 * 查询投诉类型
	 *
	 * @param complaintType
	 * @return
	 */
	public List<ComplaintType> find(ComplaintType complaintType);
}

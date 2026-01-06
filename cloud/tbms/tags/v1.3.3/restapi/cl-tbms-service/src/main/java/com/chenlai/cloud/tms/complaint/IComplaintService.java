/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.complaint;

import java.util.List;

/**
 * 投诉管理接口
 * 
 * @author Summer.Wu
 */
public interface IComplaintService {

	/**
	 * 依据实体类条件查找投诉
	 *
	 * @param complaint - 投送实体类
	 * @return List<Complaint>
	 */
	public List<Complaint> findByEntity(Complaint complaint);

	/**
	 * 生成投诉登记流水号
	 *
	 * @param tenantId - 租户ID
	 * @return java.lang.String 流水号
	 */
	public String getComplaintSeqNumber(Integer tenantId);

	/**
	 * 投诉登记保存
	 *
	 * @param complaint - 投送实体类
	 */
	public void save(Complaint complaint);
}

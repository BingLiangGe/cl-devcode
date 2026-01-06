/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.complaint;

import java.sql.SQLException;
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
	 * 修改投诉管理信息
	 *
	 * @param complaints
	 * @return
	 */
	public void updateComplaint(List<Complaint> complaints);

	/**
	 * 删除投诉管理信息
	 *
	 * @param complaintId -投诉管理ID
	 */
	public void deleteById(Integer complaintId);

	/**
	 * 查找回复内容
	 *
	 * @param complaintReply
	 * @return
	 * @throws SQLException
	 */
	public List<String> findReplyInfo(ComplaintReply complaintReply) throws SQLException;

	/**
	 * 新增投诉回复内容
	 *
	 * @param complaintReply
	 */
	public void addReply(ComplaintReply complaintReply);

	/**
	 * 投诉处理
	 *
	 * @param complaint
	 */
	public void disposeComplaint(Complaint complaint);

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

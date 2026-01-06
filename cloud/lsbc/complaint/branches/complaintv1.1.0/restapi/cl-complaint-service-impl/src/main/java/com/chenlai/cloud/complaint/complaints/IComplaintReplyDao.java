/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.complaint.complaints;

import java.util.List;

import com.chenlai.cloud.complaint.IComplaintMarker;
import com.chenlai.cloud.complaint.complaints.ComplaintReply;

/**
 * 投诉回复DAO层
 * 
 * @author hardy.cui
 */
public interface IComplaintReplyDao extends IComplaintMarker {

	/**
	 * 新增回复内容
	 *
	 * @param complaintReply
	 */
	public void addComplaintReply(ComplaintReply complaintReply);

	/**
	 * 查询
	 *
	 * @param complaintReply
	 * @return List<ComplaintReply>
	 */
	public List<ComplaintReply> findByEntity(ComplaintReply complaintReply);

}

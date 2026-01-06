/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.complaint;

import java.util.List;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 投诉回复DAO层
 * 
 * @author Summer.Wu
 */
public interface IComplaintReplyDao extends ITbmsMarker {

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

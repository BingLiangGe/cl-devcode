/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.complaint;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;

/**
 * 投诉管理实现类
 * 
 * @author Summer.Wu
 */
@Service("complaintService")
public class ComplaintServiceImpl implements IComplaintService {

	@Autowired
	private IComplaintDao complaintDao;

	@Autowired
	private IComplaintReplyDao complaintReplyDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	private static final String COMPLAINT_BOCODE = "wb_complaint_add";

	private static final String COMPLAINT_FIELDCODE = "complaintno";

	@Override
	public List<Complaint> findByEntity(Complaint complaint) {
		List<Complaint> complaints = complaintDao.findByEntity(complaint);
		if (complaints != null && complaints.size() > 0) {

			ComplaintReply complaintReply = null;

			try {
				for (Complaint com : complaints) {
					complaintReply = new ComplaintReply();
					complaintReply.setTenantId(com.getTenantId());
					complaintReply.setComplaintId(com.getComplaintId());

					List<String> replys = this.findReplyInfo(complaintReply);
					if (replys != null && replys.size() > 0) {
						String replyInfo = "";
						for (String rep : replys) {
							replyInfo += rep + "\n";
						}
						com.setReplyInfo(replyInfo);
					}
				}
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

		return complaints;
	}

	@Override
	public void updateComplaint(List<Complaint> complaints) {
		for (Complaint complaint : complaints) {
			complaintDao.updateComplaint(complaint);
		}
	}

	@Override
	public void deleteById(Integer complaintId) {
		UserSession userSession = UserSessionContext.getSessionContext();
		complaintDao.deleteById(complaintId, userSession.getTenantId());
	}

	@Override
	public List<String> findReplyInfo(ComplaintReply complaintReply) throws SQLException {
		List<ComplaintReply> complaintReplys = complaintReplyDao.findByEntity(complaintReply);
		// 组装回复内容汇总
		List<String> replyInfo = new ArrayList<String>();
		if (complaintReplys != null && complaintReplys.size() > 0) {
			// 动态查询回复网点和回复人
			List<IDynamicEntity> branch = dynamicEntityService.find(complaintReply.getTenantId(), "pub_branch");
			List<IDynamicEntity> user = dynamicEntityService.find(complaintReply.getTenantId(), "pub_user");
			for (ComplaintReply complaintReplyObj : complaintReplys) {
				StringBuffer sb = new StringBuffer();
				// 存储时间 网点 回复人
				sb.append(DateUtil.formatISODate(complaintReplyObj.getReplyTime())).append("  ");
				for (int i = 0; i < branch.size(); i++) {
					if (branch.get(i).getValue("branchCode").equals(complaintReplyObj.getReplyBranchCode())) {
						sb.append(branch.get(i).getValue("branchName")).append("--");
					}
				}
				for (int i = 0; i < user.size(); i++) {
					if (user.get(i).getValue("userId").equals(complaintReplyObj.getReplyer())) {
						sb.append(user.get(i).getValue("userName")).append("\n");
					}
				}
				sb.append(complaintReplyObj.getReplyContent()).append("\n");
				replyInfo.add(sb.toString());
			}
		}
		return replyInfo;
	}

	@Override
	public void addReply(ComplaintReply complaintReply) {
		complaintReplyDao.addComplaintReply(complaintReply);
	}

	@Override
	public void disposeComplaint(Complaint complaint) {
		complaintDao.disposeComplaint(complaint);
	}

	@Override
	public String getComplaintSeqNumber(Integer tenantId) {
		String complaintNo = null;
		try {
			DynamicEntity dynamicEntity = new DynamicEntity();
			dynamicEntity.setValue("systemDate", new Date());
			complaintNo = sequenceRuleService.generateSeqRuleNumber(tenantId, COMPLAINT_BOCODE, COMPLAINT_FIELDCODE, dynamicEntity);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		}
		return complaintNo;
	}

	@Override
	public void save(Complaint complaint) {
		complaintDao.save(complaint);
	}
}

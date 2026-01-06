/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.complaint.complaints;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;

/**
 * 投诉管理实现类
 * 
 * @author hardy.cui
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

	@Autowired
	private IBranchService branchService;

	private static final String COMPLAINT_BOCODE = "cp_complaint_add";

	private static final String COMPLAINT_FIELDCODE = "complaintno";

	@Override
	public List<Complaint> findByEntity(Complaint complaint) {
		// 1.查出当前网点及下级网点编号
		Integer tenantId = complaint.getTenantId();
		String InnerCode = complaint.getInnerCode();
		if (tenantId == null || StringUtils.isBlank(InnerCode)) {
			throw new CLException("b0002");
		}
		List<String> branchCodeList = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, InnerCode);
		// 查询投诉数据传入网点编号
		complaint.setBranchCodeList(branchCodeList);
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
	public boolean deleteById(Integer complaintId, Integer tenantId) {
		complaintDao.deleteById(complaintId, tenantId);
		return true;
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

	@Override
	public List<Complaint> findByComplaintTypeId(Integer tenantId, Integer complaintTypeId) {
		List<Complaint> complaintList = complaintDao.findByComplaintTypeId(tenantId, complaintTypeId);
		return complaintList;
	}

	/**
	 * 
	 * TODO. 保存前查找是否投诉过同一单号
	 * 
	 * @param complaint
	 * @return
	 */
	@Override
	public boolean findComplaintByNo(Complaint complaint) {
		IDynamicEntity entity = new DynamicEntity();
		entity.setValue("tenantId", complaint.getTenantId());
		entity.setValue("complaintBranch", complaint.getComplaintBranch());
		entity.setValue("wayBillNo", complaint.getWayBillNo());
		List<Map<String, Object>> result = complaintDao.findComplaintByNo(entity);
		if (result.size() > 0) {
			return true;
		} else {
			return false;
		}

	}
}

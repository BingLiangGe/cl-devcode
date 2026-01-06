/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.complaint;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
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
	private ISequenceRuleService sequenceRuleService;

	private static final String COMPLAINT_BOCODE = "wb_complaint_add";

	private static final String COMPLAINT_FIELDCODE = "complaintno";

	@Override
	public List<Complaint> findByEntity(Complaint complaint) {
		return complaintDao.findByEntity(complaint);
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

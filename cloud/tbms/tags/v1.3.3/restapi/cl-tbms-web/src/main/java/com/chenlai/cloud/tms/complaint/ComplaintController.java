/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.complaint;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.dubbo.common.logger.Logger;
import com.alibaba.dubbo.common.logger.LoggerFactory;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 投诉管理控制器
 *
 * @author Summer.Wu
 */
@RestController
@RequestMapping(value = "/complaint")
public class ComplaintController {

	@Autowired
	private IComplaintService complaintService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Complaint> query(@RequestBody StaticExchangeEntity<Complaint> entities) {
		if (log.isInfoEnabled()) {
			log.info("投诉管理查询-------------------------------");
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Complaint complaint = new Complaint();
		complaint.setTenantId(userSession.getTenantId());

		Map<String, Object> criteria = entities.getSimpleCriteria();
		if (entities == null || MapUtils.isEmpty(criteria)) {
			throw new CLException("t0002");// 参数错误
		}

		String wayBillNos = (String) criteria.get("wayBillNo");

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单号优先
		if (StringUtils.isNotBlank(wayBillNos)) {
			String wayBillNosArr[] = wayBillNos.split("\n");
			List<String> conditionWaybillNos = new ArrayList<String>();
			for (String waybillno : wayBillNosArr) {
				if (conditionWaybillNos.contains(waybillno)) {
					continue;
				}
				conditionWaybillNos.add(waybillno);
			}
			complaint.setWayBillNos(conditionWaybillNos);
		} else {
			complaint.setComplainter((Integer) criteria.get("complainter"));
			complaint.setComplaintBranch((String) criteria.get("complaintBranch"));
			complaint.setComplaintType((Integer) criteria.get("complaintType"));
			complaint.setComplaintedBranch((String) criteria.get("complaintedBranch"));
			complaint.setComplaintedPeople((String) criteria.get("complaintedPeople"));
			complaint.setAuditState((Integer) criteria.get("auditState"));
			@SuppressWarnings("unchecked")
			List<String> queryTime = (List<String>) criteria.get("complaintTime");
			complaint.setQueryTimeStart(DateUtil.parseISODate(queryTime.get(0)));
			complaint.setQueryTimeEnd(DateUtil.parseISODate(queryTime.get(1)));
		}

		List<Complaint> complaints = complaintService.findByEntity(complaint);
		entities.setMain(complaints);
		return entities;
	}
}
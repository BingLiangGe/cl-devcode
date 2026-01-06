/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.complaint.complaints;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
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
import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 投诉管理控制器
 *
 * @author hardy.cui
 */
@RestController
@RequestMapping(value = "/complaint")
public class ComplaintController {

	@Autowired
	private IComplaintService complaintService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	private final static Integer unHandle = 0;// 未处理

	/**
	 * 投送登记 - 保存
	 *
	 * @param entities - Complaint静态实体类
	 * @return StaticExchangeEntity<Complaint>
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<Complaint> save(@RequestBody StaticExchangeEntity<Complaint> entities) {

		if (log.isInfoEnabled()) {
			log.info("投诉登记 - 保存");
		}

		if (entities == null || entities.getMain() == null || entities.getMain().size() <= 0) {
			throw new CLException("b0002");// 参数错误
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Complaint complaint = entities.getMain().get(0);
		complaint.setTenantId(userSession.getTenantId());
		complaint.setComplaintTime(new Date());// add by summer 2015-10-08 投诉时间为当前时间
		complaint.setAuditState(unHandle);// add by summer 2015-10-10 初始审核状态为未处理

		boolean flag = complaintService.findComplaintByNo(complaint);
		Map<String, Object> success = new HashMap<String, Object>();
		if (!flag) {
			complaintService.save(complaint);
			success.put(MessageHelper.getMessage("b0000"), MessageHelper.getMessage("b0001"));
		} else {
			success.put(MessageHelper.getMessage("b0000"), "同一单号不能重复投诉!");
		}

		entities.setExtraInfo(success);
		return entities;
	}

	/**
	 * 投诉查询
	 *
	 * @param entities -静态实体交互类
	 * @return StaticExchangeEntity<Complaint> --静态实体交互类
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Complaint> query(@RequestBody StaticExchangeEntity<Complaint> entities) {
		if (log.isInfoEnabled()) {
			log.info("投诉管理查询-------------------------------");
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Complaint complaint = new Complaint();
		complaint.setTenantId(userSession.getTenantId());
		complaint.setInnerCode(userSession.getInnerCode());

		if (entities == null || MapUtils.isEmpty(entities.getSimpleCriteria())) {
			throw new CLException("b0002");// 参数错误
		}
		Map<String, Object> criteria = entities.getSimpleCriteria();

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
			complaint.setComplaintedPeople((Integer) criteria.get("complaintedPeople"));
			complaint.setAuditState((Integer) criteria.get("auditState"));
			@SuppressWarnings("unchecked")
			List<String> queryTime = (List<String>) criteria.get("complaintTime");
			if (queryTime != null && queryTime.size() > 0) {
				complaint.setQueryTimeStart(DateUtil.parseISODate(queryTime.get(0)));
				complaint.setQueryTimeEnd(DateUtil.parseISODate(queryTime.get(1)));
			}
			// 2015-11-12 回复时通过流水号查询数据
			if (criteria.get("complaintNo") != null) {
				complaint.setComplaintNo((String) criteria.get("complaintNo"));
			}
		}
		List<Complaint> complaints = complaintService.findByEntity(complaint);
		entities.setMain(complaints);
		return entities;
	}

	/**
	 * 修改投诉管理
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public StaticExchangeEntity<Complaint> update(@RequestBody StaticExchangeEntity<Complaint> entities) {
		if (log.isInfoEnabled()) {
			log.info("投诉修改-------------------------------");
		}
		List<Complaint> complaints = entities.getMain();
		if (complaints.size() > 0) {
			try {
				complaintService.updateComplaint(complaints);
			} catch (Exception e) {
				entities.setErrorCode("保存失败！");
				return entities;
			}
		}
		return entities;
	}

	/**
	 * 删除投诉管理数据
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public Boolean delete(Integer complaintId) {
		if (log.isInfoEnabled()) {
			log.info("投诉删除-------------------------------");
		}
		boolean result;
		try {
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();
			result = complaintService.deleteById(complaintId, tenantId);
		} catch (Exception e) {
			throw new CLException("b20002");
		}
		return result;
	}

	/**
	 * 查询回复内容
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/getreplyinfo", method = RequestMethod.POST)
	public List<String> getReplyInfo(@RequestBody StaticExchangeEntity<Complaint> entities) {
		if (log.isInfoEnabled()) {
			log.info("查询回复信息-------------------------------");
		}
		if (entities == null) {
			throw new CLException("b0002");// 参数错误
		}
		Map<String, Object> criteria = entities.getSimpleCriteria();
		if (MapUtils.isEmpty(criteria)) {
			throw new CLException("b0002");// 参数错误
		}
		Object obj = criteria.get("complaintId");
		if (obj == null) {
			throw new CLException("b0002");
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		ComplaintReply complaintReply = new ComplaintReply();
		complaintReply.setTenantId(userSession.getTenantId());
		complaintReply.setComplaintId((Integer) obj);
		List<String> replyInfo = new ArrayList<String>();
		try {
			replyInfo = complaintService.findReplyInfo(complaintReply);
		} catch (Exception e) {
			throw new CLException("b20002");
		}
		return replyInfo;
	}

	/**
	 * 增加回复内容
	 * 
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/savereply", method = RequestMethod.POST)
	public boolean saveReply(Integer complaintId, String replyContent) {
		if (StringUtils.isBlank(replyContent)) {
			throw new CLException("b0002");
		}
		ComplaintReply complaintReply = new ComplaintReply();
		UserSession userSession = UserSessionContext.getSessionContext();
		complaintReply.setReplyContent(replyContent);
		complaintReply.setComplaintId(complaintId);
		complaintReply.setReplyBranchCode(userSession.getBranchCode());
		complaintReply.setReplyer(userSession.getUserId());
		complaintReply.setReplyTime(new Date());
		complaintReply.setTenantId(userSession.getTenantId());
		try {
			complaintService.addReply(complaintReply);
		} catch (Exception e) {
			throw new CLException("b20005");
		}
		return true;
	}

	/**
	 * 投诉处理保存
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/savecomplaint", method = RequestMethod.POST)
	public StaticExchangeEntity<Complaint> saveComplaint(@RequestBody StaticExchangeEntity<Complaint> entities) {
		List<Complaint> complaints = entities.getMain();
		if (CollectionUtils.isEmpty(complaints)) {
			throw new CLException("b0002");
		}
		try {
			complaintService.disposeComplaint(complaints.get(0));
		} catch (Exception e) {
			entities.setErrorCode("处理失败");
		}
		return entities;
	}

	/**
	 * 获得投诉登记
	 * 
	 * @return
	 */
	@RequestMapping(value = "/getcomplaintseqnum", method = RequestMethod.POST)
	public DynamicExchangeEntity getComplaintSeqNumber() {
		UserSession sessionUser = UserSessionContext.getSessionContext();
		Integer tenantId = sessionUser.getTenantId();
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		try {
			String complaintNo = complaintService.getComplaintSeqNumber(tenantId);
			Map<String, Object> success = new HashMap<String, Object>();
			success.put("complaintNo", complaintNo);
			entity.setExtraInfo(success);
			return entity;
		} catch (CLException e) {
			throw new CLException("b20000");
		}
	}
}
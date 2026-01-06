/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.advancepay;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;

/**
 * 预付款台账控制类
 * 
 * @author Summer.Wu
 */
@RestController
@RequestMapping("/advancerecord")
public class AdvanceRecordController {
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IAdvanceRecordService advanceRecordService;

	// 单号生成服务
	@Autowired
	private ISequenceRuleService sequenceRuleService;

	/**
	 * 预付款充值
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/recharge", method = RequestMethod.POST)
	public StaticExchangeEntity<AdvanceRecord> recharge(@RequestBody StaticExchangeEntity<AdvanceRecord> entities) {
		if (log.isInfoEnabled()) {
			log.info("预付款充值-------------------------------");
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		AdvanceRecord advanceRecord = entities.getMain().get(0);
		advanceRecord.setDataFrom(2);// 数据来源为用户
		advanceRecord.setTenantId(userSession.getTenantId());
		advanceRecord.setOperator(userSession.getUserId());
		advanceRecord.setCenter(userSession.getBranchCode());// 当前网点为操作的财务中心
		try {
			Boolean result = advanceRecordService.saveAdvanceRecord(advanceRecord);
			if (!result) {
				throw new CLException("a003");
			}
		} catch (Exception e) {
			e.printStackTrace();
			entities.setErrorCode("充值失败！");
			return entities;
		}
		return entities;
	}

	/**
	 * 预付款冲账
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/strikebalance", method = RequestMethod.POST)
	public StaticExchangeEntity<AdvanceRecord> strikeBalance(@RequestBody StaticExchangeEntity<AdvanceRecord> entities) {
		if (log.isInfoEnabled()) {
			log.info("预付款冲账-------------------------------");
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		AdvanceRecord advanceRecord = entities.getMain().get(0);
		advanceRecord.setDataFrom(2);// 数据来源为用户
		advanceRecord.setTenantId(userSession.getTenantId());
		advanceRecord.setOperator(userSession.getUserId());
		advanceRecord.setCenter(userSession.getBranchCode());// 当前网点为操作的财务中心
		// 验证预付款账户类型
		if (StringUtils.isEmpty(advanceRecord.getAccountType().toString())) {
			throw new CLException("a001");
		}
		try {
			Boolean result = advanceRecordService.saveAdvanceRecord(advanceRecord);
			if (!result) {
				throw new CLException("a004");
			}
		} catch (Exception e) {
			e.printStackTrace();
			entities.setErrorCode("冲账失败！");
			return entities;
		}
		return entities;
	}

	/**
	 * 预付款查询
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<AdvanceRecord> query(@RequestBody StaticExchangeEntity<AdvanceRecord> entities) {
		if (log.isInfoEnabled()) {
			log.info("预付款查询-------------------------------");
		}
		if (entities == null) {
			throw new CLException("t0002");// 参数错误
		}
		Map<String, Object> criteria = entities.getSimpleCriteria();
		if (MapUtils.isEmpty(criteria)) {
			throw new CLException("t0002");// 参数错误
		}
		AdvanceRecord advanceRecord = new AdvanceRecord();
		UserSession userSession = UserSessionContext.getSessionContext();
		// 验证预付款账户类型
		if (StringUtils.isEmpty(criteria.get("accountType").toString())) {
			throw new CLException("a001");
		}
		advanceRecord.setAccountType(Integer.parseInt(criteria.get("accountType").toString()));// 设置预付款类型
		advanceRecord.setTenantId(userSession.getTenantId());
		advanceRecord.setLocalBranch(userSession.getBranchCode());// 设置当前网点

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，则根据单号查询
		String wayBillNos = (String) criteria.get("waybillNo");
		if (StringUtils.isNotBlank(wayBillNos)) {
			String wayBillNosArr[] = wayBillNos.split("\n");
			List<String> conditionWaybillNos = new ArrayList<String>();
			for (String waybillno : wayBillNosArr) {
				if (conditionWaybillNos.contains(waybillno)) {
					continue;
				}
				conditionWaybillNos.add(waybillno);
			}
			advanceRecord.setWayBillNos(conditionWaybillNos);
		} else {
			@SuppressWarnings("unchecked")
			List<String> queryTime = (List<String>) criteria.get("timeQuery");
			advanceRecord.setQueryTimeStart(DateUtil.parseISODate(queryTime.get(0)));
			advanceRecord.setQueryTimeEnd(DateUtil.parseISODate(queryTime.get(1)));
			advanceRecord.setCenter((String) criteria.get("center"));
			advanceRecord.setBranchCode((String) criteria.get("branchCode"));
			advanceRecord.setFeeCode((String) criteria.get("feeCode"));
			advanceRecord.setBranchRedState((Integer) criteria.get("branchRedState"));
			advanceRecord.setCenterRedState((Integer) criteria.get("centerRedState"));
			advanceRecord.setDataFrom((Integer) criteria.get("dataFrom"));
			advanceRecord.setTimeQueryType((Integer) criteria.get("timeQueryType"));
		}
		List<AdvanceRecord> advanceRecords = advanceRecordService.findByEntity(advanceRecord);
		entities.setMain(advanceRecords);
		return entities;
	}

	/**
	 * 预付款保存
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/savereadstate", method = RequestMethod.POST)
	public StaticExchangeEntity<AdvanceRecord> saveRedState(@RequestBody StaticExchangeEntity<AdvanceRecord> entities) {
		if (log.isInfoEnabled()) {
			log.info("保存预付款阅读状态-------------------------------");
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer userId = userSession.getUserId();
		List<AdvanceRecord> advanceRecords = entities.getMain();
		try {
			advanceRecordService.saveRedState(advanceRecords, userId);
		} catch (Exception e) {
			e.printStackTrace();
			entities.setErrorCode("设置失败！");
			return entities;
		}
		return entities;
	}

}

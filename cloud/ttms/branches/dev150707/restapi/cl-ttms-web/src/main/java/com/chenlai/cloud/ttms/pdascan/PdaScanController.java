/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.pdascan;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.ttms.express.entity.CollectBill;
import com.chenlai.cloud.ttms.express.entity.SignBill;
import com.chenlai.cloud.ttms.express.entity.TransitBill;
import com.chenlai.cloud.ttms.express.service.ICollectScanService;
import com.chenlai.cloud.ttms.express.service.ISignBillService;
import com.chenlai.cloud.ttms.express.service.ITransitBillService;

/**
 * PDA设备控制器
 *
 * @author Lance.Lin
 */
@RestController
@RequestMapping(value = "/pdascan")
public class PdaScanController {

	@Autowired
	private ISignBillService signBillService;

	@Autowired
	private ITransitBillService transitBillService;

	@Autowired
	private ICollectScanService collectScanService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * PDA签收扫描记录查询
	 *
	 * @param condition jslet传递的查询条件
	 * @return SignBill静态实体类
	 */
	@RequestMapping(value = "querycollectscan", method = RequestMethod.POST)
	public StaticExchangeEntity<CollectBill> queryCollectScan(@RequestBody StaticExchangeEntity<CollectBill> condition) throws Exception {

		if (log.isInfoEnabled()) {
			log.info("PDA揽件扫描记录查询");
		}

		String wayBillNos = (String) condition.getSimpleCriteria().get("wayBillNos");
		String branchCode = (String) condition.getSimpleCriteria().get("branchCode");// 扫描网点
		String staffCode = (String) condition.getSimpleCriteria().get("staffCode");// 扫描人
		String receiverDestination = (String) condition.getSimpleCriteria().get("receiverDestination");// 扫描人

		@SuppressWarnings("unchecked")
		List<String> operateTime = (List<String>) condition.getSimpleCriteria().get("operateTime");// 扫描时间

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		CollectBill collectBill = new CollectBill();
		collectBill.setTenantId(tenantId);
		collectBill.setInnerCode(userSession.getInnerCode());

		if (StringUtils.isNotBlank(wayBillNos)) {
			String wayBillNosArr[] = wayBillNos.split("\n");
			List<String> conditionWayBillNos = new ArrayList<String>();
			for (String wayBillNo : wayBillNosArr) {
				if (!conditionWayBillNos.contains(wayBillNo)) {
					conditionWayBillNos.add(wayBillNo);
				}
			}
			collectBill.setWaybillNos(conditionWayBillNos);
		} else {
			if (StringUtils.isNotBlank(branchCode)) {
				collectBill.setBranchCode(branchCode);
			} else {
				collectBill.setBranchCode(userSession.getBranchCode());
			}
			collectBill.setStaffCode(staffCode);
			collectBill.setReceiverDestination(receiverDestination);
			// 处理日期查询参数
			if (operateTime != null && operateTime.size() > 1) {
				collectBill.setOperateTimeStart(DateUtil.parseISODate(operateTime.get(0)));
				collectBill.setOperateTimeEnd(DateUtil.parseISODate(operateTime.get(1)));
			}
		}

		StaticExchangeEntity<CollectBill> entity = new StaticExchangeEntity<CollectBill>();

		List<CollectBill> collectBills = collectScanService.findPdaCollectScan(collectBill);
		entity.setMain(collectBills);
		return entity;
	}

	/**
	 * PDA签收扫描记录查询
	 *
	 * @param condition jslet传递的查询条件
	 * @return SignBill静态实体类
	 */
	@RequestMapping(value = "querysignscan", method = RequestMethod.POST)
	public StaticExchangeEntity<SignBill> querySignScan(@RequestBody StaticExchangeEntity<SignBill> condition) throws Exception {

		if (log.isInfoEnabled()) {
			log.info("PDA签收扫描记录查询");
		}

		String wayBillNos = (String) condition.getSimpleCriteria().get("wayBillNos");
		String branchCode = (String) condition.getSimpleCriteria().get("branchCode");
		String signedPeople = (String) condition.getSimpleCriteria().get("signedPeople");
		String staffCode = (String) condition.getSimpleCriteria().get("staffCode");
		@SuppressWarnings("unchecked")
		List<String> operateTime = (List<String>) condition.getSimpleCriteria().get("operateTime");

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();
		SignBill signBill = new SignBill();
		signBill.setTenantId(tenantId);
		signBill.setInnerCode(innerCode);

		if (StringUtils.isNotBlank(wayBillNos)) {
			String wayBillNosArr[] = wayBillNos.split("\n");
			List<String> conditionWayBillNos = new ArrayList<String>();
			for (String wayBillNo : wayBillNosArr) {
				if (!conditionWayBillNos.contains(wayBillNo)) {
					conditionWayBillNos.add(wayBillNo);
				}
			}
			signBill.setWaybillNos(conditionWayBillNos);
		} else {
			signBill.setBranchCode(branchCode);
			signBill.setSignedPeople(signedPeople);
			signBill.setStaffCode(staffCode);
			// 处理日期查询参数
			if (operateTime != null && operateTime.size() > 1) {
				signBill.setOperateTimeStart(DateUtil.parseISODate(operateTime.get(0)));
				signBill.setOperateTimeEnd(DateUtil.parseISODate(operateTime.get(1)));
			}
		}

		StaticExchangeEntity<SignBill> entity = new StaticExchangeEntity<SignBill>();

		List<SignBill> signBills = signBillService.findSignBillScan(signBill);
		entity.setMain(signBills);
		return entity;
	}

	/**
	 * PDA扫描记录查询
	 *
	 * @param condition jslet传递的查询条件
	 * @return SignBill静态实体类
	 */
	@RequestMapping(value = "querybillscan", method = RequestMethod.POST)
	public StaticExchangeEntity<TransitBill> queryBillScan(@RequestBody StaticExchangeEntity<TransitBill> condition) throws Exception {

		if (log.isInfoEnabled()) {
			log.info("PDA扫描记录查询");
		}

		String wayBillNos = (String) condition.getSimpleCriteria().get("wayBillNos");
		String branchCode = (String) condition.getSimpleCriteria().get("branchCode");
		String scanType = (String) condition.getSimpleCriteria().get("scanType");
		String staffCode = (String) condition.getSimpleCriteria().get("staffCode");
		String customerCode = (String) condition.getSimpleCriteria().get("customerCode");

		String truckNo = (String) condition.getSimpleCriteria().get("truckNo");
		String siteCode = (String) condition.getSimpleCriteria().get("siteCode");
		@SuppressWarnings("unchecked")
		List<String> operateTime = (List<String>) condition.getSimpleCriteria().get("operateTime");

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		TransitBill bill = new TransitBill();
		bill.setTenantId(userSession.getTenantId());
		bill.setInnerCode(userSession.getInnerCode());
		bill.setScanType(scanType);

		if (StringUtils.isNotBlank(wayBillNos)) {
			String wayBillNosArr[] = wayBillNos.split("\n");
			List<String> conditionWayBillNos = new ArrayList<String>();
			for (String wayBillNo : wayBillNosArr) {
				if (!conditionWayBillNos.contains(wayBillNo)) {
					conditionWayBillNos.add(wayBillNo);
				}
			}
			bill.setWaybillNos(conditionWayBillNos);
		} else {
			bill.setBranchCode(branchCode);
			bill.setStaffCode(staffCode);
			bill.setCustomerCode(customerCode);
			bill.setTruckNo(truckNo);
			bill.setSiteCode(siteCode);
			// 处理日期查询参数
			if (operateTime != null && operateTime.size() > 1) {
				bill.setOperateTimeStart(DateUtil.parseISODate(operateTime.get(0)));
				bill.setOperateTimeEnd(DateUtil.parseISODate(operateTime.get(1)));
			}
		}

		StaticExchangeEntity<TransitBill> entity = new StaticExchangeEntity<TransitBill>();
		List<TransitBill> bills = transitBillService.findBillScan(bill);
		entity.setMain(bills);
		return entity;
	}
}

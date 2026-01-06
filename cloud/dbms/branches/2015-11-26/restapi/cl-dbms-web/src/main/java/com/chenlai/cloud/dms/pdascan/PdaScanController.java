/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.pdascan;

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

import com.chenlai.cloud.dms.common.DMSConstant;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.chenlai.cloud.dms.transitbill.entity.TransitBill;
import com.chenlai.cloud.dms.transitbill.service.ITransitBillService;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * PDA设备控制器
 *
 * @author lance.lin
 */
@RestController
@RequestMapping(value = "/pdascan")
public class PdaScanController {

	@Autowired
	private ITransitBillService transitBillService;

	@Autowired
	private IOrderService orderService;

	@Autowired
	private IBranchService branchService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * PDA扫描记录查询
	 *
	 * @param condition jslet传递的查询条件
	 * @return entity静态实体类
	 */
	@RequestMapping(value = "querybillscan", method = RequestMethod.POST)
	public StaticExchangeEntity<TransitBill> queryBillScan(@RequestBody StaticExchangeEntity<TransitBill> condition) throws Exception {

		if (log.isInfoEnabled()) {
			log.info("PDA扫描记录查询");
		}

		String wayBillNos = (String) condition.getSimpleCriteria().get("wayBillNos");
		String scanType = (String) condition.getSimpleCriteria().get("scanType");
		String siteCode = (String) condition.getSimpleCriteria().get("siteCode");
		String preOrNextStation = (String) condition.getSimpleCriteria().get("preOrNextStation");
		@SuppressWarnings("unchecked")
		List<String> scanDate = (List<String>) condition.getSimpleCriteria().get("scanDate");

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();

		// 查询用户网点及其子网点
		List<String> branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);

		TransitBill bill = new TransitBill();
		bill.setTenantId(tenantId);
		bill.setBranchCodes(branchCodes);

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
			bill.setScanType(scanType);
			bill.setSiteCode(siteCode);
			bill.setPreOrNextStation(preOrNextStation);
			// 处理日期查询参数
			if (scanDate != null && scanDate.size() > 1) {
				bill.setOperateTimeStart(DateUtil.dateToStr(DateUtil.parseISODate(scanDate.get(0)), DateUtil.FORMAT_yyyyMMddHHmmss));
				bill.setOperateTimeEnd(DateUtil.dateToStr(DateUtil.parseISODate(scanDate.get(1)), DateUtil.FORMAT_yyyyMMddHHmmss));
			}
		}
		StaticExchangeEntity<TransitBill> entity = new StaticExchangeEntity<TransitBill>();
		List<TransitBill> bills = transitBillService.findBillScan(bill);
		for (TransitBill transitBill : bills) {
			transitBill.setScanDate(DateUtil.strOldToNewStr(transitBill.getScanDate(), DateUtil.FORMAT_yyyyMMddHHmmss, DateUtil.ISO_DATE_FORMAT));
		}
		entity.setMain(bills);
		return entity;
	}

	/**
	 * 
	 * 保存柜台到件扫描
	 *
	 * @param entity
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "save", method = RequestMethod.POST)
	public StaticExchangeEntity<TransitBill> saveDeliveryInfo(@RequestBody StaticExchangeEntity<TransitBill> entity) throws Exception {
		List<TransitBill> transitBills = entity.getMain();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		String userId = userSession.getUserId().toString();
		TransitBill transitBill = transitBills.get(0);
		String orderNo = transitBill.getOrderNo();
		Integer state = transitBill.getState();

		transitBill.setSiteCode(branchCode);
		transitBill.setTenantId(tenantId);
		transitBill.setSiteOperator(userId);
		transitBill.setOperationDate(DateUtil.dateToStr(DateUtil.getNow(), DateUtil.FORMAT_yyyyMMddHHmmss));
		transitBill.setScanDate(DateUtil.dateToStr(DateUtil.getNow(), DateUtil.FORMAT_yyyyMMddHHmmss));
		transitBill.setStatus(DMSConstant.TRANSITBILL_STATE_ONE);
		transitBill.setScanType(DMSConstant.TRANSITBILL_SCANTYPE_ELEVEN);
		transitBill.setEnterTime(DateUtil.getNow());
		transitBill.setEnterUser(userId);

		// 保存扫描信息
		transitBillService.insertTransitBills(transitBill);
		// 更新订单状态为已到件（已经签收不修改订单状态）
		if (state == null || state != DMSConstant.ORDER_STATE_NINE) {
			orderService.updateByOrderNo(tenantId, orderNo, DMSConstant.ORDER_STATE_FOUR);
		}

		StaticExchangeEntity<TransitBill> orderEntity = new StaticExchangeEntity<TransitBill>();
		return orderEntity;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizlog.IBizLogService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.tms.stock.Stock;

/**
 * 运单信息审核控制器
 *
 * @author Lance.Lin
 */
@RestController
@RequestMapping("/waybill")
public class WayBillAuditController {

	@Autowired
	private IWayBillAuditService wayBillAuditService;

	@Autowired
	private IBizLogService bizLogService;

	@Autowired
	private IBranchService branchService;

	/**
	 * 运单信息审核查询
	 *
	 * @param request
	 * @param condition
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/queryaudit", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> queryAudit(@RequestBody StaticExchangeEntity<WayBill> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		List<Branch> branchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
		int size = branchs.size();
		List<String> branchCodes = new ArrayList<String>(size);
		for (int i = 0; i < size; i++) {
			branchCodes.add(branchs.get(i).getBranchCode());
		}

		// 用于填充运单的查询参数
		WayBill queryAudit = new WayBill();
		queryAudit.setTenantId(tenantId);

		// 用于填充库存的查询参数
		Stock stock = new Stock();
		stock.setTenantId(tenantId);

		// 默认只查询未审核
		queryAudit.setAuditState(0);
		// 验证数据
		Map<String, Object> map = condition.getSimpleCriteria();
		if (map != null) {
			String wayBillNo = (String) map.get("wayBillNo");
			if (StringUtils.isNotEmpty(wayBillNo)) {
				// 运单编号
				String wayBillNos = wayBillNo;

				String arrays[] = wayBillNos.split("\n");
				List<String> conditionWaybillNo = new ArrayList<String>();
				for (String waybillno : arrays) {
					// 判断List集合中是否存再重复
					if (conditionWaybillNo.contains(waybillno)) {
						continue;
					}
					if (StringUtils.isNotEmpty(waybillno)) {
						conditionWaybillNo.add(waybillno.trim());
					}
				}
				queryAudit.setWayBillNos(conditionWaybillNo);
				queryAudit.setBranchCodeList(branchCodes);
			} else {
				if (map.get("createTime") != null) {
					List<String> createTimes = (List<String>) map.get("createTime");
					String startTime = createTimes.get(0);
					queryAudit.setStartTime(DateUtil.parseISODate(startTime));
					if (createTimes.size() > 1) {
						String endTime = createTimes.get(1);
						queryAudit.setEndTime(DateUtil.parseISODate(endTime));
					}
				}
				queryAudit.setReceiverDestination((String) map.get("receiverDestination"));
				if (map.get("senderBranch") == null) {
					queryAudit.setBranchCodeList(branchCodes);
				} else {
					List<String> temp = new ArrayList<String>();
					temp.add((String) map.get("senderBranch"));
					queryAudit.setBranchCodeList(temp);
				}
				queryAudit.setSenderBranch((String) map.get("senderBranch"));
				queryAudit.setReceiverBranch((String) map.get("receiverBranch"));
				queryAudit.setSenderCustomer((String) map.get("senderCustomer"));
				queryAudit.setSenderTel((String) map.get("senderTel"));

				queryAudit.setReceiverCustomer((String) map.get("receiverCustomer"));
				queryAudit.setReceiverTel((String) map.get("receiverTel"));

				if (map.get("state") != null) {
					queryAudit.setState((Integer) map.get("state"));
				}
				if (map.get("auditState") != null) {
					queryAudit.setAuditState((Integer) map.get("auditState"));
				}
			}
		}

		List<WayBill> rows = wayBillAuditService.findWayBill(queryAudit, stock);
		StaticExchangeEntity<WayBill> datas = new StaticExchangeEntity<WayBill>();
		datas.setMain(rows);

		return datas;
	}

	/**
	 * 运单审核删除
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> delete(String waybillno) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String userCode = userSession.getUserCode();
		Integer userId = userSession.getUserId();
		String branchCode = userSession.getBranchCode();

		// 返回结果
		StaticExchangeEntity<WayBill> entities = new StaticExchangeEntity<WayBill>();
		entities.setErrorCode("t1013");
		entities.setErrorMessage(MessageHelper.getMessage("t1013"));

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("tenantId", tenantId);
		map.put("waybillNo", waybillno);

		try {
			wayBillAuditService.delete(userCode, userId, tenantId, waybillno, branchCode);
			entities.setErrorCode(null);
			entities.setErrorMessage(MessageHelper.getMessage("t1012"));
		} catch (CLException e) {
			entities.setErrorMessage(e.getMessage());
			throw e;
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return entities;
	}

	/**
	 * 运单审核（含批量审核）
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/audit", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> audit(@RequestBody StaticExchangeEntity<WayBill> entities) throws Exception {
		List<WayBill> wayBills = entities.getMain();
		wayBillAuditService.audit(wayBills);
		return entities;
	}
}

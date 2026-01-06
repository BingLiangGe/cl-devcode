/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.waybill;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.waybill.entity.Waybill;
import com.chenlai.cloud.dms.waybill.service.IWaybillService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 运单控制类
 * 
 * @author swing.luo
 */

@RestController
@RequestMapping("/waybill")
public class WaybillController {
	/**
	 * 日志读写器
	 */
	private static Logger logger = LoggerFactory.getLogger(WaybillController.class);

	@Autowired
	private IWaybillService waybillService;

	/**
	 * 运单保存
	 *
	 * @param jslet传递的数据
	 * @return entity静态实体类
	 */
	@RequestMapping(value = "/savelist", method = RequestMethod.POST)
	public StaticExchangeEntity<Waybill> saveList(@RequestBody StaticExchangeEntity<Waybill> requestEntity) throws Exception {
		UserSession userSession = UserSessionContext.getSessionContext();
		List<Waybill> waybillList = null;
		Integer tenantId = null;
		String creatorCode = null, branchCode = null;
		String settlementCenter = null;
		Integer userId = null;
		try {
			waybillList = requestEntity.getMain();
			if (waybillList != null && !waybillList.isEmpty()) {
				tenantId = userSession.getTenantId();
				creatorCode = userSession.getUserCode();
				branchCode = userSession.getBranchCode();
				settlementCenter = userSession.getSettlementCenter();
				userId = userSession.getUserId();
				for (Waybill waybill : waybillList) {
					waybill.setTenantId(tenantId);
					waybill.setCreatorCode(creatorCode);
					waybill.setPickupState(0); // 可选值：0-未接货；1-已接货；9-无需接货
					waybill.setAuditState(0); // auditState#审核状态#可选值：0-未审核； 1-已审核
					waybill.setBranchCode(branchCode);
					waybill.setSettlementCenter(settlementCenter);
					waybill.setUserId(userId);
				}
				waybillService.saveWaybills(tenantId, waybillList);
			} else {
				logger.debug("运单提交的数据为空.");
			}
			return requestEntity;
		} catch (Exception e) {
			throw e;
		} finally {
			userSession = null;
			tenantId = null;
			waybillList = null;
		}
	}
}

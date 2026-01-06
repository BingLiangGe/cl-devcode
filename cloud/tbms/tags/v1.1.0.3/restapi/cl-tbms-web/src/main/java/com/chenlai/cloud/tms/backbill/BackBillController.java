/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.backbill;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 回单查询
 * 
 * @author vincent.deng
 */

@RestController
@RequestMapping(value = "/backbill")
public class BackBillController {

	@Autowired
	private IBackBillService backbillService;

	/**
	 * 回单信息查询
	 *
	 * @param request
	 * @param condition
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicEntity entity, HttpServletRequest request) {
		// 验证数据
		Map<String, Object> simpleCriteria = entity.getValue("simpleCriteria");

		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();

		if (simpleCriteria != null) {
			// 单号参数
			String billNos = (String) simpleCriteria.get("billNo");
			String queryType = (String) simpleCriteria.get("queryType");

			// 存储各个子单号
			List<String> allBillNos = null;
			if (StringUtils.isNotBlank(billNos)) {
				// 实例化数组
				allBillNos = new ArrayList<String>();

				String billNosArr[] = billNos.split("\n");
				for (String billno : billNosArr) {
					if (!billno.equals("")) {
						allBillNos.add(billno);
					}
				}
			}

			if (allBillNos != null && allBillNos.size() > 0) {
				List<IDynamicEntity> entityList = backbillService.findBackBillbyNo(queryType, allBillNos, sessionUser.getTenantId(),
						sessionUser.getBranchCode());
				reEntity.setMain(entityList);
			} else {
				Map<String, Object> params = new HashMap<String, Object>(); // 用于存放查询的map
				params.put("senderbranch", simpleCriteria.get("senderBranch"));// 寄件网点
				params.put("sendercustomer", simpleCriteria.get("senderCustomer")); // 寄件客户
				params.put("receiverdestination", simpleCriteria.get("receiverDestination"));// 目的地
				params.put("receiverbranch", simpleCriteria.get("receiverBranch"));// 目的网点
				params.put("receivercustomer", simpleCriteria.get("receiverCustomer"));// 收件客户

				List<String> etds = (List<String>) simpleCriteria.get("sendTime");
				if (etds != null && etds.size() > 1) {
					params.put("startTime", DateUtil.parseISODate(etds.get(0)));
					params.put("endTime", DateUtil.parseISODate(etds.get(1)));
				}
				reEntity.setMain(backbillService.findBackBill(sessionUser.getTenantId(), sessionUser.getBranchCode(), params));
			}
		}
		return reEntity;
	}
}

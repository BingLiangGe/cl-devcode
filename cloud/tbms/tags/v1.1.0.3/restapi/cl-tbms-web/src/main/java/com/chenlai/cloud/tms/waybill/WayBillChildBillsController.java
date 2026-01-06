/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 子单打印控制器
 *
 * @author Lance.Lin
 */
@RestController
@RequestMapping("/waybills")
public class WayBillChildBillsController {

	@Autowired
	private IWayBillChildBillsService wayBillChildBillsService;

	/**
	 * 子单打印查询
	 *
	 * @param request
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<WayBill> queryChildBills(@RequestBody StaticExchangeEntity<WayBill> condition, HttpServletRequest request)
			throws Exception {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		WayBill queryChildBills = new WayBill();
		queryChildBills.setTenantId(sessionUser.getTenantId());
		queryChildBills.setInnerCode(sessionUser.getInnerCode());

		// 子单号数组
		List<String> conditionWaybillNo = new ArrayList<String>();

		// 读取运单号数据
		if (condition != null && condition.getSimpleCriteria() != null) {
			String wayBillNos = (String) condition.getSimpleCriteria().get("wayBillNo");
			// 根据单号查询
			if (StringUtils.isNotBlank(wayBillNos)) {
				String wayBillNosArr[] = wayBillNos.split("\n");
				for (String waybillno : wayBillNosArr) {
					conditionWaybillNo.add(waybillno);
				}
				queryChildBills.setWayBillNos(conditionWaybillNo);
			}
			// 根据日期查询
			if (condition.getSimpleCriteria().get("createTime") != null) {
				@SuppressWarnings("unchecked")
				List<String> createTimes = (List<String>) condition.getSimpleCriteria().get("createTime");
				String createTime1 = createTimes.get(0);
				if (StringUtils.isNotBlank(createTime1)) {
					queryChildBills.setStartTime(DateUtil.parseISODate(createTime1));
				}
				if (createTimes.size() > 1) {
					String createTime2 = createTimes.get(1);
					queryChildBills.setEndTime(DateUtil.parseISODate(createTime2));
				}
			}
		}


		// 不显示无子单号的信息
		queryChildBills.setIsChildBillRequest(true);
		List<WayBill> rows = wayBillChildBillsService.findChildBills(queryChildBills);
		StaticExchangeEntity<WayBill> datas = new StaticExchangeEntity<WayBill>();
		datas.setMain(rows);

		return datas;
	}
}

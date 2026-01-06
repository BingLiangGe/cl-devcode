/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.staff;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.staff.entity.Staff;
import com.chenlai.cloud.paas.staff.service.IStaffService;

/**
 * 提供接口给pda调用
 *
 * @author Terry.Zhong
 *
 */
@RestController
@RequestMapping("/staff")
public class StaffController {
	/**
	 * 日志读写器
	 */
	private static Logger logger = LoggerFactory.getLogger(StaffController.class);

	@Autowired
	private IStaffService staffService;

	/**
	 * 取得员工的信息
	 *
	 * @param staffId 员工ID
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "get", method = RequestMethod.POST)
	public Map<String, Object> getStaffInfo(Integer staffId) throws Exception {
		if (logger.isDebugEnabled()) {
			logger.debug("请求员工信息：[staffId:" + staffId + "]");
		}

		Map<String, Object> resultMap = new HashMap<String, Object>();
		if (staffId == null) {
			return resultMap;
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Staff staff = staffService.findById(userSession.getTenantId(), staffId);
		if (staff != null) {
			resultMap.put("staffId", staff.getStaffId());
			resultMap.put("staffCode", staff.getStaffCode());
			resultMap.put("staffName", staff.getStaffName());
			resultMap.put("mobile", staff.getMobile());
			resultMap.put("sex", staff.getSex());

			resultMap.put("address", staff.getAddress());
			resultMap.put("roleName", staff.getRoleName());
			resultMap.put("branchCode", userSession.getBranchCode());
			resultMap.put("branchName", userSession.getBranchName());
		}

		return resultMap;
	}
}

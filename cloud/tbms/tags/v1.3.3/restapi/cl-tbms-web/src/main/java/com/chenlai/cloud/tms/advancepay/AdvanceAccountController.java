/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 预付款账户管理
 * 
 * @author chenlai0030
 */
@RestController
@RequestMapping("/advanceaccount")
public class AdvanceAccountController {

	@Autowired
	private IAdvanceAccountService advanceAccountService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public DynamicExchangeEntity saveAdvanceAccount(@RequestBody DynamicExchangeEntity entity) {
		Map<String, Object> info = new HashMap<>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		String center = userSession.getSettlementCenter();
		try {
			boolean isSuccess = advanceAccountService.save(tenantId, entity.getMain());
			if (isSuccess) {
				info.put("saveOk", true);
				info.put("sendInfo", "添加账户成功！");
			} else {
				info.put("saveOk", false);
				info.put("sendInfo", "添加账户失败！");
			}
			entity.setExtraInfo(info);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return entity;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public DynamicExchangeEntity updateAdvanceAccount(@RequestBody DynamicExchangeEntity entity) {
		Map<String, Object> info = new HashMap<>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		String center = userSession.getSettlementCenter();
		try {
			Map<String, Object> map = entity.getMain().get(0);
			if (map.get("center") == null) {
				map.put("center", center);
			}
			boolean isSuccess = advanceAccountService.update(tenantId, entity.getMain());
			if (isSuccess) {
				info.put("saveOk", true);
				info.put("sendInfo", "添加账户成功！");
			} else {
				info.put("saveOk", false);
				info.put("sendInfo", "添加账户失败！");
			}
			entity.setExtraInfo(info);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return entity;
	}

	@RequestMapping(value = "/shutAccountState", method = RequestMethod.POST)
	public Map<String, Object> shutAccountState(String center, String accountId, String branchCode) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();//
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		AdvanceAccount advanceAccount = new AdvanceAccount();
		boolean isSuccess = false;
		try {
			advanceAccount.setCenter(center);
			advanceAccount.setAccountId(Integer.parseInt(accountId));
			advanceAccount.setBranchCode(branchCode);
			advanceAccount.setTenantId(tenantId);
			advanceAccount.setAccountState("0");
			isSuccess = advanceAccountService.shutAccountState(advanceAccount);
			if (isSuccess) {
				result.put("result", "success");
			} else {
				result.put("result", "false");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;

	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<AdvanceAccount> queryAdvanceAccount(@RequestBody StaticExchangeEntity<AdvanceAccount> entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		String center = userSession.getSettlementCenter();
		AdvanceAccount advanceAccount = new AdvanceAccount();

		// 校验数据
		Map<String, Object> map = entity.getSimpleCriteria();
		if (map != null) {
			if (map.get("accountState") != null) {
				advanceAccount.setAccountState(map.get("accountState").toString());
			}
			if (map.get("alertBalance") != null) {
				advanceAccount.setAlertBalance(Double.parseDouble(map.get("alertBalance").toString()));
			}
			if (map.get("closeSysAmount") != null) {
				advanceAccount.setCloseSysAmount(Integer.parseInt(map.get("closeSysAmount").toString()));
			}
			if (map.get("branchCode") != null) {
				advanceAccount.setBranchCode((String) map.get("branchCode"));
			} else {
				advanceAccount.setBranchCode(branchCode);
			}
			advanceAccount.setCenter(center);
			advanceAccount.setTenantId(tenantId);
		}
		List<AdvanceAccount> rows = advanceAccountService.findAdvanceAccount(advanceAccount);
		StaticExchangeEntity<AdvanceAccount> datas = new StaticExchangeEntity<AdvanceAccount>();
		datas.setMain(rows);
		return datas;

	}
}

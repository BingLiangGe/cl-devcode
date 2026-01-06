/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

import java.util.ArrayList;
import java.util.Date;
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

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 预付款账户管理
 * 
 * @author elvis.cai
 */
@RestController
@RequestMapping("/advanceaccount")
public class AdvanceAccountController {

	@Autowired
	private IAdvanceAccountService advanceAccountService;

	@Autowired
	private IBranchService branchService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 
	 * 添加账号
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public DynamicExchangeEntity saveAdvanceAccount(@RequestBody DynamicExchangeEntity entity) {
		Map<String, Object> info = new HashMap<>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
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
			log.error("添加预付款账户失败", e);
		}
		entity.setMain(null);
		return entity;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public DynamicExchangeEntity updateAdvanceAccount(@RequestBody DynamicExchangeEntity entity) {
		Map<String, Object> info = new HashMap<>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String center = userSession.getSettlementCenter();
		try {
			Map<String, Object> map = entity.getMain().get(0);
			if (map.get("center") == null) {
				map.put("center", center);
			}
			if (map.get("accountState").equals("1") && map.get("startTime") == null) {
				map.put("startTime", new Date());
			} else if (map.get("accountState").equals("0")) {
				map.put("startTime", null);
			}
			boolean isSuccess = advanceAccountService.update(tenantId, entity.getMain());
			if (isSuccess) {
				info.put("saveOk", true);
				info.put("sendInfo", "修改账户成功！");
			} else {
				info.put("saveOk", false);
				info.put("sendInfo", "修改账户失败！");
			}
			entity.setExtraInfo(info);
		} catch (Exception e) {
			e.printStackTrace();
			log.error("修改预付款账户失败", e);
		}

		return entity;
	}

	@RequestMapping(value = "/shutAccountState", method = RequestMethod.POST)
	public Map<String, Object> shutAccountState(String center, String accountId, String branchCode, String accountState) throws Exception {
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
			advanceAccount.setAccountState(accountState);
			if (accountState.equals("1")) {
				advanceAccount.setStartTime(new Date());
			} else {
				advanceAccount.setStartTime(null);
			}
			isSuccess = advanceAccountService.shutAccountState(advanceAccount);
			if (isSuccess) {
				result.put("result", "success");
			} else {
				result.put("result", "false");
			}

		} catch (Exception e) {
			e.printStackTrace();
			log.error("启用/听用失败！", e);
		}
		return result;

	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<AdvanceAccount> queryAdvanceAccount(@RequestBody StaticExchangeEntity<AdvanceAccount> entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		AdvanceAccount advanceAccount = new AdvanceAccount();

		// 校验数据
		Map<String, Object> map = entity.getSimpleCriteria();
		if (map != null) {
			advanceAccount.setCenter(branchCode);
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
			}
		} else {
			// 本网点及下属网点
			List<Branch> localBranchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
			List<String> bList = new ArrayList<String>();
			for (int i = 0; i < localBranchs.size(); i++) {
				bList.add(localBranchs.get(i).getBranchCode());
			}
			advanceAccount.setBranchCodes(bList);
		}
		advanceAccount.setCenter(branchCode);
		advanceAccount.setTenantId(tenantId);

		List<AdvanceAccount> rows = advanceAccountService.findAdvanceAccount(advanceAccount);
		StaticExchangeEntity<AdvanceAccount> datas = new StaticExchangeEntity<AdvanceAccount>();
		datas.setMain(rows);
		return datas;
	}

	/**
	 * 用户登陆数据提示
	 */
	@RequestMapping(value = "/queryAlert", method = RequestMethod.POST)
	public DynamicExchangeEntity queryAlertInfo() {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		AdvanceAccount advanceAccount = new AdvanceAccount();
		advanceAccount.setTenantId(tenantId);
		advanceAccount.setBranchCode(branchCode);
		List<AdvanceAccount> rows = advanceAccountService.findAdvanceAccount(advanceAccount);
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		Map<String, Object> info = new HashMap<>();
		String infoKey = "info";
		String stateKey = "state";

		if (rows == null || rows.size() == 0) {
			info.put(stateKey, "2");
			entity.setExtraInfo(info);
			return entity;
		}
		AdvanceAccount account = rows.get(0);
		Double currentBalance = account.getCurrentBalance();
		Double alertBalance = account.getAlertBalance();
		Double closeSysAmount = account.getCloseSysAmount();

		String accountState = account.getAccountState();

		if (currentBalance > alertBalance && currentBalance > closeSysAmount) {
			info.put(infoKey, "当前预付款余额" + currentBalance + ",警戒金额" + alertBalance + ",关闭金额" + closeSysAmount + "。");
			info.put(stateKey, "1");
		} else if (currentBalance <= alertBalance && currentBalance > closeSysAmount) {
			info.put(infoKey, "当前预付款余额低于警戒金额，请及时充值!预付款余额" + currentBalance + ",警戒金额" + alertBalance + ",关闭金额" + closeSysAmount + "。");
			info.put(stateKey, "1");
		} else {
			info.put(infoKey, "当前预付款余额低于关闭金额，部分功能将不能使用，请及时充值!预付款余额" + currentBalance + ",警戒金额" + alertBalance + ",关闭金额" + closeSysAmount + "。");
			info.put(stateKey, "0");
		}

		if (accountState != null && "0".equals(accountState)) {
			info.put(stateKey, "2");
			if (info.containsKey(infoKey)) {
				info.remove(infoKey);
			}
		}

		entity.setExtraInfo(info);
		return entity;
	}

	@RequestMapping(value = "/getadvanceaccountbranch", method = RequestMethod.POST)
	public StaticExchangeEntity<Branch> getAdvanceAccountBranch() {
		StaticExchangeEntity<Branch> result = new StaticExchangeEntity<Branch>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		if (userSession.getIsSettlementCenter() == 0) {
			result.setErrorCode("本页面非财务中心不能操作！");
			return result;
		}
		List<Branch> branchs = new ArrayList<Branch>();
		try {
			branchs = advanceAccountService.getAdvanceAccountBranch(branchCode, tenantId);

		} catch (Exception e) {
			result.setErrorCode("获取预付款网点失败！");
			return result;
		}
		result.setMain(branchs);
		return result;
	}
}

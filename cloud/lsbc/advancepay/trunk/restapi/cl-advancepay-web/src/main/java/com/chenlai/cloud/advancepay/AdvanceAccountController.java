/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.advancepay;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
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
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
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

	@RequestMapping(value = "/getadvancefeetypebybranch", method = RequestMethod.POST)
	public StaticExchangeEntity<AdvanceAccountFeeType> getAdvanceFeeTypeByBranch(String branchCode) {

		StaticExchangeEntity<AdvanceAccountFeeType> result = new StaticExchangeEntity<AdvanceAccountFeeType>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<AdvanceAccountFeeType> feeTypes = new ArrayList<AdvanceAccountFeeType>();
		try {
			feeTypes = advanceAccountService.findFeeTypeByBranch(tenantId, branchCode);
		} catch (Exception e) {
			e.printStackTrace();
			result.setErrorCode("获取预付款设置费用失败！");
			return result;
		}
		result.setMain(feeTypes);
		return result;
	}

	@RequestMapping(value = "/findaccountfeetype", method = RequestMethod.POST)
	public StaticExchangeEntity<AdvanceAccountFeeType> findAccountFeeType(@RequestBody StaticExchangeEntity<AdvanceAccountFeeType> entity) {

		if (log.isInfoEnabled()) {
			log.info("预付款费用设置查询");
		}

		Map<String, Object> criteria = entity.getSimpleCriteria();
		Integer accountId = (Integer) criteria.get("accountId");
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<AdvanceAccountFeeType> result = advanceAccountService.findFeeType(tenantId, accountId, null);

		entity.setMain(result);
		return entity;
	}

	@RequestMapping(value = "/saveaccountfeetype", method = RequestMethod.POST)
	public StaticExchangeEntity<AdvanceAccountFeeType> saveAccountFeeType(@RequestBody StaticExchangeEntity<AdvanceAccountFeeType> entity) {

		if (log.isInfoEnabled()) {
			log.info("预付款费用设置");
		}

		Map<String, Object> extraInfo = entity.getExtraInfo();
		String branchCode = (String) extraInfo.get("branchCode");
		Integer accountType = 0;

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		advanceAccountService.saveAccountFeeType(tenantId, branchCode, accountType, entity.getMain());

		entity.setExtraInfo(getSuccessMap());
		return entity;
	}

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
			if (map.get("accountType") == null) {// 验证预付款类型
				throw new CLException("a001");
			}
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
	public Map<String, Object> shutAccountState(String center, String accountId, String branchCode, String accountState, String accountType)
			throws Exception {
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
			advanceAccount.setAccountType(Integer.parseInt(accountType));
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
			log.error("启用/停用失败！", e);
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
			if (StringUtils.isEmpty(map.get("accountType").toString())) {// 验证预付款类型
				throw new CLException("a001");
			} else {
				advanceAccount.setAccountType(Integer.parseInt(map.get("accountType").toString()));
			}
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

	@RequestMapping(value = "/queryfeetypeaccount", method = RequestMethod.POST)
	public StaticExchangeEntity<AdvanceAccount> queryFeeTypeAccount(@RequestBody StaticExchangeEntity<AdvanceAccount> entity) {

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		AdvanceAccount advanceAccount = new AdvanceAccount();
		advanceAccount.setAccountType(0);

		// 校验数据
		Map<String, Object> criteria = entity.getSimpleCriteria();

		if (criteria != null && criteria.get("branchCode") != null) {
			advanceAccount.setBranchCode((String) criteria.get("branchCode"));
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

		List<AdvanceAccount> rows = advanceAccountService.findAccountFeeType(advanceAccount);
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
		advanceAccount.setAccountType(1);// 货款型
		List<AdvanceAccount> rows = advanceAccountService.findAdvanceAccount(advanceAccount);
		advanceAccount.setAccountType(0);// 结算型
		List<AdvanceAccount> rows1 = advanceAccountService.findAdvanceAccount(advanceAccount);
		rows.addAll(rows1);
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		Map<String, Object> info = new HashMap<>();
		String stateKey = "state";// 0:当前预付款余额低于关闭金额;1:当前预付款余额高于关闭金额,2:预付款账户不存在或没有启用
		Integer stateJS = 2;// 结算预付款状态
		Integer stateHK = 2;// 货款预付款状态
		String infoKeyJS = "";// 结算预付款提示内容
		String infoKeyHK = "";// 货款预付款提示内容

		if (rows == null || rows.size() == 0) {
			info.put(stateKey, "2");
			entity.setExtraInfo(info);
			return entity;
		}
		for (AdvanceAccount account : rows) {
			Double currentBalance = account.getCurrentBalance();
			Double alertBalance = account.getAlertBalance();
			Double closeSysAmount = account.getCloseSysAmount();
			String accountState = account.getAccountState();
			Integer accountType = account.getAccountType();
			String advancepayTypeStr = null;
			if (accountType == 1) {
				advancepayTypeStr = "货款";
			} else if (accountType == 0) {
				advancepayTypeStr = "结算";
			}
			String infoKey = "";
			Integer state = 2;
			if (currentBalance > alertBalance && currentBalance > closeSysAmount) {
				infoKey = "当前" + advancepayTypeStr + "预付款余额" + currentBalance + ",警戒金额" + alertBalance + ",关闭金额" + closeSysAmount + "。";
				state = 1;
			} else if (currentBalance <= alertBalance && currentBalance > closeSysAmount) {
				infoKey = "当前" + advancepayTypeStr + "预付款余额低于警戒金额，请及时充值!预付款余额" + currentBalance + ",警戒金额" + alertBalance + ",关闭金额" + closeSysAmount
						+ "。";
				state = 1;
			} else {
				infoKey = "当前" + advancepayTypeStr + "预付款余额低于关闭金额，部分功能将不能使用，请及时充值!预付款余额" + currentBalance + ",警戒金额" + alertBalance + ",关闭金额"
						+ closeSysAmount + "。";
				state = 0;
			}
			if (accountState != null && "0".equals(accountState)) {
				state = 2;
				infoKey = null;
			}
			if (accountType == 1) {
				stateHK = state;
				infoKeyHK = infoKey;
			} else if (accountType == 0) {
				stateJS = state;
				infoKeyJS = infoKey;
			}
		}
		if (stateJS == 0 || stateHK == 0) {
			info.put(stateKey, "0");
			info.put("info", infoKeyJS + " " + infoKeyHK);
		} else if ((stateJS != 0 && stateHK != 0) && (stateJS == 1 || stateHK == 1)) {
			info.put(stateKey, "1");
			info.put("info", infoKeyJS + " " + infoKeyHK);
		} else if (stateJS == 2 && stateHK == 2) {
			info.put(stateKey, "2");
		}
		entity.setExtraInfo(info);
		return entity;
	}

	@RequestMapping(value = "/getadvanceaccountbranch", method = RequestMethod.POST)
	public StaticExchangeEntity<Branch> getAdvanceAccountBranch(String accountType) {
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
			branchs = advanceAccountService.getAdvanceAccountBranch(branchCode, tenantId, accountType);
		} catch (Exception e) {
			e.printStackTrace();
			result.setErrorCode("获取预付款网点失败！");
			return result;
		}
		result.setMain(branchs);
		return result;
	}

	/**
	 * 返回成功后的信息
	 *
	 * @return java.util.Map
	 */
	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}
}

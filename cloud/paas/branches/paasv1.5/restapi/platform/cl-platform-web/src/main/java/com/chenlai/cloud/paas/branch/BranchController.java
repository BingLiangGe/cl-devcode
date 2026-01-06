/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.branch;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 网点控制类
 *
 * @author summer.wu
 */
@RestController
public class BranchController {

	@Autowired
	private IBranchService branchService;

	/**
	 * 查询租户下面所有网点
	 *
	 * @param condition
	 * @return StaticExchangeEntity<Branch>
	 */
	@RequestMapping(value = "/branch/getallbranch", method = RequestMethod.POST)
	public StaticExchangeEntity<Branch> getAllBranch() {
		StaticExchangeEntity<Branch> result = new StaticExchangeEntity<Branch>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		Branch branch = new Branch();
		branch.setTenantId(tenantId);

		branch.setIsEnabled(1);// 设置网点为已启用
		List<Branch> branchList = branchService.findBranchByEntity(branch);
		result.setMain(branchList);
		return result;
	}

	/**
	 * 查询同行网点
	 *
	 * @param condition
	 * @return StaticExchangeEntity<Branch>
	 */
	@RequestMapping(value = "/branch/getpeerbranch", method = RequestMethod.POST)
	public StaticExchangeEntity<Branch> getPeerbranch() {
		StaticExchangeEntity<Branch> result = new StaticExchangeEntity<Branch>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		Branch branch = new Branch();
		branch.setTenantId(tenantId);

		branch.setBranchType(9);// 设置网点类型为同行
		if (userSession.getIsSettlementCenter() == 1) {
			branch.setSettlementCenter(userSession.getBranchCode());// 自己本身为财务中心
		} else {
			branch.setSettlementCenter(userSession.getSettlementCenter());// 财务中心
		}
		branch.setIsEnabled(1);// 设置网点为已启用
		List<Branch> branchList = branchService.findBranchByEntity(branch);
		result.setMain(branchList);
		return result;
	}

	/**
	 * 查询同级或下属网点
	 *
	 * @param condition
	 * @return StaticExchangeEntity<Branch>
	 */
	@RequestMapping(value = "/branch/getsubbranch", method = RequestMethod.POST)
	public StaticExchangeEntity<Branch> getSubBranch() {
		StaticExchangeEntity<Branch> result = new StaticExchangeEntity<Branch>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		List<Branch> branchList = branchService.findBranchAndSubBranch(branchCode, tenantId);

		result.setMain(branchList);
		return result;
	}

	@RequestMapping(value = "/branch/find", method = RequestMethod.POST)
	public StaticExchangeEntity<Branch> findBranch(@RequestBody StaticExchangeEntity<Branch> entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Branch branch = new Branch();
		branch.setTenantId(tenantId);

		// 获取查询条件
		if (entity != null && entity.getSimpleCriteria() != null) {
			Map<String, Object> simpleCriteriaMap = entity.getSimpleCriteria();
			// @@ 重复代码"simpleCriteriaMap.get(...",需提交到变量 - Tony
			branch.setBranchName(StringUtils.isEmpty(simpleCriteriaMap.get("branchName")) ? null : (String) simpleCriteriaMap.get("branchName"));
			branch.setBranchCode(StringUtils.isEmpty(simpleCriteriaMap.get("branchCode")) ? null : (String) simpleCriteriaMap.get("branchCode"));
			branch.setManageMode(StringUtils.isEmpty(simpleCriteriaMap.get("manageMode")) ? null : Integer.parseInt(simpleCriteriaMap.get(
					"manageMode").toString()));
			branch.setIsEnabled(StringUtils.isEmpty(simpleCriteriaMap.get("isEnabled")) ? null : Integer.parseInt(simpleCriteriaMap.get("isEnabled")
					.toString()));
			branch.setBranchType(StringUtils.isEmpty(simpleCriteriaMap.get("branchType")) ? null : Integer.parseInt(simpleCriteriaMap.get(
					"branchType").toString()));
		}

		List<Branch> branchList = branchService.findBranchByEntity(branch);

		entity.setMain(branchList);
		return entity;
	}
}

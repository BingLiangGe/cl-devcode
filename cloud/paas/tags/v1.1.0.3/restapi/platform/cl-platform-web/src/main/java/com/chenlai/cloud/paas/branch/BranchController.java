/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.branch;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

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
	public StaticExchangeEntity<Branch> getAllBranch(HttpServletRequest request) {
		StaticExchangeEntity<Branch> result = new StaticExchangeEntity<Branch>();
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		Branch branch = new Branch();
		branch.setTenantId(sessionUser.getTenantId());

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
	public StaticExchangeEntity<Branch> getPeerbranch(HttpServletRequest request) {
		StaticExchangeEntity<Branch> result = new StaticExchangeEntity<Branch>();
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		Branch branch = new Branch();
		branch.setTenantId(sessionUser.getTenantId());

		branch.setBranchType(9);// 设置网点类型为同行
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
	public StaticExchangeEntity<Branch> getSubBranch(HttpServletRequest request) {
		StaticExchangeEntity<Branch> result = new StaticExchangeEntity<Branch>();
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<Branch> branchList = branchService.findBranchAndSubBranch(sessionUser.getBranchCode(), sessionUser.getTenantId());

		result.setMain(branchList);
		return result;
	}

	@RequestMapping(value = "/branch/find", method = RequestMethod.POST)
	public StaticExchangeEntity<Branch> findBranch(@RequestBody StaticExchangeEntity<Branch> entity, HttpServletRequest request) {
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Branch branch = new Branch();
		branch.setTenantId(sessionUser.getTenantId());

		// 获取查询条件
		if (entity != null && entity.getSimpleCriteria() != null) {
			Map<String, Object> simpleCriteriaMap = entity.getSimpleCriteria();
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

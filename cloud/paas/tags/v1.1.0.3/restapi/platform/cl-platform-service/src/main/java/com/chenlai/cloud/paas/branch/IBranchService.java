/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.branch;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 网点服务接口
 *
 * @author summer.wu
 */
public interface IBranchService {

	/**
	 * 新增、编辑网点信息
	 *
	 * @param tenantId 租户ID
	 * @param list 网点实体对象参数
	 * @throws CLException
	 */
	public boolean saveBranch(Integer tenantId, List<? extends IDynamicEntity> list) throws CLException;

	/**
	 * 添加网点
	 *
	 * @param branch 网点对象作为参数
	 */
	public void insertBranch(Branch branch);

	/**
	 * 查询网点
	 *
	 * @param branch 网点对象作为参数
	 * @return List<Site> 返回一个网点对象集合
	 */
	public List<Branch> findBranchByEntity(Branch branch);

	/**
	 *
	 * 查询状态为启用的网点及其子网点信息
	 *
	 * @param branchCode 网点编号
	 * @param tenantId 租户id
	 * @return 网点list
	 */
	public List<Branch> findBranchAndSubBranch(String branchCode, Integer tenantId);

	/**
	 *
	 * 查询状态为启用的网点信息
	 *
	 * @param tenantId 租户id
	 * @param branchCode 网点编号
	 *
	 * @return
	 */
	public Branch findByCode(Integer tenantId, String branchCode);

	/**
	 * 根据branchCode查询出该网点所属的财务中心（可能查询结果为其本身）
	 *
	 * @param tenantId 租户id
	 * @param branchCode 网点编号
	 * @return 财务中心 branchCode
	 */
	public String findSettlementCenterByCode(Integer tenantId, String branchCode);
}

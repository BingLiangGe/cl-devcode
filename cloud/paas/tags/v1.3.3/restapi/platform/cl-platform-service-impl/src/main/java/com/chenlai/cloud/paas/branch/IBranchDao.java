/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.branch;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;

/**
 * 网点DAO
 *
 * @author summer.wu
 */
public interface IBranchDao extends IPaasMarker {

	/**
	 * 添加网点信息
	 *
	 * @param branch 网点对象作为参数
	 */
	public void insertBranch(Branch branch);

	/**
	 * 修改网点信息
	 *
	 * @param branch 网点对象作为参数
	 */
	public void updateBranch(Branch branch);

	/**
	 * 根据查询条件查询网点列表
	 *
	 * @param branch 网点对象作为参数
	 * @return List<branch> 返回一个网点对象集合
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
	public List<Branch> findBranchAndSubBranch(@Param("branchCode") String branchCode, @Param("tenantId") Integer tenantId);

	/**
	 *
	 * 查询状态为启用的网点信息
	 *
	 * @param tenantId 租户id
	 * @param branchCode 网点编号
	 * @return
	 */
	public Branch findByCode(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 * 根据branchCode查询出该网点所属的财务中心（可能查询结果为其本身）
	 *
	 * @param tenantId 租户id
	 * @param branchCode 网点编号
	 * @return 财务中心 branchCode
	 */
	public String findSettlementCenterByCode(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 * 更新网点的父网点编码、内部编码及网点类型
	 *
	 * @param branch 网点对象
	 */
	public void updateInnerCode(Branch branch);

	/**
	 * 根据父网点编码查询子网点列表，不进行递归查询
	 *
	 * @param tenantId 租户ID
	 * @param parentBranch 父网点编码
	 * @return
	 */
	public List<Branch> findSubBranchByParentCode(@Param("tenantId") Integer tenantId, @Param("parentBranch") String parentBranch);

	/**
	 * 统计某一租户的某一网点编号的数量
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @return 满足条件的记录数
	 */
	public int findBranchCount(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 * 统计某一租户的某一网点编号的子网点数量，不递归统计
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @return 满足条件的记录数
	 */
	public int findSubBranchCount(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 * 查询某一网点的详细信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @return
	 */
	public Branch findBranchByBranchCode(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 * 根据网点编号删除网点
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @return 返回受影响的行数
	 */
	public int deleteBranch(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.branch;

import java.sql.SQLException;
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
	 * @param branchsetting 业务对象编码
	 * @throws CLException
	 */
	public boolean saveBranch(Integer tenantId, String branchsetting, List<? extends IDynamicEntity> list) throws CLException, SQLException;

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

	/**
	 * 
	 * 查询本网点及其子网点的网点编号，
	 *
	 * @author infi.wang
	 * @param tenantId 租户id
	 * @param innerCode 网点内部编码
	 * @return 网点编号数据集
	 */
	public List<String> findBranchAndSubBranchCodeByInnerCode(Integer tenantId, String innerCode);

	/**
	 * 
	 * 查询本财务中心和它的下级财务中心数据
	 *
	 * @author infi.wang 2015-10-20
	 * @param tenantId 租户id
	 * @param parentCenter 父级财务中心网点编号
	 * @return 本财务中心和它的下级财务中心
	 */
	public List<Branch> findCenterAndSubCenter(Integer tenantId, String parentCenter);

	/**
	 *
	 * 查询网点信息
	 *
	 * @param branchCode 网点编号列表
	 * @param tenantId 租户id
	 * @return 网点list
	 */
	public List<Branch> findBranchByCodeAndTenant(List<String> branchCodeList, Integer tenantId);
}

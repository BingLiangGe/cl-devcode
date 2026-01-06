/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.fee.service;

import java.util.List;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.wms.fee.entity.FinFeeList;

/**
 * 财务查询服务接口
 *
 * @author gavinzhou
 */
public interface IFinFeeListService {
	/**
	 *
	 * 查询指定客户的财务数据
	 *
	 * @param tenantId 租户id
	 * @param customerId 客户id
	 * @return
	 */
	List<FinFeeList> findFinFeeByCustomerId(Integer tenantId, String branchCode, Integer customerId);

	/**
	 *
	 * 根据租户ID查询费用基础表用于动态生成列头
	 *
	 * @param tenantId 租户id
	 * @return
	 */
	List<FinFeeList> findFeeByTenantId(Integer tenantId);

	/**
	 *
	 * 添加财务费用登记信息
	 *
	 * @param feeList
	 */
	void insert(FinFeeList feeList);

	/**
	 *
	 * 根据所属客户ID、所属仓库删除财务费用登记记录
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param customerId 所属客户ID
	 */
	boolean delete(Integer tenantId, String branchCode, Integer customerId);

	/**
	 *
	 * 将表单数据更新回数据库中
	 *
	 * @param feeList 列表数据，包括新增、修改及删除的数据
	 * @return
	 * @throws CLException
	 */
	boolean save(List<FinFeeList> feeList);

	/**
	 *
	 * 判断货主是否存在
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param customerId 所属客户ID
	 */
	public Integer findFeeListByCustomerIdCount(Integer tenantId, String branchCode, Integer customerId);

}

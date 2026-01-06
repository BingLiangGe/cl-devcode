/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 入库登记
 * 
 * @author Elvis.cai
 */
public interface IMaterialReceiptsAddService {
	/**
	 * 
	 * 新增入库登记
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点
	 * @param userId 用户ID
	 * @param main 数据对象
	 * @return
	 */
	String save(Integer tenantId, String branchCode, Integer userId, List<? extends IDynamicEntity> main);

	/**
	 * 
	 * 更新入库登记
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点
	 * @param userId 用户ID
	 * @param main 数据对象
	 */
	void updateMaStock(Integer tenantId, String branchCode, Integer userId, List<? extends IDynamicEntity> main);

	/**
	 * 
	 * 查询入库登记信息
	 *
	 * @param main
	 * @return
	 */
	List<CustomerMaterialReceipts> findMaReceipts(CustomerMaterialReceipts materialReceipts);
}

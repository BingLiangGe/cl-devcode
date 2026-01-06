/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.List;
import java.util.Map;

/**
 * 入库查询 service
 * 
 * @author abin.ge
 */
public interface IMaterialReceiptsService {

	/**
	 * 
	 * 入库查询
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 网点名称
	 * @param simpleCriteriaMap 查询条件
	 * @return List<CustomerMaterialReceipts> 查询结果集
	 */
	public List<CustomerMaterialReceipts> findMaterialReceipts(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap);

	/**
	 * 入库单查询修改
	 *
	 * @param customerMaterialReceipts 需要修改的数据
	 * @param oldQuantity 修改前的数量
	 */
	public String updateMaterialReceipts(CustomerMaterialReceipts customerMaterialReceipts, Integer oldQuantity);

	/**
	 * 
	 * 入库单修改
	 * 
	 * @param tenantId 租户id
	 * @param branchCode 仓库编号
	 */
	public void deleteMaterialReceiptsInfo(CustomerMaterialReceipts customerMaterialReceipts);
}

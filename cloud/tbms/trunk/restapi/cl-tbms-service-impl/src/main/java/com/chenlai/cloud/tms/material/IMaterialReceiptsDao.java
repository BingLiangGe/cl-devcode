/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 入库查询 数据访问层
 * 
 * @author abin.ge
 */
public interface IMaterialReceiptsDao extends ITbmsMarker {

	/**
	 * 
	 * 入库查询接口
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 入库网点
	 * @param materialId 物料名称
	 * @param supplier 供应商
	 * @param payState 支付状态
	 * @param operateBranch 操作网点
	 * @param startTime 开始时间
	 * @param endTime 结束是间
	 * @param receiptsNos 入库单集合
	 * @param branchCodes
	 * @return List<CustomerMaterialReceipts> 查询结果集
	 */
	public List<CustomerMaterialReceipts> findMaterialReceipts(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("materialId") Integer materialId, @Param("supplier") String supplier, @Param("payState") Integer payState,
			@Param("operateBranch") String operateBranch, @Param("startTime") Date startTime, @Param("endTime") Date endTime,
			@Param("receiptsNos") List<String> receiptsNos, @Param("branchCodes") List<String> branchCodes);

	/**
	 * 
	 * 修改入库单信息
	 * 
	 * @param materialReceipts 入库单记录
	 */
	public void updateMaterialReceipts(MaterialReceipts materialReceipts);

	/**
	 * 删除入库单
	 * 
	 * @param materialReceipts 入库记录
	 */
	public void deleteMaterialReceiptsInfo(CustomerMaterialReceipts customerMaterialReceipts);

}

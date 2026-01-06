/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pdascan;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 扫描表DAO
 * 
 * @author Summer.Wu
 */
public interface ITtPdaBillScanDao extends ITbmsMarker {

	/**
	 * 新增扫描纪录
	 *
	 * @param ttPdaBillScan -扫描实体类
	 */
	public void insertPdaBillScan(TtPdaBillScan ttPdaBillScan);

	/**
	 *
	 * 批量保存扫描数据
	 *
	 * @param transitBills
	 */
	public void saveTransitBills(@Param("list") List<TtPdaBillScan> transitBills);

	/**
	 * @param branchCode -网点编号
	 * @param truckNo -车辆编号
	 * @param scanType -扫描类型
	 * @return
	 */
	public List<TtPdaBillScan> findBillScanByCondition(@Param("tenantId") int tenantId, @Param("branchCode") String branchCode,
			@Param("truckNo") String truckNo, @Param("scanType") String scanType);

	/**
	 * 验证运单是否已被签收
	 *
	 * @param tenantId ：租户ID
	 * @param waybillNo ：运单编号
	 * @return
	 */
	public int comfirmWaybillSign(@Param("tenantId") Integer tenantId, @Param("waybillNo") String waybillNo);

	/**
	 * 查找问题件类型
	 *
	 * @param tenantId
	 * @param troubleTypeName
	 * @return
	 */
	public Integer findTroubleType(@Param("tenantId") Integer tenantId, @Param("troubleTypeCode") String troubleTypeCode);

	/**
	 * 查找运单的接收网点
	 *
	 * @param tenantId
	 * @param waybillNo
	 * @return
	 */
	public String findWaybillReceiverBranch(@Param("tenantId") Integer tenantId, @Param("waybillNo") String waybillNo);

}

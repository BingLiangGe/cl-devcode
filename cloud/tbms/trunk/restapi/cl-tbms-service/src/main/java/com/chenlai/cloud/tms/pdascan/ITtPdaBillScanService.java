/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pdascan;

import java.util.List;

/**
 * 扫描表服务接口
 * 
 * @author Summer.Wu
 */
public interface ITtPdaBillScanService {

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
	public void saveTransitBills(List<TtPdaBillScan> transitBills);

	/**
	 * @param tenantId -租户ID
	 * @param branchCode -网点编号
	 * @param truckNo -车辆编号
	 * @param scanType -扫描类型
	 * @return
	 */
	public List<TtPdaBillScan> findBillScanByCondition(int tenantId, String branchCode, String truckNo, String scanType);

	/**
	 * 验证运单是否已被签收
	 *
	 * @param tenantId ：租户ID
	 * @param waybillNo ：运单编号
	 * @return
	 */
	public int comfirmWaybillSign(Integer tenantId, String waybillNo);

	/**
	 * 查找问题件类型
	 *
	 * @param tenantId
	 * @param troubleTypeName
	 * @return
	 */
	public Integer findTroubleType(Integer tenantId, String troubleTypeCode);

	/**
	 * 查找运单的接收网点
	 *
	 * @param tenantId
	 * @param waybillNo
	 * @return
	 */
	public String findWaybillReceiverBranch(Integer tenantId, String waybillNo);

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.signbill.service;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.signbill.entity.SignBill;

/**
 * DMS签收件service层
 * 
 * @author infi.wang
 */
public interface ISignBillService {
	/**
	 * 
	 * 根据条件查询签收件
	 *
	 * @param tenantId 租户id
	 * @param orderNos 订单编号
	 * @param senderCustomerId 寄件客户id
	 * @param siteCode 签收网点编号
	 * @param signExplanationId 签收说明
	 * @param signStartTime 签收开始时间（查询条件）
	 * @param signEndTime 签收结束时间（查询条件）
	 * @param branchCodes 本网点及其子网点
	 * @return 签收件数据
	 */
	public List<SignBill> findSignBills(Integer tenantId, List<String> orderNos, Integer senderCustomerId, String siteCode,
			Integer signExplanationId, Date signStartTime, Date signEndTime, List<String> branchCodes);

	/**
	 * 
	 * 批量新增签收件
	 *
	 * @param signBills 签收件
	 * @return true:数据插入成功，false：数据插入异常
	 */
	public boolean addSignBills(List<SignBill> signBills);

	/**
	 * 
	 * 修改签收件
	 *
	 * @param signBill 签收件
	 */
	public void updateSignBill(SignBill signBill);

	/**
	 * 
	 * 删除签收件
	 *
	 * @param signBillId 签收件编号
	 */
	public void deleteSignBill(Integer signBillId);

	/**
	 * 
	 * 根据订单编号查询签收网点
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 订单号
	 * @return
	 */
	public List<SignBill> findSignBillByOrderNo(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo);

	/**
	 * 
	 * 查询订单编号列表(签收表)
	 *
	 * @param tenantId 租户id
	 * @param orderNos 指定的订单编号作为查询条件
	 * @author infi.wang
	 * @return 订单编号列表
	 */
	public List<String> findOrderNos(Integer tenantId, List<String> orderNos);

	/**
	 * 
	 * 批量保存签收
	 *
	 * @param signBills 签收数据
	 * @author infi.wang
	 */
	public void batchSaveSignbill(List<SignBill> signBills);

	/**
	 * 
	 * 查询已经取消的订单编号列表(签收表)
	 *
	 * @param tenantId 租户id
	 * @param orderNos 指定的订单编号作为查询条件
	 * @author infi.wang 2015-09-25
	 * @return 订单编号列表
	 */
	public List<String> findOrderNosByCanceled(Integer tenantId, List<String> orderNos);
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.signbill.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.expresstrack.entity.OrderState;
import com.chenlai.cloud.dms.signbill.entity.SignBill;

/**
 * 签收件Dao层
 * 
 * @author infi.wang
 */
public interface ISignBillDao extends IDbmsMarker {
	/**
	 * 
	 * 根据条件查询签收件
	 *
	 * @param tenantId 租户id
	 * @param orderNos 订单编号
	 * @param senderCustomerId 寄件客户id
	 * @param siteCode 签收网点编号
	 * @param signExplanationId 签收说明ID
	 * @param signStartTime 签收开始时间（查询条件）
	 * @param signEndTime 签收结束时间（查询条件）
	 * @param branchCodes 本网点及其子网点
	 * @return 签收件数据
	 */
	public List<SignBill> findSignBills(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos,
			@Param("senderCustomerId") Integer senderCustomerId, @Param("siteCode") String siteCode,
			@Param("signExplanationId") Integer signExplanationId, @Param("signStartTime") Date signStartTime,
			@Param("signEndTime") Date signEndTime, @Param("branchCodes") List<String> branchCodes);

	/**
	 * 
	 * 批量新增签收件
	 *
	 * @param signBills 签收件
	 */
	public void addSignBills(Map<String, List<SignBill>> map);

	/**
	 * 
	 * 修改签收件
	 *
	 * @param signBill 签收件
	 */
	public void updateSignBill(@Param("signBill") SignBill signBill);

	/**
	 * 
	 * 删除签收件
	 *
	 * @param signBillId 签收件编号
	 */
	public void deleteSignBill(@Param("signBillId") Integer signBillId);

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
	public List<String> findOrderNos(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos);

	/**
	 * 
	 * 批量保存签收
	 *
	 * @param signBills 签收数据
	 * @author infi.wang
	 */
	public void batchSaveSignbill(@Param("signBills") List<SignBill> signBills);

	/**
	 * 
	 * 查询已经取消的订单编号列表(签收表)
	 *
	 * @param tenantId 租户id
	 * @param orderNos 指定的订单编号作为查询条件
	 * @author infi.wang 2015-09-25
	 * @return 订单编号列表
	 */
	public List<String> findOrderNosByCanceled(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos);

	/**
	 * 根据订单号查询订单状态信息 nice 2015-11-16
	 * 
	 * @param tenantId 租户id
	 * @param orderNos 订单编号集合
	 */
	public List<OrderState> findStateScanBillByOrderNos(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos);

}

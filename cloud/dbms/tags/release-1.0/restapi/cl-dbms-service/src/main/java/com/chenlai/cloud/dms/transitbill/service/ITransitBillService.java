/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.transitbill.service;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.dms.transitbill.entity.TransitBill;

/**
 * 扫描数据Service
 *
 * @author lance.lin
 */
public interface ITransitBillService {

	/**
	 * 查找扫描记录
	 *
	 * @param bill 实体类
	 * @return List<TransitBill>
	 */
	public List<TransitBill> findBillScan(TransitBill bill);

	/**
	 *
	 * 保存扫描数据
	 *
	 * @param transitBills
	 */
	public void insertTransitBills(TransitBill transitBills);

	/**
	 * 
	 * 批量插入扫描数据
	 *
	 * @param transitBills
	 * @return true:数据插入成功，false：数据插入异常
	 */
	public boolean insertTransitBillForList(List<TransitBill> transitBills);

	/**
	 * 
	 * 收件监控，查看扫描件明细infi.wang2015-08-25
	 * 
	 * @param tenantId 租户客户
	 * @param customerCode 客户编号
	 * @param scanStartDate 扫描开始时间（查询条件）
	 * @param scanEndDate 扫描结束时间（查询条件 ）
	 * @return 扫描数据
	 */
	public List<TransitBill> findTransitBillDetail(Integer tenantId, String customerCode, Date scanStartDate, Date scanEndDate);

	/**
	 * 
	 * 收件监控，查看扫描件明细，只存在于扫描表，没有订单与其对应infi.wang2015-08-25
	 * 
	 * @param tenantId 租户id
	 * @param senderCustomerId 寄件客户id
	 * @param customerCode 客户编号
	 * @param scanStartDate 扫描开始时间（查询条件）
	 * @param scanEndDate 扫描结束时间（查询条件 ）
	 * @param orderStartTime 订单开始时间（查询条件）
	 * @param orderEndTime 订单结束时间（查询条件）
	 * @return 扫描数据
	 */
	public List<TransitBill> findOnlyTransitBillDetail(Integer tenantId, Integer senderCustomerId, String customerCode, Date scanStartDate, Date scanEndDate, 
			Date orderStartTime,Date orderEndTime);

}

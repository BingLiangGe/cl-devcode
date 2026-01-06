/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.signbill;

import java.util.List;

/**
 *  签收Service
 * 
 * @auther swing.luo	
 */
public interface ISignBillService {

	
	/***
	 * 
	 * 批量签收订单
	 *
	 * @param signs
	 */
	public void saveSignBills(List<SignBill> signs);
	
	
	/**
	 * 查询签收订单
	 *
	 * @param status
	 * 			导出状态 0：未导出，1：导出异常，2： 导出重复
	 * 
	 * @return List<SignBill>
	 */
	public List<SignBill> getSignBillByStatus(int tenantId,int status);
	
	public List<SignBill> getSignBillByStatusForStatic(int tenantId,int status);
	
	public List<SignBill> getSignBillByStatusForException(int tenantId,int status);
	
	public List<SignBill> getSignBillByStatusForInsert(int tenantId,int status);
	
	public List<SignBill> getSignBillByBillCodeAndStatusAndTenantId(int tenantId,int status,String billcode);
	
	public List<SignBill> getSignBillErrorByBillCodeAndStatusAndTenantId(int tenantId,int status,String code);
	
	/**
	 * 更新导出状态
	 *
	 * @param billCode
	 * 			运单号
	 */
	public void updateSignBillStatus(int tenantId,String billCode,int status,String comments);
	/**
	 * 删除SigeBillErrorStatus表中的数据
	 * @author demo
	 */
	public void deleteSignBillErrorStatus(int tenantId,String billCode,int status,String comments);
	
	/**
	 * 插入SignBillHistory表
	 * @author demo
	 */
	public void insertSignBillHistoryStatus(SignBill signBill);
	
	public void insertAndDeleteSignBill(List<SignBill> signBills);
	public void deleteAndInsertSignBill(List<SignBill> signBills);
	
	/**
	 * 删除SignBillStatus数据
	 */
	public void deleteSignBillStatus(int tenantId,String billCode,int status,String comments);
	public void deleteSignBillStatusForError(int tenantId,String billCode,int status,String comments);
	/**
	 * 插入SignBillErrorStatus表
	 * @author demo
	 */
	public void insertSignBillErrorStatus(SignBill signBill);
	
	/**
	 * 
	 * 查询重复签收记录
	 *
	 * @return List<SignBill>
	 */
	public List<SignBill> getRepeatSignBill(int tenantId);
	
	/**
	 * 
	 * 批量插入.
	 *
	 * @param signBills
	 */
	public void signBillInsertBatch(List<SignBill> signBills);
	
//	/**
//	 * 根据tenantId和status查询用户信息
//	 */
//	public List<SignBill> findSignBillStatus(int tenantId,int status);
	
}


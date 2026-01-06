/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.signbill;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 *  签收Dao
 * 
 * @auther swing.luo	
 */
public interface ISignBillDao  extends IMybatisDao{

	/***
	 * 
	 * 保存签收订单
	 *
	 * @param signs
	 */
	public void saveSignBill(SignBill sign);
	
	/**
	 * 查询签收订单
	 *
	 * @param status
	 * 			导出状态 0：未导出，1：导出异常，2： 导出重复
	 * 
	 * @return List<SignBill>
	 */
	public List<SignBill> getSignBillByStatus(@Param("tenantId") int tenantId,@Param("status") int status);
	public List<SignBill> getSignBillByStatusForStatic(@Param("tenantId") int tenantId,@Param("status") int status);
	public List<SignBill> getSignBillByStatusForStaticForException(@Param("tenantId") int tenantId,@Param("status") int status);
	public List<SignBill> getSignBillByStatusForInsert(@Param("tenantId") int tenantId,@Param("status") int status);
	public List<SignBill> getSignBillByBillCodeAndStatusAndTenantId(@Param("tenantId")int tenantId,@Param("status")int status,@Param("billCode")String billcode);
	public List<SignBill> getSignBillErrorByBillCodeAndStatusAndTenantId(@Param("tenantId")int tenantId,@Param("status")int status,@Param("billCode")String billcode);
	/**
	 * 更新导出状态
	 *
	 * @param billCode
	 * 			运单号
	 * @param status
	 * 			导出状态
	 */
	public void updateSignBillStatus(@Param("tenantId") int tenantId,@Param("billCode") String billCode,
			@Param("status") int status,@Param("comments") String comments);
	/**
	 * 删除SigeBillErrorStatus表中的数据
	 */
	public void deleteSignBillErrorStatus(@Param("tenantId") int tenantId,@Param("billCode") String billCode,
			@Param("status") int status,@Param("comments") String comments);
	
	/**
	 * 插入SignBillHistory表
	 */
	public void insertSignBillHistoryStatus(SignBill signBill);
	
	/**
	 * 删除SignBillStatus数据
	 * @author demo
	 */
	public void deleteSignBillStatus(@Param("tenantId") int tenantId,@Param("billCode") String billCode);
	public void deleteSignBillStatusForError(@Param("tenantId") int tenantId,@Param("billCode") String billCode);
	
	/**
	 * 插入SignBillErrorHistory表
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
	 * 批量插入
	 *
	 * @param signBills
	 */
	public void signBillInsertBatch(List<SignBill> signBills);
	
//	/**
//	 * 根据tenantId和status查询用户信息
//	 */
//	public List<SignBill> findSignBillStatus(int tenantId, int status);
	
	
}


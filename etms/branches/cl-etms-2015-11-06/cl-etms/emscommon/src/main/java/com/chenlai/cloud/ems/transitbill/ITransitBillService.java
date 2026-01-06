/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.transitbill;

import java.util.List;

import com.chenlai.cloud.ems.signbill.SignBill;

/**
 * 扫描表接口服务
 * 
 * @auther infi.wang
 */
public interface ITransitBillService {
	/**
	 * 批量添加扫描单数据
	 * 
	 * @param signbill
	 *            扫描单集合对象
	 * 
	 */
	public void saveTransitBill(List<TransitBill> transitBills);

	/**
	 * 查询扫描记录
	 *
	 * @param status
	 * 			导入状态
	 * 
	 * @return List<TransitBill>
	 */
	public List<TransitBill> getTransitBillByStatus(int tenantId,int status);
	
	public List<TransitBill> getTransitBillByStatusForStatic(int tenantId,int status);
	
	public List<TransitBill> getTransitBillByStatusForException(int tenantId,int status);
	
	public List<TransitBill> getRepeatTransitBill(int tenantId);
	
	public List<TransitBill> getTransitBillByStatusForInsert(int tenantId,int status);
	
	public List<TransitBill> getTransitBillByBillCodeAndStatusAndTenantId(int tenantId,int status,String billcode);
	
	public List<TransitBill> getTransitBillErrorByBillCodeAndStatusAndTenantId(int tenantId,int status,String billcode);
	/**
	 * 插入TransitBillHistory表
	 * @author demo
	 */
	public void insertTransitBillHistoryStatus(TransitBill transitBill);

	/**
	 * 删除SignBillStatus数据
	 */
	public void deleteTransitBillStatus(int tenantId,String billCode,int status,String comments);
	public void deleteTransitBillStatusForError(int tenantId,String billCode,int status,String comments);
	
	/**
	 * 插入SignBillErrorStatus表
	 * @author demo
	 */
	public void insertTransitBillErrorStatus(TransitBill transitBill);
	
	/**
	 * 
	 * 更新扫描状态
	 *
	 * @param billCode
	 * 			运单编号
	 * @param comments
	 * 			错误或成功信息
	 * @param status
	 * 			状态
	 */
	public void updateTransitBillStatus(int tenantId,String billCode,int status,String comments);
	/**
	 * 删除TransitBillErrorStatus表中的数据
	 */
	public void deleteTransitBillErrorStatus(int tenantId,String billCode,int status,String comments);
	
	public void insertAndDeleteTransitBill(List<TransitBill> transitBills);
	public void deleteAndInsertTransitBill(List<TransitBill> transitBills);
}

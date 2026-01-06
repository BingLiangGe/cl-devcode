/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.transitbill;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 扫描mapper
 * 
 * @auther infi.wang
 */
public interface ITransitBillDao extends IMybatisDao {

	/***
	 * 
	 * 保存签收单
	 *
	 * @param signs
	 */
	public void saveTransitBill(TransitBill transitBill);

	/**
	 * 
	 * 批量插入.
	 *
	 * @param transitBills
	 */
	public void transitInsertBatch(@Param("list") List<TransitBill> transitBills);

	/**
	 * 查询扫描记录
	 *
	 * @param status 导入状态
	 * 
	 * @return List<TransitBill>
	 */
	public List<TransitBill> getTransitBillByStatus(@Param("tenantId") int tenantId, @Param("status") int status);

	public List<TransitBill> getTransitBillByStatusForStatic(@Param("tenantId") int tenantId, @Param("status") int status);

	public List<TransitBill> getTransitBillByStatusForStaticForException(@Param("tenantId") int tenantId, @Param("status") int status);

	public List<TransitBill> getRepeatTransitBill(@Param("tenantId") int tenantId);

	public List<TransitBill> getTransitBillByStatusForInsert(@Param("tenantId") int tenantId, @Param("status") int status);

	public List<TransitBill> getTransitBillByBillCodeAndStatusAndTenantId(@Param("tenantId") int tenantId, @Param("status") int status,
			@Param("billCode") String billcode);

	public List<TransitBill> getTransitBillErrorByBillCodeAndStatusAndTenantId(@Param("tenantId") int tenantId, @Param("status") int status,
			@Param("billCode") String billcode);

	/**
	 * 插入TransitBillHistory表
	 */
	public void insertTransitBillHistoryStatus(TransitBill transitBill);

	/**
	 * 删除TransitBillStatus数据
	 * 
	 * @author demo
	 */
	public void deleteTransitBillStatus(@Param("tenantId") int tenantId, @Param("billCode") String billCode);

	public void deleteTransitBillStatusForError(@Param("tenantId") int tenantId, @Param("billCode") String billCode);

	/**
	 * 插入SignBillErrorHistory表
	 * 
	 * @author demo
	 */
	public void insertTransitBillErrorStatus(TransitBill transitBill);

	/**
	 * 
	 * 更新扫描状态
	 *
	 * @param billCode
	 * @param comments
	 * @param status
	 */
	public void updateTransitBillStatus(@Param("tenantId") int tenantId, @Param("billCode") String billCode, @Param("status") int status,
			@Param("comments") String comments);

	/**
	 * 删除TransitBillErrorStatus表中的数据
	 *
	 */
	public void deleteTransitBillErrorStatus(@Param("tenantId") int tenantId, @Param("billCode") String billCode, @Param("status") int status,
			@Param("comments") String comments);

	/**
	 * 
	 * 删除transitbill_history表中数据
	 *
	 */
	public void delTransitBillHistory();
}

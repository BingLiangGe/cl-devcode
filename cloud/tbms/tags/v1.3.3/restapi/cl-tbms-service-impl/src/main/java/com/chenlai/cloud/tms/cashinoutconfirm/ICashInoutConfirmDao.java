/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.cashinoutconfirm;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 网点现金收支确认表Dao接口
 *
 * @author Lance.Lin
 */
public interface ICashInoutConfirmDao extends ITbmsMarker {

	/**
	 * 现金收支的数据添加
	 *
	 * @param cashInoutConfirm 传入对象参数
	 */
	public Integer insertCashInOutConfirm(CashInoutConfirm cashInoutConfirm) throws SQLException;

	/**
	 * 现金收支的数据编辑
	 *
	 * @param cashInoutConfirm 传入对象参数
	 */
	public Integer updateCashInOutConfirm(CashInoutConfirm cashInoutConfirm) throws SQLException;

	/**
	 * 现金收支的数据查询
	 *
	 * @param cashInoutConfirm 查询条件
	 * @return
	 * @throws SQLException
	 */
	public List<CashInoutConfirm> findCashInOutConfirm(CashInoutConfirm cashInoutConfirm) throws SQLException;

	/**
	 * 根据ID查询网点费用登记记录
	 *
	 * @param confirmId 记录ID
	 * @return
	 * @throws SQLException
	 */
	public CashInoutConfirm findCashInOutConfirmById(Integer confirmId) throws SQLException;

	/**
	 * 根据确认类型与单号判断数据是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param confirmType 确认类型
	 * @param billNo 运单号
	 * @return
	 * @throws SQLException
	 */
	public Integer findCashInoutCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "confirmType") Integer confirmType,
			@Param(value = "billNo") String billNo) throws SQLException;

	/**
	 * 接货现金支出查询 全部
	 *
	 * @param
	 */
	public List<IDynamicEntity> findExpendDelivery(@Param("branchCode") String branchCode, @Param("tenantId") Integer tenantId,
			@Param("startReceiveTime") Date startReceiveTime, @Param("endReceiveerTime") Date endReceiveerTime);

	/**
	 * 现金支出查询 已确认
	 *
	 * @param branchCode
	 * @param tenantId
	 * @param startReceiveTime
	 * @param endReceiveerTime
	 */
	public List<IDynamicEntity> findExpendDeliverySure(@Param("confirmType") int confirmtype, @Param("branchCode") String branchCode,
			@Param("tenantId") Integer tenantId);

	/**
	 * 查找财务中心
	 *
	 * @param branchCode
	 * @param tenantId return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findsettlementcenter(@Param("branchCode") String branchCode, @Param("tenantId") Integer tenantId);

	/**
	 * 配载现金支出查询 全部
	 *
	 * @param branchCode
	 * @param tenantId
	 * @param startReceiveTime
	 * @param endReceiveerTime return
	 */
	public List<IDynamicEntity> findexpendstowage(@Param("branchCode") String branchCode, @Param("tenantId") Integer tenantId,
			@Param("startReceiveTime") Date startReceiveTime, @Param("endReceiveerTime") Date endReceiveerTime);

	/**
	 * 送货现金支出查询 全部
	 *
	 * @param branchCode
	 * @param tenantId
	 * @param startReceiveTime
	 * @param endReceiveerTime
	 *
	 */
	public List<IDynamicEntity> finddelivery(@Param("branchCode") String branchCode, @Param("tenantId") Integer tenantId,
			@Param("startReceiveTime") Date startReceiveTime, @Param("endReceiveerTime") Date endReceiveerTime);

	/**
	 * 接货现金支出费用明细
	 *
	 * @param tenantId
	 * @param outBillNo
	 */
	public List<IDynamicEntity> finddispatchfee(@Param("tenantId") Integer tenantId, @Param("outBillNo") String outBillNo);

	/**
	 * 配载现金支出费用明细
	 *
	 * @param tenantId
	 * @param outBillNo
	 */
	public List<IDynamicEntity> findstowagefee(@Param("tenantId") Integer tenantId, @Param("outBillNo") String outBillNo);

	/**
	 * 送货现金支出费用明细
	 *
	 * @param tenantId
	 * @param outBillNo
	 */
	public List<IDynamicEntity> finddeliveryfee(@Param("tenantId") Integer tenantId, @Param("outBillNo") String outBillNo);

	/**
	 * 查询---根据编号 查询 是否已确认
	 *
	 * @param confirmType
	 *
	 * @param tenantId
	 * @param outBillNo
	 */
	public List<IDynamicEntity> findDeliveryNo(@Param("deliveryNo") String deliveryNo, @Param("confirmType") Integer confirmType,
			@Param("branchCode") String branchCode, @Param("tenantId") Integer tenantId);

}

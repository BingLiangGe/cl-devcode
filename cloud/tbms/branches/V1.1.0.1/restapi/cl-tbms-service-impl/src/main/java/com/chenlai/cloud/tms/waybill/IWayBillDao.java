/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 运单信息Dao
 *
 * @author Lance.Lin
 */
public interface IWayBillDao extends ITbmsMarker {
	/**
	 * 运单信息查询
	 *
	 * @param waybill 对象参数的传入
	 * @return List<WayBill> 返回一个集合
	 */
	public List<WayBill> findWayBill(WayBill waybill);

	/**
	 * 运单信息查询，branchCod字段不是必须的
	 *
	 * @param waybill 对象参数的传入
	 * @return List<WayBill> 返回一个集合
	 */
	public List<WayBill> findWayBillWithBranchCode(WayBill waybill);

	/**
	 * 根据租户ID查询未提货的运单列表，包含了货物名称
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @param branchCode 操作网点编码
	 * @return 运单列表
	 */
	public List<WayBill> findWayBillByDispatchNo(@Param("tenantId") Integer tenantId, @Param("dispatchNo") String dispatchNo,
			@Param("branchCode") String branchCode) throws SQLException;

	/**
	 * 更改运单状态
	 *
	 * @param tenantId - 租户ID
	 * @param wayBillNo - 运单编号
	 * @param state - 运单状态：10-已入库，20-运输中，30-短驳中，40-配送中，50-已签收
	 */
	public void updateWayBillState(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("wayBillNo") String wayBillNo,
			@Param("state") Integer state);

	/**
	 * 更改运单提货状态
	 *
	 * @param tenantId - 租户ID
	 * @param wayBillNo - 运单编号
	 * @param pickupState - 提货状态： 0—未接货； 1—已接货； 9—无需接货
	 */
	public void updateWayBillPickupState(@Param("tenantId") Integer tenantId, @Param("wayBillNo") String wayBillNo,
			@Param("pickupState") Integer pickupState);

	/**
	 * 根据租户ID与运单编号查询运单明细，包含了货物名称
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单编号
	 * @return 运单列表
	 */
	public List<WayBill> findWayBillByWayBillNo(@Param("tenantId") Integer tenantId, @Param("wayBillNo") String wayBillNo) throws SQLException;

	/**
	 * 根据用户ID删除用户运单项目信息设置
	 *
	 * @param UserID
	 * @param
	 * @return
	 * @return
	 */
	public int updateWayBillSet(Map<String, Object> params);

	/**
	 * 保存用户运单项目信息设置
	 *
	 * @param params
	 * @param
	 * @return
	 * @return
	 */
	public void saveWayBillSet(Map<String, Object> params);

	/**
	 * 查找已保存用户运单项目信息设置
	 *
	 * @param params
	 * @param
	 * @return
	 * @return
	 */
	public List<IDynamicEntity> findWayBillSet(@Param("tenantId") int tenantId, @Param("userId") String userId);

	/**
	 * 查找属性字段
	 *
	 * @param params
	 * @param
	 * @return
	 * @return
	 */

	public List<IDynamicEntity> findBizConfig(@Param("tenantId") Integer tenantId, @Param("businessType") int businessType,
			@Param("boCode") String boCode);

	/**
	 * 查询运单集合
	 *
	 * @param tenantId 租户id
	 * @param waybillNos 运单号的list
	 * @return
	 */
	public List<IDynamicEntity> findWayBills(@Param("tenantId") Integer tenantId, @Param("waybillNos") List<String> waybillNos);

	/**
	 * 更新运单的寄付金额审核状态与到付金额 审核状态
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单号
	 * @param prepaidAuditState 寄付金额审核状态
	 * @param collectAuditState 到付金额 审核状态
	 */
	public void updateWayBillCashState(@Param("tenantId") Integer tenantId, @Param("wayBillNo") String wayBillNo,
			@Param("prepaidAuditState") Integer prepaidAuditState, @Param("collectAuditState") Integer collectAuditState) throws SQLException;

	/**
	 * 根据租户ID与运单号对TroubleCount进行减1
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单号
	 * @throws SQLException
	 */
	public void updateTroubleCountReduce(@Param("tenantId") Integer tenantId, @Param("wayBillNo") String wayBillNo) throws SQLException;

	/**
	 * 根据租户ID与运单号对TroubleCount进行加1
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单号
	 * @throws SQLException
	 */
	public void updateTroubleCountAdd(@Param("tenantId") Integer tenantId, @Param("wayBillNo") String wayBillNo) throws SQLException;

	/**
	 * 根据租户ID与运单号将troublecount更新为0
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单号
	 * @throws SQLException
	 */
	public void updateTroubleCountZero(@Param("tenantId") Integer tenantId, @Param("wayBillNo") String wayBillNo,
			@Param("troubleCount") Integer troubleCount);

	/**
	 * 修改运单的代收货款金额
	 *
	 * @param tenantId ：租户ID
	 * @param wayBillNo ：运单号
	 * @param goodsPayment ：代收货款金额
	 */
	public void updateGoodsPayment(@Param("tenantId") Integer tenantId, @Param("wayBillNo") String wayBillNo,
			@Param("goodsPayment") Double goodsPayment);
}

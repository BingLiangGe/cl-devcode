/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 问题件登记Dao接口
 *
 * @author Lance.Lin
 */
public interface ITroublePackageDao extends ITbmsMarker {
	/**
	 * 问题件登记查询
	 *
	 * @param troublePackage 对象参数的传入
	 * @return List<TroublePackage> 返回一个集合
	 */
	public List<TroublePackage> findTroublePackage(TroublePackage troublePackage) throws SQLException;

	/**
	 * 根据租户ID及问题件ID删除
	 *
	 * @param tenantId 租户ID
	 * @param troublePackageId 问题件ID
	 */
	public void delete(@Param(value = "tenantId") Integer tenantId, @Param(value = "troublePackageId") Integer troublePackageId) throws SQLException;

	/**
	 * 添加问题件登记信息
	 *
	 * @param troublePackage 对象参数的传入
	 * @throws SQLException
	 */
	public void insert(TroublePackage troublePackage) throws SQLException;

	/**
	 * 根据租户ID和运单号判断运单列表的运单号是否唯一
	 *
	 * @param tenantId
	 * @param wayBillNo
	 * @return
	 * @throws SQLException
	 */
	public Integer findWayBillCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "wayBillNo") String wayBillNo) throws SQLException;

	/**
	 * 更新问题件登记列表
	 *
	 * @param troublePackage 传入的对象参数
	 * @throws SQLException
	 */
	public void update(TroublePackage troublePackage) throws SQLException;
}

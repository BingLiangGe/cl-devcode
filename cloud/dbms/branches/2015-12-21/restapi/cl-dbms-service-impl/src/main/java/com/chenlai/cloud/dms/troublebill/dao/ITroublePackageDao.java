/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.troublebill.dao;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.expresstrack.entity.OrderState;
import com.chenlai.cloud.dms.troublebill.entity.TroublePackage;

/**
 * 问题件登记Dao接口
 *
 * @author Lance.Lin
 */
public interface ITroublePackageDao extends IDbmsMarker {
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
	 * 更新问题件登记列表
	 *
	 * @param troublePackage 传入的对象参数
	 * @throws SQLException
	 */
	public void update(TroublePackage troublePackage) throws SQLException;

	/**
	 * 
	 * 根据ID查找问题记录
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月19日-上午11:30:07
	 * @param tenantId 租户ID
	 * @param troublePackageId 问题件ID
	 * @throws SQLException
	 * @return TroublePackage
	 * @exception
	 */
	public TroublePackage findTroublePackageById(@Param(value = "tenantId") Integer tenantId,
			@Param(value = "troublePackageId") Integer troublePackageId) throws SQLException;

	/**
	 * 根据订单号查询订单状态信息 nice 2015-11-16
	 * 
	 * @param tenantId 租户id
	 * @param orderNos 订单编号集合
	 */
	public List<OrderState> findStateTroubleByOrderNos(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos);
}

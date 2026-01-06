/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.troublebill.dao;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.troublebill.entity.TroublePackageReply;

/**
 * 问题件回复Dao接口
 *
 * @author Lance.Lin
 */
public interface ITroublePackageReplyDao extends IDbmsMarker {
	/**
	 * 根据问题件ID查询问题件回复
	 *
	 * @param troublePackageReply 对象参数的传入
	 * @return List<TroublePackageReply> 返回一个集合
	 */
	public List<TroublePackageReply> findTroublePackageReply(TroublePackageReply troublePackageReply) throws SQLException;

	/**
	 * 根据租户ID及运单号删除
	 *
	 * @param tenantId 租户ID
	 * @param troublePackageId 问题件ID
	 */
	public void delete(@Param(value = "tenantId") Integer tenantId, @Param(value = "troublePackageId") Integer troublePackageId) throws SQLException;

	/**
	 * 添加回复
	 *
	 * @param troublePackageReply 对象参数的传入
	 * @throws SQLException
	 */
	public void insert(TroublePackageReply troublePackageReply) throws SQLException;
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.bulletin;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;

/**
 * 公告DAO
 *
 * @author summer.wu
 */
public interface IBulletinDao extends IPaasMarker {

	/**
	 * 模糊查询接收的公告
	 *
	 * @param tenantId 租户ID
	 * @param bulletinName 公告名称
	 * @param queryTimeStart 查询开始时间
	 * @param queryTimeEnd 查询结束时间
	 * @param receiveBranchCodes 接收网点集合
	 * @return List<Bulletin> 返回一个公告集合
	 */
	public List<Bulletin> findBulletinByParameters(@Param("tenantId") Integer tenantId, @Param("bulletinName") String bulletinName,
			@Param("queryTimeStart") Date queryTimeStart, @Param("queryTimeEnd") Date queryTimeEnd,
			@Param("receiveBranchCode") String receiveBranchCode);

	/**
	 * 模糊查询发布的公告
	 *
	 * @param tenantId 租户ID
	 * @param bulletinName 公告名称
	 * @param queryTimeStart 查询开始时间
	 * @param queryTimeEnd 查询结束时间
	 * @param receiveBranchCode 接收网点
	 * @param publishBranchCode 发布网点
	 * @return List<Bulletin> 返回一个公告集合
	 */
	public List<Bulletin> findPublishBulletinByParameters(@Param("tenantId") Integer tenantId, @Param("bulletinName") String bulletinName,
			@Param("queryTimeStart") Date queryTimeStart, @Param("queryTimeEnd") Date queryTimeEnd,
			@Param("receiveBranchCode") String receiveBranchCode, @Param("publishBranchCode") String publishBranchCode);

	/**
	 * 查询一周内的公告
	 *
	 * @param bulletin -公告对象
	 * @return List<Bulletin> 返回一个公告集合
	 */
	public List<Bulletin> queryWeekBulletin(Bulletin bulletin);

	/**
	 * 删除公告
	 *
	 * @param bulletin 公告对象
	 */
	public void deleteBulletinById(Bulletin bulletin);

	/**
	 * 添加公告
	 *
	 * @param bulletin 公告对象作为参数
	 */
	public void insertBulletin(Bulletin bulletin);

	/**
	 * 更改公告阅读状态
	 *
	 * @param bulletin
	 */
	public void updateBulletinState(Bulletin bulletin);
}

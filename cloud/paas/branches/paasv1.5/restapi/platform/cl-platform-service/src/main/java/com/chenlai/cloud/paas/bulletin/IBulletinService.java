/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bulletin;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;

/**
 * 公告服务接口
 *
 * @author summer.wu
 */
public interface IBulletinService {

	/**
	 * 模糊查询公告
	 *
	 * @param tenantId 租户ID
	 * @param bulletinName 公告名称
	 * @param queryTimeStart 查询开始时间
	 * @param queryTimeEnd 查询结束时间
	 * @param receiveBranchCodes 接收网点集合
	 * @return List<Bulletin> 返回一个公告集合
	 */
	public List<Bulletin> findBulletinByParameters(Integer tenantId, String bulletinName, Date queryTimeStart, Date queryTimeEnd,
			String receiveBranchCode);

	/**
	 * 模糊查询公告
	 *
	 * @param condition 查询参数
	 * @param tenantId 租户ID
	 * @param branchCode 网点编号
	 * @param type 查询类型
	 * @return List<Bulletin> 返回公告list
	 */
	public List<Bulletin> findBulletin(StaticExchangeEntity<Bulletin> condition, Integer tenantId, String branchCode, Integer type);

	/**
	 * 删除公告
	 *
	 * @param bulletin 公告对象
	 */
	public void deleteBulletinById(Bulletin bulletin);

	/**
	 * 添加公告
	 *
	 * @param insertRows 公告对象集合作为参数
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @param publishBranchCode 发布网点
	 */
	public void insertBulletin(List<Bulletin> insertRows, Integer tenantId, Integer userId, String publishBranchCode);

	/**
	 * 查询一周内的公告
	 *
	 * @param bulletin -公告对象
	 * @return List<Bulletin> 返回一个公告集合
	 */
	public List<Bulletin> queryWeekBulletin(Bulletin bulletin);

	/**
	 * 更改公告阅读状态
	 *
	 * @param bulletin
	 */
	public void updateBulletinState(Bulletin bulletin);

}

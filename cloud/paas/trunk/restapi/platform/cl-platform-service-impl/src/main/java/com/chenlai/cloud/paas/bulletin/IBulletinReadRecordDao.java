/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bulletin;

import java.util.List;

import com.chenlai.cloud.paas.IPaasMarker;

/**
 * 公告阅读记录DAO
 *
 * @author summer.wu
 */
public interface IBulletinReadRecordDao extends IPaasMarker {

	/**
	 * 添加公告阅读记录
	 *
	 * @param bulletinReadRecord 公告阅读记录对象作为参数
	 */
	public void insertBulletinReadRecord(BulletinReadRecord bulletinReadRecord);

	/**
	 * 删除公告阅读记录
	 *
	 * @param bulletinReadRecordId 公告阅读记录ID作为参数
	 */
	public void deleteBulletinReadRecordById(Integer bulletinReadRecordId);

	/**
	 * 查询公告阅读记录By bulletinId
	 *
	 * @param bulletinId INT参数传入
	 * @return List<BulletinReadRecord> 返回一个集合
	 */
	public List<BulletinReadRecord> findBrrByBulletinId(Integer bulletinId);

}

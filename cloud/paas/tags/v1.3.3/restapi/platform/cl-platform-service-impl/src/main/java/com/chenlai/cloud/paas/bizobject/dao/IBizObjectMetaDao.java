/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;

/**
 * Meta表单DAO接口
 *
 * @auther Terry.Zhong
 */
public interface IBizObjectMetaDao extends IPaasMarker {
	/**
	 * 添加Meta表单数据
	 *
	 * @param bizObjectMeta
	 * @return 返回受影响的行数
	 */
	public Integer insertBizObjectMeta(BizObjectMeta bizObjectMeta);

	/**
	 * 更新Meta表单数据
	 *
	 * @param bizObjectMeta
	 * @return 返回受影响的行数
	 */
	public Integer updateBizObjectMeta(BizObjectMeta bizObjectMeta);

	/**
	 * 根据租户ID、业务对象编码判断组合主键是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return 返回统计的行数
	 */
	public Integer findBizObjectMetaCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode);

	/**
	 * 根据租户ID、业务对象编码删除记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return 返回受影响的行数
	 */
	public Integer deleteBizObjectMeta(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode);

	/**
	 * 根据租户ID、业务对象编码查询记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return 返回实体对象
	 */
	public BizObjectMeta findBizObjectMetaByKey(@Param(value = "tenantId") Integer tenantId, @Param(value = "boCode") String boCode);

	/**
	 *
	 * 查询Meta表单结果集.
	 *
	 * @param bizObjectMeta
	 * @return 返回实体对象列表
	 */
	public List<BizObjectMeta> findBizObjectMeta(BizObjectMeta bizObjectMeta);
}

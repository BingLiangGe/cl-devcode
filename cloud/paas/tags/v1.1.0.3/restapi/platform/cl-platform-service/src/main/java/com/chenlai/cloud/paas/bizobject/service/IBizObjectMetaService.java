/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.service;

import java.util.List;

import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;

/**
 * Meta表单Service接口
 *
 * @auther Terry.Zhong
 */
public interface IBizObjectMetaService {

	/**
	 *
	 * 将表单数据更新回数据库中
	 *
	 * @param list 列表数据，包括新增、修改及删除的数据
	 */
	boolean save(List<BizObjectMeta> list);

	/**
	 *
	 * 添加Meta表单数据.
	 *
	 * @param bizObjectMeta
	 */
	boolean insert(BizObjectMeta bizObjectMeta);

	/**
	 *
	 * 更新Meta表单数据.
	 *
	 * @param bizObjectMeta
	 */
	boolean update(BizObjectMeta bizObjectMeta);

	/**
	 * 根据租户ID、业务对象编码判断组合主键是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return false：主键不重复 true：主键重复
	 */
	boolean exists(Integer tenantId, String boCode);

	/**
	 * 根据租户ID、业务对象编码删除记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return false：删除失败 true：删除成功
	 */
	boolean delete(Integer tenantId, String boCode);

	/**
	 * 根据租户ID、业务对象编码查询记录
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return
	 */
	BizObjectMeta find(Integer tenantId, String boCode);

	/**
	 *
	 * 查询Meta表单结果集.
	 *
	 * @param bizObjectMeta
	 * @return
	 */
	List<BizObjectMeta> find(BizObjectMeta bizObjectMeta);
}

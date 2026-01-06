/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods.packagetype.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.wms.goods.packagetype.entity.PackageType;

/**
 * 包装类型服务接口
 * 
 * @author gavinzhou
 */
public interface IPackageTypeService {
	/**
	 * 
	 * 获取最小的包装单位
	 * 
	 * @param packageType
	 * @return
	 * @author gavinzhou
	 */
	public PackageType getMinByPackageTypeId(PackageType packageType);

	/**
	 * 
	 * 根据packageTypeId获取包装类型
	 *
	 * @param tenantId 租户id
	 * @param packageTypeId 包装类型id
	 * @return
	 */
	public PackageType findByPackageTypeId(Integer tenantId, Integer packageTypeId);

	/**
	 * 
	 * 查询该租户下的所有包装类型数据
	 *
	 * @param tenantId 租户ID
	 * @return 包装类型数据
	 */
	public List<PackageType> findAll(Integer tenantId);

	/**
	 * 
	 * 根据递归获取包装类型树结构
	 *
	 * @param tenantId 租户ID
	 * @param simpleCriteria 查询条件
	 * @return 包装类型树
	 */
	public List<PackageType> findTree(Integer tenantId, Map<String, Object> simpleCriteria);
}

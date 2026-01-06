package com.chenlai.cloud.wms.goods.packagetype.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.goods.packagetype.entity.PackageType;

public interface IPackageTypeDao extends IWbmsMarker {
	/**
	 * 
	 * 根据packageTypeId获取包装类型
	 *
	 * @param tenantId 租户id
	 * @param packageTypeId 包装类型ID
	 * @return
	 */
	public PackageType findByPackageTypeId(@Param("tenantId") Integer tenantId, @Param("packageTypeId") Integer packageTypeId);

	/**
	 * 
	 * 根据父级id查询包装类型
	 *
	 * @param tenantId 租户id
	 * @param parentId 父级id
	 * @return
	 */
	public List<PackageType> findByParentId(@Param("tenantId") Integer tenantId, @Param("parentId") Integer parentId);

	/**
	 * 
	 * 查询该租户下的所有包装类型数据
	 *
	 * @param tenantId 租户ID
	 * @return 包装类型数据
	 */
	public List<PackageType> findAll(Integer tenantId);
}
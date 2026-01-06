/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.warehouse.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseInfo;

/**
 * 库位Dao
 *
 * @author gavinzhou
 *
 */
public interface IWarehouseInfoDao extends IWbmsMarker {
	/**
	 * 删除库位
	 *
	 * @param warehousecode 仓库编号
	 * @return
	 */
	int deleteByWholeCodes(@Param("wholeCodes") List<String> wholeCodes, @Param("tenantId") Integer tenantId);

	/**
	 * 插入数据
	 *
	 * @param record
	 * @return
	 */
	int insert(WarehouseInfo record);

	/**
	 * 查询库位信息
	 *
	 * @param warehousecode仓库编号
	 * @return
	 */
	WarehouseInfo findByWholeCode(@Param("wholeCode") String wholeCode, @Param("tenantId") Integer tenantId);

	/**
	 * 修改库位
	 *
	 * @param record
	 * @return
	 */
	int updateByPrimaryKey(WarehouseInfo record);

	/**
	 *
	 * 查找子节点
	 *
	 * @param parentCode
	 * @return
	 */
	List<WarehouseInfo> getWarehouseByParentId(@Param("parentId") Integer parentId, @Param("tenantId") Integer tenantId,
			@Param("warehouseId") Integer warehouseId);

	/**
	 *
	 * 查询库位数据，根据编号排序
	 *
	 * @param tenantId 租户ID
	 * @return 库位数据集
	 */
	List<WarehouseInfo> findWarehouseOrderByCode(@Param("tenantId") Integer tenantId);

	/**
	 *
	 * 根据主键id查找
	 *
	 * @param warehouseId 主键id
	 * @param tenantId 租户id
	 * @return
	 */
	WarehouseInfo findById(@Param("warehouseId") Integer warehouseId, @Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 批量修改
	 *
	 * @param warehouseInfos
	 */
	public void batchUpdateWarehouse(@Param("warehouseInfos") List<WarehouseInfo> warehouseInfos);
}
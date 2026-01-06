/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.warehouse.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseInfo;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseType;

/**
 * 仓库库位管理接口类
 *
 * @author gavinzhou
 */
public interface IWarehouseService {
	/**
	 *
	 * 查找库位树
	 *
	 * @param tenantId 租户Id
	 * @return
	 */
	public List<WarehouseInfo> findWarehouseTree(UserSession user) throws SQLException;

	/**
	 *
	 * 查找库位类型树
	 *
	 * @param tenantId 租户Id
	 * @return
	 */
	public List<WarehouseType> findWareHouseTypeList(Integer tenantId) throws SQLException;

	/**
	 *
	 * 查询库位数据，根据编号排序
	 *
	 * @param user 用户信息
	 * @return 库位数据集
	 * @throws SQLException 异常排除
	 */
	public List<WarehouseInfo> findWarehouseOrderByCodeAll(UserSession user) throws SQLException;

	/**
	 *
	 * 查询指定库位号的库位树
	 *
	 * @param user 用户信息
	 * @param warehouseCodesByGoods 商品所在库位的库位号列表（warehousecode，精确到层）
	 *
	 * @return 库位树结构
	 * @throws SQLException 异常排除
	 */
	public List<WarehouseInfo> findWarehouseTreeByThisWarehouseCode(UserSession user, List<IDynamicEntity> warehouseCodesByGoods) throws SQLException;

	/**
	 *
	 * 保存
	 *
	 * @param warehouseInfos
	 * @return
	 * @throws SQLException
	 */
	public boolean saveWarehouse(WarehouseInfo warehouseInfo);

	/**
	 *
	 * 更新库位信息
	 *
	 * @param tenantId 租户id
	 * @param warehouseInfos 库位数据
	 * @return 是否修改成功
	 * @throws SQLException sql异常抛出
	 */
	public boolean updateWarehouse(List<WarehouseInfo> warehouseInfos);

	/**
	 *
	 * 删除
	 *
	 * @param tenantId 租户id
	 * @param warehouseCode 库位编码
	 * @return
	 * @throws SQLException
	 */
	public boolean deleteWarehouseByWholeCode(Integer tenantId, List<String> wholeCodes);

	/**
	 *
	 * 根据warehouseCode查询库位
	 *
	 * @param warehouseCode 库位编码
	 * @param tenantId 租户id
	 * @return
	 */
	public WarehouseInfo findWarehouseByWholeCode(String wholeCode, Integer tenantId);

	/**
	 *
	 * 查询指定节点的子节点
	 *
	 * @param warehouseId
	 * @param tenantId
	 * @param warehouseId 可选参数，过滤该库位节点
	 * @return
	 */
	public List<WarehouseInfo> findWarehouseByParentId(Integer parentId, Integer tenantId, Integer warehouseId);

	/**
	 *
	 * 根据主键Id查询库位数据
	 *
	 * @param warehouseId 主键id
	 * @param tenantId 租户id
	 * @return
	 */
	public WarehouseInfo findWarehouseByWarehouseId(Integer warehouseId, Integer tenantId);

	/**
	 *
	 * 获得库位树(商品所在库位的库位列表)
	 *
	 * @param user 用户信息
	 * @param simpleCriteria 查询条件
	 *
	 * @return 库位数据
	 * @throws SQLException sql异常抛出
	 */
	public List<WarehouseInfo> findWareHouseTreeByGoods(UserSession user, Map<String, Object> simpleCriteria) throws SQLException;

}

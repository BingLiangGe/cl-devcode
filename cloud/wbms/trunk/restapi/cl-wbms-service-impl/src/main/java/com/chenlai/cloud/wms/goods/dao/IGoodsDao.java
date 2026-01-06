/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.GoodsMain;
import com.chenlai.cloud.wms.goods.entity.GoodsType;

/**
 * 商品（货物）Dao
 *
 * @author swing.luo
 */
public interface IGoodsDao extends IWbmsMarker {
	/**
	 *
	 * 根据条件查询商品信息
	 *
	 * @param model
	 * @return
	 */
	public List<Goods> findList(Goods model);

	/**
	 *
	 * 根据商品多个id查询
	 *
	 * @param ids
	 * @param tenantId 租户id
	 * @return
	 */
	public List<Goods> findByIds(@Param("tenantId") Integer tenantId, @Param("ids") List<Integer> ids);

	/**
	 *
	 * 根据id查询商品
	 *
	 * @param id
	 * @param tenantId 租户id
	 * @return
	 */
	public Goods findById(@Param("tenantId") Integer tenantId, @Param("goodsId") Integer id);

	/**
	 *
	 * 根据商品goodCode查询
	 *
	 * @param goodCode
	 * @param tenantId 租户id
	 * @return
	 */
	public Goods findByCode(@Param("tenantId") Integer tenantId, @Param("goodCode") String goodCode);

	/**
	 *
	 * 新增货物
	 *
	 * @param goods
	 */
	public void insert(Goods goods);

	/**
	 *
	 * 修改货物
	 *
	 * @param goods
	 */
	public void update(Goods goods);

	/**
	 *
	 * 删除货物
	 *
	 * @param tenantId
	 * @param goodsId
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("goodsId") Integer goodsId);

	/**
	 *
	 * 根据根据货号查询商品
	 *
	 * @param barCode 品牌号
	 * @param customerId 客户ID
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @return
	 */
	public List<Goods> findByBarCode(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode, @Param("barCode") String barCode,
			@Param("customerId") Integer customerId);

	/**
	 * 查询商品列表 入库订单模块
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findGoodsList(Map<String, Object> params);

	/**
	 * 查询商品明细列表 入库库订单模块
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findGoodsDetailList(Map<String, Object> params);

	/**
	 * 查询货物列表 出库订单模块（牵涉到库存数量）
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findStockGoodsList(Map<String, Object> params);

	/**
	 * 查询商品明细列表 出库订单模块（牵涉到库存数量）
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findStockGoodsDetailList(Map<String, Object> params);

	/**
	 *
	 *
	 * 根据id查询货物类型
	 *
	 * @param tenantId 租户ID
	 * @param goodstypeId 货物类型主键id
	 * @return
	 */
	public GoodsType findGoodsTypeById(@Param("tenantId") Integer tenantId, @Param("goodstypeId") Integer goodstypeId);

	/**
	 * 查询商品列表 入库订单修改模块
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findGoodsListByOrderId(Map<String, Object> params);

	/**
	 * 查询商品明细列表 入库库订单修改模块
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findGoodsDetailListByOrderId(Map<String, Object> params);

	/**
	 * 查询商品列表 出库订单修改模块
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findStockGoodsListByOrderId(Map<String, Object> params);

	/**
	 * 查询商品明细列表 入库库订单修改模块
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findStockGoodsDetailListByOrderId(Map<String, Object> params);

	/**
	 * 
	 * 根据客户ID查询货物信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param customerId 客户ID
	 * @return
	 */
	public List<Goods> findByCustomerId(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId);

	/**
	 * 
	 * 根据客户ID与货号统计记录条数
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param customerId 客户ID
	 * @param barCode 货号
	 * @return
	 */
	public int findByBarCodeCount(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId, @Param("barCode") String barCode);

	/**
	 * 
	 * 根据客户ID与货物名称统计记录条数
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属仓库
	 * @param customerId 客户ID
	 * @param goodsName 货物名称
	 * @return
	 */
	public int findByGoodsNameCount(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("customerId") Integer customerId, @Param("goodsName") String goodsName);

	/**
	 * 
	 * 根据货号与货物ID统计记录条数（修改时所用）
	 *
	 * @param goods
	 * @return
	 */
	public int findByBarCodeAndGoodsId(GoodsMain goods);

	/**
	 * 
	 * 根据货物名称与货物ID统计记录条数（修改时所用）
	 *
	 * @param goods
	 * @return
	 */
	public int findByGoodsNameAndGoodsId(GoodsMain goods);

	/**
	 * 
	 * 根据货物货物ID统计记录条数（作用：被使用的货物不可做修改）
	 *
	 * @param tenantId 租户ID
	 * @param goodsId 货物ID
	 * @return
	 */
	public int findByGoodsIdCount(@Param("tenantId") Integer tenantId, @Param("goodsId") Integer goodsId);
}

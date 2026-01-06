/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.GoodsMain;
import com.chenlai.cloud.wms.goods.entity.GoodsType;

/**
 * 商品（货物）信息Service
 *
 * @author swing.luo
 */
public interface IGoodsService {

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
	 * @return
	 */
	public List<Goods> findByIds(Integer tenantId, List<Integer> ids);

	/**
	 * 
	 * 根据客户ID查询货物
	 *
	 * @param tenantId 租户ID
	 * @param customerId 客户ID
	 * @param branchCode 所属仓库
	 * @return
	 */
	public List<Goods> findByCustomerId(Integer tenantId, String branchCode, Integer customerId);

	/**
	 *
	 * 根据id查询商品
	 *
	 * @param id
	 * @return
	 */
	public Goods findById(Integer tenantId, Integer id);

	/**
	 *
	 * 根据商品编码查询商品详细信息
	 *
	 * @param goodCode
	 * @return
	 */
	public Goods findByCode(Integer tenantId, String goodCode);

	/**
	 *
	 * 保存货物信息
	 *
	 * @param tenantId
	 * @param boCode
	 * @param goodsList
	 */
	public void save(Integer tanantId, String boCode, List<Goods> goodsList);

	/**
	 *
	 * 根据货号查询商品
	 *
	 * @param barCode
	 * @return
	 */
	public List<Goods> findByBarCode(Integer tenantId, String branchCode, String barCode, Integer customerId);

	/**
	 *
	 * 查询商品信息 入库订单模块
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findGoodsList(Map<String, Object> params);

	/**
	 * 查询商品明细 入库订单模块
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
	 * 查询商品明细 出库订单模块（牵涉到库存数量）
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findStockGoodsDetailList(Map<String, Object> params);

	/**
	 *
	 * 根据id查询货物类型
	 *
	 * @param tenantId 租户id
	 * @param goodstypeId 货物类型ID
	 * @return
	 */
	public GoodsType findGoodsTypeById(Integer tenantId, Integer goodstypeId);

	/**
	 *
	 * 查询商品信息 入库订单修改模块
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findGoodsListByOrderId(Map<String, Object> params);

	/**
	 *
	 * 查询商品信息 出库订单修改模块
	 *
	 * @param params
	 * @return
	 */
	public List<DynamicEntity> findStockGoodsListByOrderId(Map<String, Object> params);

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
	public int findByBarCodeCount(Integer tenantId, String branchCode, Integer customerId, String barCode);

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
	public int findByGoodsNameCount(Integer tenantId, String branchCode, Integer customerId, String goodsName);

	/**
	 * 
	 * 根据货号与货物ID统计记录条数（修改时所用）
	 *
	 * @param goods
	 * @return
	 */
	public boolean findByBarCodeAndGoodsId(GoodsMain goods);

	/**
	 * 
	 * 根据货物名称与货物ID统计记录条数（修改时所用）
	 *
	 * @param goods
	 * @return
	 */
	public boolean findByGoodsNameAndGoodsId(GoodsMain goods);

	/**
	 * 
	 * 根据货物货物ID统计记录条数（作用：被使用的货物不可做修改）
	 *
	 * @param tenantId 租户ID
	 * @param goodsId 货物ID
	 * @return
	 */
	public boolean findByGoodsIdCount(Integer tenantId, Integer goodsId);
}

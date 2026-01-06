/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.goodsarrive;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 货物到达dao接口
 *
 * @author Henry.liu
 */
public interface IGoodsArriveDao extends ITbmsMarker {
	/**
	 *
	 * 插入一条货物到达记录
	 *
	 * @param goodsArrive 货物到达实体
	 */
	public void insertGoodsArrive(GoodsArriveDetail goodsArriveDetail);

	/**
	 *
	 * 查询运单到货明细
	 *
	 * @param goodsArriveDetail
	 * @return
	 */
	public List<GoodsArriveDetail> findGoodsArriveDetail(GoodsArriveDetail goodsArriveDetail);

	/**
	 * 查找到货信息
	 *
	 * @param goodsArriveDetail
	 * @return
	 */
	public List<GoodsArriveDetail> find(GoodsArriveDetail goodsArriveDetail);

	/**
	 * 查找追加到货信息
	 *
	 * @param goodsArriveDetail
	 * @return
	 */
	public List<GoodsArriveDetail> findAdditionalGoodsDetail(GoodsArriveDetail goodsArriveDetail);

	/**
	 * 更新已到件数
	 *
	 * @param goodsArriveDetail
	 */
	public void updateArrivalCount(GoodsArriveDetail goodsArriveDetail);

	/**
	 * 查找追加的到货信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属网点
	 * @return List<GoodsArriveDetail>
	 */
	public List<GoodsArriveDetail> findAdditionalGoods(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 * 根据配载单号验证是否做过到货确认
	 *
	 * @param tenantId
	 * @param stowageNo
	 * @return
	 */
	public int validateArriveByStowageNo(@Param("tenantId") Integer tenantId, @Param("stowageNo") String stowageNo);
}

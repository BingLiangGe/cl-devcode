/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.goodsarrive;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.SessionUser;

/**
 * 货物到达service接口
 *
 * @author Henry.liu
 */
public interface IGoodsArriveService {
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
	 *
	 * 货物到达确认
	 *
	 * @param goodsArriveDetails
	 * @param user 登录用户信息
	 */
	public void confirmGoodsArrive(List<GoodsArriveDetail> goodsArriveDetails, SessionUser user);

	/**
	 * 查找到货信息
	 *
	 * @param goodsArriveDetail
	 * @return
	 */
	public List<GoodsArriveDetail> find(GoodsArriveDetail goodsArriveDetail);

	/**
	 * 查找追加的到货信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 所属网点
	 * @return List<GoodsArriveDetail>
	 */
	public List<GoodsArriveDetail> findAdditionalGoods(Integer tenantId, String branchCode);
}

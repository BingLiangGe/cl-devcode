/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.goodsarrive;

import java.sql.SQLException;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;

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
	public void confirmGoodsArrive(List<GoodsArriveDetail> goodsArriveDetails, UserSession user);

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

	/**
	 * PDA数据导入
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param asChildBill
	 * @param truckNo
	 * @param scanType
	 * @return
	 * @throws SQLException
	 */
	public List<IDynamicEntity> getPdaData(Integer tenantId, String branchCode, Integer asChildBill, String truckNo, String scanType)
			throws SQLException;

	/**
	 * 根据配载单号验证是否做过到货确认
	 *
	 * @param tenantId
	 * @param stowageNo
	 * @return
	 */
	public boolean validateArriveByStowageNo(Integer tenantId, String stowageNo);
}

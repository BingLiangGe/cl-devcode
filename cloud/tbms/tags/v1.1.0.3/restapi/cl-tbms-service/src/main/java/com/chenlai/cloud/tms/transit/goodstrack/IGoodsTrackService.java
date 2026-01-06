/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.goodstrack;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 货物信息跟踪service接口
 *
 * @author wolf.lang
 */
public interface IGoodsTrackService {

	/**
	 * 查询货物跟踪信息
	 *
	 * @param vehicleNo 车牌号
	 * @param startTrackTime 跟踪开始时间
	 * @param endTrackTime 跟踪结束时间
	 * @param tenantId 租户id
	 * @return 查询到的数据list
	 */
	List<IDynamicEntity> findGoodsTrack(String vehicleNo, Date startTrackTime, Date endTrackTime, Integer tenantId);

	/**
	 * 更新跟踪记录
	 *
	 * @param tableDataList 需要更新的数据list
	 * @return
	 */
	boolean updateGoodsTrack(List<? extends IDynamicEntity> tableDataList);

	/**
	 * 查询车牌号
	 *
	 * @param tenantId 租户id
	 * @param branchCode 当前登录人的所在网点
	 * @return
	 */
	List<String> findVehicleno(Integer tenantId, String branchCode);

	/**
	 * 查询当前状态
	 *
	 * @param tenantId 租户id
	 * @param wayBillNosArr 运单号数组
	 * @return
	 */
	List<IDynamicEntity> findCurrentState(Integer tenantId, String[] wayBillNosArr);

	/**
	 * 查询状态详情
	 *
	 * @param tenantId 租户id
	 * @param waybillno 运单号数组
	 * @return
	 */
	List<IDynamicEntity> findStateDetail(Integer tenantId, String waybillno);

	/**
	 * 查询本网点财务中心
	 *
	 * @param tenantId 租户id
	 * @param branchCode
	 * @return
	 */
	List<IDynamicEntity> findvehicleNo(int confirmState, String branchCode, Integer tenantId);
}

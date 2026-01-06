/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.vehiclearrive;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;

/**
 *
 * 车辆到达确认service接口
 *
 * @author Henry.liu
 */

public interface IVehicleArriveService {
	/**
	 * 添加一条车辆到达确认记录
	 *
	 * @param vehicleArrive
	 */
	public void insertVehicleArrive(VehicleArriveDetail vehicleArriveDetail);

	/**
	 *
	 * 修改车辆到达状态
	 *
	 * @param vehicleArrive
	 */
	public void updateVehicleArrive(VehicleArriveDetail vehicleArriveDetail);

	/**
	 *
	 * 根据ID查询未到达车辆
	 *
	 * @param id
	 * @return
	 */
	public VehicleArriveDetail findById(Integer id, Integer tenantId);

	/**
	 *
	 * 车辆到达确认 更新状态和到达时间操作人
	 *
	 * @param vehicleArriveId 车辆到达实体ID
	 * @param arrivalTime 到达时间
	 * @param arrivalState 到达状态
	 * @param userName 操作人
	 */
	public void confirmVehicleArrive(Integer tenantId, Integer vehicleArriveId, Date arrivalTime, Integer arrivalState, String userName);

	/**
	 *
	 * 查询经过配载或事后配载的未到达车辆集合信息
	 *
	 * @param stowageJoin
	 * @return
	 */
	public List<VehicleArriveDetail> findVehicleArriveDetail(VehicleArriveDetail arriveDetail);

	/**
	 * 车辆到达预报查询
	 *
	 * @param params 携带页面传过来的参数的map
	 */
	public DynamicExchangeEntity findForecastVehicelArrival(Map<String, Object> params);

	/**
	 * 查询货物明细
	 *
	 * @param params 携带页面传过来的参数的map
	 */
	public DynamicExchangeEntity findWayBillGoods(Map<String, Object> params);

	/**
	 * 根据配载单号删除车辆到达信息
	 *
	 * @param tenantId
	 * @param stowageNo
	 */
	public void deleteByStowageNo(Integer tenantId, String stowageNo);

	/**
	 * 根据配载单号验证是否做过车辆到达
	 *
	 * @param tenantId
	 * @param stowageNo
	 * @return
	 */
	public boolean validateArriveByStowageNo(Integer tenantId, String stowageNo);
}

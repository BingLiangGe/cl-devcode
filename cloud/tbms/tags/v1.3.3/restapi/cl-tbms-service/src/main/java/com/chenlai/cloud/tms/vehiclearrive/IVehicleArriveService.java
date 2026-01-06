/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.vehiclearrive;

import java.util.Date;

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
	public void insertVehicleArrive(VehicleArrive vehicleArrive);

	/**
	 *
	 * 修改车辆到达状态
	 *
	 * @param vehicleArrive
	 */
	public void updateVehicleArrive(VehicleArrive vehicleArrive);

	/**
	 *
	 * 根据ID查询未到达车辆
	 *
	 * @param id
	 * @return
	 */
	public VehicleArrive findById(Integer id);

	/**
	 *
	 * 车辆到达确认 更新状态和到达时间操作人
	 *
	 * @param vehicleArriveId 车辆到达实体ID
	 * @param arrivalTime 到达时间
	 * @param arrivalState 到达状态
	 * @param userName 操作人
	 */
	public void confirmVehicleArrive(Integer vehicleArriveId, Date arrivalTime, Integer arrivalState, String userName);
}

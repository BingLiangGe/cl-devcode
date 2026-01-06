/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.vehiclearrive;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 车辆到达确认dao接口
 *
 * @author Henry.liu
 */
public interface IVehicleArriveDao extends ITbmsMarker {
	/**
	 * 新增一条车辆未到达认记录
	 *
	 * @param vehicleArrive
	 */
	public void insertVehicleArrive(VehicleArriveDetail arriveDetail);

	/**
	 *
	 * 修改车辆到达
	 *
	 * @param vehicleArrive
	 */
	public void updateVehicleArrive(VehicleArriveDetail arriveDetail);

	/**
	 *
	 * 根据ID查询未到达车辆
	 *
	 * @return
	 */
	public VehicleArriveDetail findById(@Param("vehicleArrivalId") Integer vehicleArrivalId, @Param("tenantId") Integer tenantId);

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
	List<IDynamicEntity> findForecastVehicelArrival(Map<String, Object> params);

	/**
	 * 查询货物明细
	 *
	 * @param params 携带页面传过来的参数的map
	 */
	public List<IDynamicEntity> findWayBillGoods(Map<String, Object> params);

	/**
	 * 根据配载单号删除车辆到达信息
	 *
	 * @param tenantId
	 * @param stowageNo
	 */
	public void deleteByStowageNo(@Param("tenantId") Integer tenantId, @Param("stowageNo") String stowageNo);

	/**
	 * 根据配载单号验证是否做过车辆到达
	 *
	 * @param tenantId
	 * @param stowageNo
	 * @return
	 */
	public int validateArriveByStowageNo(@Param("tenantId") Integer tenantId, @Param("stowageNo") String stowageNo);
}

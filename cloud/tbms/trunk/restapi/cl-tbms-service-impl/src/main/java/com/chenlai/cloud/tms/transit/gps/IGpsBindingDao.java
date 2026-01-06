/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.gps;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * GPS绑定设置dao接口
 *
 * @author Henry.liu
 */
public interface IGpsBindingDao extends ITbmsMarker {

	/**
	 * 添加GPS绑定设置
	 *
	 * @param tenant
	 */
	public boolean insert(GpsBinding gpsBinding);

	/**
	 * 更新GPS绑定设置
	 *
	 * @param tenant
	 * @return
	 */
	public boolean update(GpsBinding gpsBinding);

	/**
	 *
	 * 根据gps绑定ID删除记录
	 *
	 * @param gpsBindingId
	 * @return
	 */
	public boolean delete(Integer gpsBindingId);

	/**
	 *
	 * 查询gps绑定设置车辆
	 *
	 * @param gpsBinding
	 * @return
	 */
	public List<GpsBinding> findGpsBinding(GpsBinding gpsBinding);

	/**
	 *
	 * 根据车牌号查找车辆gps绑定
	 *
	 * @param tenantId 租户ID
	 * @param vehicleNo
	 * @return
	 */
	public GpsBinding findByVehicleNo(@Param(value = "tenantId") Integer tenantId, @Param(value = "vehicleNo") String vehicleNo);

	/**
	 * 保存车辆位置信息
	 *
	 * @param dataMap 携带记录数据的map
	 */
	public void saveVehiclePosition(Map<String, Object> dataMap);

	/**
	 *
	 * 判断GPS编号与车牌号是否同是存在
	 *
	 * @param tenantId 租户ID
	 * @param gpsNo gps编号
	 * @param vehicleNo 车牌号
	 * @return
	 */
	public GpsBinding judgeGpsNoAndVehicleNoIsExists(@Param(value = "tenantId") Integer tenantId, @Param(value = "gpsNo") String gpsNo,
			@Param(value = "vehicleNo") String vehicleNo);

	/**
	 *
	 * 判断jps编号是否已经存在
	 *
	 * @param tenantId 租户ID
	 * @param gpsNo gps编号
	 * @return
	 */
	public GpsBinding judgeGpsNoIsExists(@Param(value = "tenantId") Integer tenantId, @Param(value = "gpsNo") String gpsNo);

}

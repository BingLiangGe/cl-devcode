/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.gps;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * GPS绑定设置service接口
 *
 * @author Henry.liu
 */
public interface IGpsBindingService {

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
	List<GpsBinding> findGpsBinding(GpsBinding gpsBinding);

	/**
	 *
	 * 判断是否存在车辆绑定gps设置
	 *
	 * @param tenantId 租户ID
	 * @param vehicleNo
	 * @return
	 */
	public boolean isExist(Integer tenantId, String vehicleNo);

	/**
	 *
	 * 将表单数据更新回数据库中
	 *
	 * @param gpsBindings 列表数据，包括新增、修改及删除的数据
	 * @param userId 操作人
	 * @param tenantId 租户Id
	 */
	public boolean save(List<GpsBinding> gpsBindings, Integer userId, Integer tenantId);

	/**
	 * 保存车辆位置信息（手动录入）
	 *
	 * @param entity 包含表单中数据entity
	 * @param user 当前登录人
	 * @return
	 */
	public boolean saveVehiclePosition(DynamicEntity entity, UserSession user);

	/**
	 *
	 * 判断GpsNo是否已经绑定了车辆 (修改bug添加)
	 *
	 * @param tenantId 租户ID
	 * @param gpsNo gps编号
	 * @return
	 */
	public boolean judgetGpsNoIsExists(Integer tenantId, String gpsNo);

	/**
	 *
	 * 判断GpsNo跟车牌号是否同时存在(修改bug添加)
	 *
	 * @param tenantId 租户ID
	 * @param gpsNo gps编号
	 * @param vehicleNo 车牌号
	 * @return
	 */

	public boolean judgetGpsNoAndVehicleNoIsExists(Integer tenantId, String gpsNo, String vehicleNo);

}

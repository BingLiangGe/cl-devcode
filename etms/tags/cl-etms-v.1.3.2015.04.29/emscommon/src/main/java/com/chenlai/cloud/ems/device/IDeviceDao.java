/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.device;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 设备DAO
 * 
 * @auther piano.pi
 */
public interface IDeviceDao extends IMybatisDao {

	/**
	 * 
	 * 通过PDA查询条件查询分页结果集.
	 *
	 * @param deviceModel
	 * @return
	 */
	public List<Device> getDevicePageListByModel(DeviceModel deviceModel);

	/**
	 * 
	 * 通过PDA查询条件查询结果数量,与getDevicePageListByModel配合使用.
	 *
	 * @param deviceModel
	 * @return
	 */
	public Integer getDevicePageCountByModel(DeviceModel deviceModel);

	/**
	 * 
	 * 添加PDA信息.
	 *
	 * @param device
	 */
	public Integer addDevice(Device device);

	/**
	 * 
	 * 修改PDA信息
	 *
	 * @param device
	 */
	public void updateDevice(Device device);

	/**
	 * 
	 * 通过查询条件查询唯一PDA,并返回对象信息.
	 *
	 * @param tenantId
	 * @param deviceSerialNo
	 * @return
	 */
	public Device getUniqueDeviceByModel(@Param("tenantId") Integer tenantId, @Param("deviceSerialNo") Integer deviceSerialNo);

	/**
	 * 
	 * 通过条件删除PDA设备.
	 *
	 * @param device
	 */
	public void delDevice(Device device);

	/**
	 * 依据PDA串号查询PDA设备信息
	 *
	 * @param snNumber PDA串号
	 * @return PDA设备信息
	 */
	public Device getDeviceBySnNumber(String snNumber);

	/**
	 * 
	 * 查询PDA监控状态统计数据
	 *
	 * @param device 查询条件
	 * @return PDA监控统计数据
	 */
	public List<Device> getDeviceMonitorCountInfo(Device device);

	/**
	 * 
	 * 查询PDA监控状态统计明细数据
	 *
	 * @param device 查询条件
	 * @return PDA监控统计明细数据
	 */
	public List<Device> getDeviceMonitorDetailInfo(Device device);

	/**
	 * 
	 * 通过PDA查询条件查询
	 *
	 * @param deviceModel
	 * @return
	 */
	public List<Device> getDevicByNo(DeviceModel deviceModel);

	/**
	 * 
	 * 查询设备IMEI表.
	 *
	 * @param deviceSerialNo
	 * @param deviceNo
	 * @return
	 */
	public List<DeviceItem> getDeviceItemList(@Param("deviceSerialNo") Integer deviceSerialNo, @Param("deviceNo") String deviceNo);

	/**
	 * 
	 * 添加设备IMEI号.
	 *
	 * @param deviceSerialNo
	 * @param deviceNo
	 */
	public void addDeviceItem(@Param("deviceSerialNo") Integer deviceSerialNo, @Param("deviceNo") String deviceNo);

	/**
	 * 
	 * 删除设备IMEI号.
	 *
	 * @param deviceSerialNo
	 */
	public void deleteDeviceItem(@Param("deviceSerialNo") Integer deviceSerialNo);
}

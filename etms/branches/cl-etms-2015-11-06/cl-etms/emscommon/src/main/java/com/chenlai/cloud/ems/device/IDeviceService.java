/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.device;

import java.util.List;

/**
 *  设备PDA SERVICE	接口	
 * 
 * @auther piano.pi	
 */
public interface IDeviceService {

	/**
	 * 
	 * 添加PDA设备.
	 *
	 * @param device
	 * @return
	 */
	Integer addDevice(Device device);
	
	
	/**
	 * 
	 * 根据条件查询所有PDA设备.
	 *
	 * @param deviceModel
	 * @return
	 */
	public List<Device> findAllDevice(DeviceModel deviceModel);

	/**
	 * 
	 * 修改PDA信息.
	 *
	 * @param device
	 */
	void updateDevice(Device device);

	/**
	 * 
	 * 查询唯一PDA设备信息.
	 *
	 * @param tenantId
	 * @param deviceSerialNo
	 * @return
	 */
	Device findUniqueDevice(Integer tenantId,Integer deviceSerialNo);

	
	/**
	 * 依据PDA串号查询PDA设备信息
	 *
	 * @param snNumber
	 * 			PDA串号
	 * @return PDA设备信息
	 */
	public Device getDeviceBySnNumber(String snNumber);



	/**
	 * 
	 * jslet批量更新.
	 *
	 * @param list
	 */
	void saveOrUpdate(List<Device> list);
	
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
	 * 根据PDA编号查询PDA所属机构.
	 *
	 * @param deviceNo
	 * @return
	 */
	Integer findTenanatIdByDeviceNo(String deviceNo);

}


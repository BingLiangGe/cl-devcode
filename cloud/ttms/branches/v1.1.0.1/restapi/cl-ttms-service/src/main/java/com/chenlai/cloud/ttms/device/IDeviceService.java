/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.device;

import java.util.List;

import com.chenlai.cloud.tms.base.ITMSBaseService;

/**
 * PDA设备Service
 * 
 * @author Lance.Lin
 */
public interface IDeviceService extends ITMSBaseService {

	/**
	 * 设备列表的增、删、改
	 *
	 * @param deviceList 列表的增、删、改的数据参数
	 * @return
	 * @throws Exception
	 */
	public boolean save(List<Device> deviceList) throws Exception;

	/**
	 * 添加设备信息
	 *
	 * @param device 传入的对象参数
	 * @throws Exception
	 */
	public void insert(Device device) throws Exception;

	/**
	 * 查询设备列表信息
	 *
	 * @param device 传入的对象参数
	 * @return
	 * @throws Exception
	 */
	public List<Device> findDevice(Device device) throws Exception;

	/**
	 * 
	 * 修改设备信息
	 *
	 * @param device 传入的对象参数
	 */
	public void update(Device device);

	/**
	 * 
	 * 根据设备主键删除pda_deviceitem表相关信息.
	 *
	 * @param deviceSerialNo 设备号(主键)
	 */
	public void deleteDeviceItem(Integer deviceSerialNo);

	/**
	 * 判断设备编号是否唯 一
	 *
	 * @param tenantId 租户ID
	 * @param deviceSerialNo 设备编号
	 * @return
	 */
	public boolean exists(Integer tenantId, String deviceNo);

	/**
	 * 
	 * 根据设备号查询设备信息
	 *
	 * @param deviceNo
	 * @return
	 */
	public Device findByDeviceNo(String deviceNo);

	/**
	 * 
	 * 查询PDA监控状态统计数据
	 *
	 * @param device 查询条件
	 * @return PDA监控统计数据
	 */
	public List<Device> findDeviceMonitorCountInfo(Device device);

	/**
	 * 根据租户ID与PDA编号查询设备列表信息
	 *
	 * @param tenantId 租户ID
	 * @param deviceNo PDA编号
	 * @return
	 */
	public List<Device> findDeviceByDeviceNo(Integer tenantId, String deviceNo);

	/**
	 * 
	 * 添加设备IMEI号.
	 *
	 * @param deviceSerialNo 设备表主键
	 * @param deviceNo SN设备编号
	 */
	public void insertDeviceItem(Integer deviceSerialNo, String deviceNo);
}

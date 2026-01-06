/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.device;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.support.mybatis.IMybatisMarker;

/**
 * PDA设备Dao
 * 
 * @author Lance.Lin
 */
public interface IDeviceDao extends IMybatisMarker {

	/**
	 * 添加设备信息
	 *
	 * @param device 传入的对象参数
	 * @throws SQLException
	 */
	public void insert(Device device) throws SQLException;

	/**
	 * 查询设备列表信息
	 *
	 * @param device 传入的对象参数
	 * @throws SQLException
	 */
	public List<Device> findDevice(Device device) throws SQLException;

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
	public void deleteDeviceItem(@Param("deviceSerialNo") Integer deviceSerialNo);

	/**
	 * 判断设备编号是否唯 一
	 *
	 * @param tenantId 租户ID
	 * @param deviceNo 设备编号
	 * @return
	 */
	public Integer findDeviceCount(@Param(value = "tenantId") Integer tenantId, @Param(value = "deviceNo") String deviceNo);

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
	public List<Device> findDeviceByDeviceNo(@Param("tenantId") Integer tenantId, @Param("deviceNo") String deviceNo);

	/**
	 * 
	 * 添加设备IMEI号.
	 *
	 * @param deviceSerialNo 设备表主键
	 * @param deviceNo SN设备编号
	 */
	public void insertDeviceItem(@Param("deviceSerialNo") Integer deviceSerialNo, @Param("deviceNo") String deviceNo);
}

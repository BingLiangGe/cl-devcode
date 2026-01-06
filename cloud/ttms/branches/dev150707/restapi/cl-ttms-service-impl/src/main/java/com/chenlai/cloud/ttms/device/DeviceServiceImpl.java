/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.device;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * PDA设备实现类
 * 
 * @author Lance.Lin
 */
@Service("DeviceService")
public class DeviceServiceImpl implements IDeviceService {

	@Autowired
	private IDeviceDao deviceDao;

	@Override
	public String save(List<Device> deviceList) throws Exception {
		// 入库的数据
		if (deviceList == null || deviceList.size() == 0) {
			return "false";
		}

		// 拆分需要新增、更新及删除的数据
		List<Device> insertList = new ArrayList<Device>();
		List<Device> updateList = new ArrayList<Device>();
		List<Device> deleteList = new ArrayList<Device>();
		for (Device device : deviceList) {
			if (device.inserted()) {
				insertList.add(device);
			} else if (device.updated()) {
				updateList.add(device);
			} else if (device.deleted()) {
				deleteList.add(device);
			}
		}
		// 调用新增方法
		for (Device info : insertList) {
			if (!exists(info.getTenantId(), info.getDeviceNo())) {
				info.setIsDeviceManage(1); // 用来判断是否是设备管理操作的记录 1:代表是设备管理操作的记录 0:代表不是设备管理操作的记录
				insert(info);
				// 拆分PDA编号保存到pda_deviceitem表
				if (info.getDeviceNo() != null && !"".equals(info.getDeviceNo().trim())) {
					String[] deviceNos = info.getDeviceNo().split(",");
					List<Device> deviceNoList = findDeviceByDeviceNo(info.getTenantId(), info.getDeviceNo());
					for (String deviceNo : deviceNos) {
						for (Device device : deviceNoList) {
							this.insertDeviceItem(device.getDeviceSerialNo(), deviceNo);
						}
					}
				}
			} else {
				return "repeat";
			}
		}

		// 调用更新方法
		for (Device info : updateList) {
			update(info);
			// 拆分PDA编号保存到pda_deviceitem表
			if (info.getDeviceNo() != null && !"".equals(info.getDeviceNo().trim())) {
				String[] deviceNos = info.getDeviceNo().split(",");
				this.deleteDeviceItem(info.getDeviceSerialNo());
				for (String deviceNo : deviceNos) {
					this.insertDeviceItem(info.getDeviceSerialNo(), deviceNo);
				}
			}
		}
		return "true";
	}

	@Override
	public void insert(Device device) throws Exception {
		deviceDao.insert(device);
	}

	@Override
	public List<Device> findDevice(Device device) throws Exception {
		return deviceDao.findDevice(device);
	}

	@Override
	public void update(Device device) {
		deviceDao.update(device);
	}

	@Override
	public void deleteDeviceItem(Integer deviceSerialNo) {
		deviceDao.deleteDeviceItem(deviceSerialNo);
	}

	@Override
	public boolean exists(Integer tenantId, String deviceNo) {
		int count = deviceDao.findDeviceCount(tenantId, deviceNo);
		return count == 0 ? false : true;
	}

	@Override
	public Device findByDeviceNo(String deviceNo) {
		return deviceDao.findByDeviceNo(deviceNo);
	}

	@Override
	public List<Device> findDeviceMonitorCountInfo(Device device) {
		List<Device> devices = deviceDao.findDeviceMonitorCountInfo(device);
		for (Device ds : devices) {
			if (ds.getDeviceCount() == 0) {
				ds.setDeviceCount(null);
			}
		}
		return devices;
	}

	@Override
	public void insertDeviceItem(Integer deviceSerialNo, String deviceNo) {
		deviceDao.insertDeviceItem(deviceSerialNo, deviceNo);
	}

	@Override
	public List<Device> findDeviceByDeviceNo(Integer tenantId, String deviceNo) {
		return deviceDao.findDeviceByDeviceNo(tenantId, deviceNo);
	}
}

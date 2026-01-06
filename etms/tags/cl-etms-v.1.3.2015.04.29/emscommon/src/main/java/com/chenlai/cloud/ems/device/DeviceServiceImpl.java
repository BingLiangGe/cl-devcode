/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.device;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.util.CommonContains;

/**
 * 设备PDA SERVICE实现类
 * 
 * @auther piano.pi
 */
@Service
public class DeviceServiceImpl implements IDeviceService {

	@Autowired
	private IDeviceDao deviceDao;

	public Device getDeviceBySnNumber(String snNumber) {
		return deviceDao.getDeviceBySnNumber(snNumber);
	}

	public Integer addDevice(Device device) {
		deviceDao.addDevice(device);
		return device.getTenantId();
	}

	public void updateDevice(Device device) {
		deviceDao.updateDevice(device);
	}

	public List<Device> getDeviceMonitorCountInfo(Device device) {
		return deviceDao.getDeviceMonitorCountInfo(device);
	}

	public List<Device> getDeviceMonitorDetailInfo(Device device) {
		return deviceDao.getDeviceMonitorDetailInfo(device);
	}

	public List<Device> findAllDevice(DeviceModel deviceModel) {
		List<Device> devices = deviceDao.getDevicePageListByModel(deviceModel);
		for (Device device : devices) {
			List<DeviceItem> deviceItems = deviceDao.getDeviceItemList(device.getDeviceSerialNo(), null);
			device.setDeviceItems(deviceItems);
		}
		return devices;
	}

	public void saveOrUpdate(List<Device> list) {
		for (Device device : list) {
			String deviceNoStr = device.newDeviceNo();
			device.setDeviceItems(null);
			List<Device> dList = new ArrayList<Device>();
			if (device.getDeviceNo() != null && !"".equals(device.getDeviceNo().trim())) {
				String[] deviceNos = device.getDeviceNo().split(";");
				for (String deviceNo : deviceNos) {
					DeviceModel deviceModel = new DeviceModel();
					deviceModel.setDeviceNo(deviceNo);
					deviceModel.setIsDeviceManage(device.getIsDeviceManage());
					// deviceModel.setTenantId(device.getTenantId());
					List<Device> devices = deviceDao.getDevicByNo(deviceModel);
					if (devices != null && devices.size() > 0) {
						dList.addAll(devices);
					}
				}
			}
			if (dList != null && dList.size() > 0) {
				Device device2 = dList.get(0);
				device.setDeviceSerialNo(device2.getDeviceSerialNo());
				Integer status = device.getStatus();
				if (status != null) {
					if (status.intValue() == CommonContains.DEVICE_STATUS_0.intValue()) {
						// 购买
						device.setGetDate(null);
						device.setReturnDate(null);
					} else if (status.intValue() == CommonContains.DEVICE_STATUS_1.intValue()) {
						// 借用
						device.setPurchesDate(null);
					} else if (status.intValue() == CommonContains.DEVICE_STATUS_2.intValue()) {
						// 测试
						device.setPurchesDate(null);
					} else if (status.intValue() == CommonContains.DEVICE_STATUS_3.intValue()) {
						// 归还
						device.setPurchesDate(null);
						device.setReturnDate(null);
					} else if (status.intValue() == CommonContains.DEVICE_STATUS_4.intValue()) {
						// 作废
						device.setPurchesDate(null);
						device.setReturnDate(null);
					}
				}
				device.setDeviceNo(deviceNoStr);
				deviceDao.updateDevice(device);
				deviceDao.deleteDeviceItem(device.getDeviceSerialNo());
				saveDeviceItemList(device, device.getDeviceSerialNo());
			} else {
				deviceDao.addDevice(device);
				saveDeviceItemList(device, device.getDeviceSerialNo());

			}
		}
	}

	private void saveDeviceItemList(Device device, Integer deviceSerialNo) {
		if (device.getDeviceNo() != null && !"".equals(device.getDeviceNo().trim())) {
			String[] deviceNos = device.getDeviceNo().split(";");
			for (String deviceNo : deviceNos) {
				deviceDao.addDeviceItem(deviceSerialNo, deviceNo);
			}

		}
	}

	public Device findUniqueDevice(Integer tenantId, Integer deviceSerialNo) {
		return deviceDao.getUniqueDeviceByModel(tenantId, deviceSerialNo);
	}

	public Integer findTenanatIdByDeviceNo(String deviceNo) {
		DeviceModel deviceModel = new DeviceModel();
		deviceModel.setDeviceNo(deviceNo);
		deviceModel.setIsDeviceManage(0);
		List<Device> devices = deviceDao.getDevicByNo(deviceModel);
		if (devices != null && devices.size() > 0) {
			return devices.get(0).getTenantId();
		} else {
			return null;
		}
	}

}

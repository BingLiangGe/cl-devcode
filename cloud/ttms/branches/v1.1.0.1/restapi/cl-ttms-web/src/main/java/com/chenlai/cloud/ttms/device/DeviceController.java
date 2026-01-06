/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.device;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * PDA设备控制器
 * 
 * @author Lance.Lin
 */
@RestController
@RequestMapping(value = "/device")
public class DeviceController {

	@Autowired
	private IDeviceService deviceService;

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<Device> save(@RequestBody StaticExchangeEntity<Device> entity) throws Exception {
		List<Device> device = entity.getMain();

		Map<String, Object> result = new HashMap<String, Object>();
		boolean save = deviceService.save(device);
		if (save == true) {
			result.put("result", "success");
		} else {
			result.put("result", "fail");
		}
		entity.setExtraInfo(result);
		return entity;
	}

	/**
	 * 设备列表信息查询
	 *
	 * @param request
	 * @param condition
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Device> query(@RequestBody StaticExchangeEntity<Device> condition, HttpServletRequest request) throws Exception {
		Device queryDevice = new Device();

		// 验证数据
		if (condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			if (map.get("deviceNo") != null) {
				queryDevice.setDeviceNo((String) map.get("deviceNo"));
			}
			if (map.get("userCode") != null) {
				queryDevice.setUserCode((String) map.get("userCode"));
			}
			if (map.get("status") != null) {
				queryDevice.setStatus(Integer.parseInt((String) map.get("status")));
			}
			if (map.get("tenantId") != null) {
				queryDevice.setTenantId(Integer.parseInt((String) map.get("tenantId")));
			}
			if (map.get("fixStatus") != null) {
				queryDevice.setFixStatus(Integer.parseInt((String) map.get("fixStatus")));
			}
			if (map.get("siteCode") != null) {
				queryDevice.setSiteCode((String) map.get("siteCode"));
			}
			if (map.get("purchesDate") != null) {
				List<String> ct = (List<String>) map.get("purchesDate");
				String purchesStartTime = ct.get(0);
				queryDevice.setPurchesStartTime(DateUtil.parseISODate(purchesStartTime));
				if (ct.size() > 1) {
					String purchesEndTime = ct.get(1);
					queryDevice.setPurchesEndTime(DateUtil.parseISODate(purchesEndTime));
				}
			}
			if (map.get("getDate") != null) {
				List<String> ct = (List<String>) map.get("getDate");
				String getStartTime = ct.get(0);
				queryDevice.setGetStartTime(DateUtil.parseISODate(getStartTime));
				if (ct.size() > 1) {
					String getEndTime = ct.get(1);
					queryDevice.setGetEndTime(DateUtil.parseISODate(getEndTime));
				}
			}
			if (map.get("fixedDate") != null) {
				List<String> ct = (List<String>) map.get("fixedDate");
				String fixedStartTime = ct.get(0);
				queryDevice.setFixedStartTime(DateUtil.parseISODate(fixedStartTime));
				if (ct.size() > 1) {
					String fixedEndTime = ct.get(1);
					queryDevice.setFixedEndTime(DateUtil.parseISODate(fixedEndTime));
				}
			}
		}

		List<Device> rows = deviceService.findDevice(queryDevice);
		StaticExchangeEntity<Device> datas = new StaticExchangeEntity<Device>();
		datas.setMain(rows);

		return datas;
	}

	/**
	 * 
	 * PDA监控统计查询
	 *
	 * @param condition jslet传递的查询条件
	 * @return 返回监控统计数据
	 */
	@RequestMapping(value = "finddevicemonitor", method = RequestMethod.POST)
	public StaticExchangeEntity<Device> findDeviceMonitor(@RequestBody StaticExchangeEntity<Device> condition, HttpServletRequest request)
			throws Exception {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Device device = new Device();
		device.setTenantId(sessionUser.getTenantId());
		if (condition != null && condition.getSimpleCriteria() != null) {
			device.setDeviceNo((String) condition.getSimpleCriteria().get("deviceNo"));
			device.setSiteCode((String) condition.getSimpleCriteria().get("siteCode"));
			if (condition.getSimpleCriteria().get("fixStatus") != null) {
				device.setFixStatus(Integer.parseInt((String) condition.getSimpleCriteria().get("fixStatus")));
			}
		}
		List<Device> rows = deviceService.findDeviceMonitorCountInfo(device);
		StaticExchangeEntity<Device> devices = new StaticExchangeEntity<Device>();
		devices.setMain(rows);
		return devices;
	}
}

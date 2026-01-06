/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.device;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.basicdata.SessionUser;
import com.chenlai.cloud.ems.entity.StaticExchangeEntity;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.util.CacheUtils;
import com.chenlai.cloud.ems.util.ParamUtils;
import com.chenlai.cloud.ems.util.ResultMapUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;
import com.chenlai.cloud.ems.util.message.MessageUtils;

/**
 * PDA VIEW 控制器
 * 
 * @auther piano.pi
 */
@RestController
public class DeviceController {

	@Autowired
	private IDeviceService deviceService;

	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 
	 * PDA设备查询方法.
	 *
	 * @param deviceModel
	 * @return
	 * @throws ParseException
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/device/findAllDevice")
	public StaticExchangeEntity<Device> findAllDevice(@RequestBody StaticExchangeEntity<Device> condition, HttpServletRequest request)
			throws ParseException {
		StaticExchangeEntity<Device> resp = new StaticExchangeEntity<Device>();
		DeviceModel deviceModel = new DeviceModel();
		if (log.isInfoEnabled()) {
			log.info("查询参数验证" + condition.toString());
		}
		SessionUser sessionUser = CacheUtils.getUser(request);
		if (sessionUser.isAdmin()) {
			deviceModel.setTenantId(null);
		} else {
			deviceModel.setTenantId(sessionUser.getTenantId());
		}
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			if (map.get("tenantId") != null) {
				deviceModel.setTenantId(Integer.parseInt(map.get("tenantId").toString()));
			}
			deviceModel.setDeviceNo(ParamUtils.replaceSQLParam((String) map.get("deviceNo")));
			deviceModel.setUserCode((String) map.get("userCode"));
			deviceModel.setSiteCode((String) map.get("siteCode"));
			deviceModel.setModel((String) map.get("model"));
			String status = (String) map.get("status");

			if (StringUtils.isNotBlank(status)) {
				deviceModel.setStatus(Integer.parseInt(status));
			}
			String fixStatus = (String) map.get("fixStatus");
			if (StringUtils.isNotBlank(fixStatus)) {
				deviceModel.setFixStatus(Integer.parseInt(fixStatus));
			}
			deviceModel.setAssetsId((String) map.get("assetsId"));
			deviceModel.setSnNumber((String) map.get("snNumber"));
			if (map.get("purchesDate") != null) {
				List<String> l = (List<String>) map.get("purchesDate");
				deviceModel.setStartTime(l.get(0) != null ? sdf.parse(l.get(0).replace("T", " ")) : null);
				if (l.size() > 1) {
					deviceModel.setEndTime(l.get(1) != null ? sdf.parse(l.get(1).replace("T", " ").replace("00:00:00", "23:59:59")) : null);
				}
			}
			if (map.get("getDate") != null) {
				List<String> l = (List<String>) map.get("getDate");
				deviceModel.setFirstTime(l.get(0) != null ? sdf.parse(l.get(0).replace("T", " ")) : null);
				if (l.size() > 1) {
					deviceModel.setSecondTime(l.get(1) != null ? sdf.parse(l.get(1).replace("T", " ").replace("00:00:00", "23:59:59")) : null);
				}
			}
			if (map.get("fixedDate") != null) {
				List<String> l = (List<String>) map.get("fixedDate");
				deviceModel.setFirstFixTime(l.get(0) != null ? sdf.parse(l.get(0).replace("T", " ")) : null);
				if (l.size() > 1) {
					deviceModel.setSecondFixTime(l.get(1) != null ? sdf.parse(l.get(1).replace("T", " ").replace("00:00:00", "23:59:59")) : null);
				}
			}
			if (map.get("isDeviceManage") != null) {
				deviceModel.setIsDeviceManage(Integer.parseInt(map.get("isDeviceManage").toString()));
			}
		}
		if (log.isInfoEnabled()) {
			log.info("查询参数(deviceModel)验证" + deviceModel.toString());
		}
		List<Device> list = deviceService.findAllDevice(deviceModel);
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("user", CacheUtils.getUser(request));
		resp.setExtraInfo(map);
		resp.setMain(list);
		return resp;
	}

	/**
	 * 
	 * 添加设备.
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/device/saveDevice")
	public StaticExchangeEntity<Device> saveDevice(@RequestBody StaticExchangeEntity<Device> condition) {
		StaticExchangeEntity<Device> resp = new StaticExchangeEntity<Device>();
		if (log.isInfoEnabled()) {
			log.info("传入参数(condition)验证" + condition.toString());
		}
		List<Device> list = null;
		try {
			if (condition != null && condition.getMain() != null) {
				list = condition.getMain();
				deviceService.saveOrUpdate(list);
				if (log.isInfoEnabled()) {
					log.info("保存成功");
				}
			}
			resp.setMain(list);
		} catch (ChenLaiException e) {
			resp.setErrorCode(e.getCode());
			resp.setErrorMessage(e.getMessage());
		} catch (Exception e) {
			log.error("设备信息保存失败。", e);
			resp.setErrorCode(MessageConstant.CODE_20002);
			resp.setErrorMessage(MessageUtils.getMessage(MessageConstant.CODE_20002));
		}
		return resp;
	}

	@RequestMapping(value = "/device/queryDeviceByDeviceNo")
	public Map<String, Object> queryDeviceByDeviceNo(String deviceNo, Integer tenantId, Integer isDeviceManage) {
		DeviceModel deviceModel = new DeviceModel();
		if (log.isInfoEnabled()) {
			log.info("查询参数验证 deviceNo:" + deviceNo + " tenantId:" + tenantId + " isDeviceManage" + isDeviceManage);
		}
		if (StringUtils.isNotEmpty(deviceNo)) {
			deviceModel.setDeviceNo(deviceNo);
		}
		if (tenantId != null) {
			deviceModel.setTenantId(tenantId);
		}
		if (isDeviceManage != null) {
			deviceModel.setIsDeviceManage(isDeviceManage);
		}
		List<Device> list = deviceService.findAllDevice(deviceModel);
		Map<String, Object> map = ResultMapUtils.getSuccessMap();
		if (list != null && list.size() > 0) {
			map.put("flag", false);
		} else {
			map.put("flag", true);
		}
		return map;
	}

	/**
	 * 
	 * PDA监控统计查询
	 *
	 * @param condition jslet传递的查询条件
	 * @return 返回监控统计数据
	 */
	@RequestMapping(value = "/device/getdevicemonitor", method = RequestMethod.POST)
	public StaticExchangeEntity<Device> getDeviceMonitor(@RequestBody StaticExchangeEntity<Device> condition, HttpServletRequest request) {

		Device device = new Device();
		device.setTenantId(CacheUtils.getTenantId(request));
		if (condition != null && condition.getSimpleCriteria() != null) {
			device.setDeviceNo((String) condition.getSimpleCriteria().get("deviceNo"));
			device.setSiteCode((String) condition.getSimpleCriteria().get("siteCode"));
			device.setTenantName((String) condition.getSimpleCriteria().get("tenantName"));
			if (condition.getSimpleCriteria().get("fixStatus") != null) {
				device.setFixStatus(Integer.parseInt((String) condition.getSimpleCriteria().get("fixStatus")));
			}
		}
		List<Device> rows = deviceService.getDeviceMonitorCountInfo(device);
		StaticExchangeEntity<Device> devices = new StaticExchangeEntity<Device>();
		devices.setMain(rows);
		return devices;
	}

	/**
	 * 
	 * PDA监控统计查询
	 *
	 * @param condition jslet传递的查询条件
	 * @return 返回监控统计数据
	 */
	@RequestMapping(value = "/device/getdevicemonitordetail", method = RequestMethod.POST)
	public StaticExchangeEntity<Device> getDeviceMonitorDetail(Integer tenantId, String siteCode, Integer status, Integer fixStatus,
			HttpServletRequest request) {

		Device device = new Device();
		try {
			device.setTenantId(tenantId);
			device.setSiteCode(siteCode);
			device.setStatus(status);
			device.setFixStatus(fixStatus);
		} catch (Exception e) {
			throw new ChenLaiException(MessageConstant.CODE_20001);
		}

		List<Device> rows = deviceService.getDeviceMonitorDetailInfo(device);
		StaticExchangeEntity<Device> devices = new StaticExchangeEntity<Device>();
		devices.setMain(rows);
		return devices;
	}
}

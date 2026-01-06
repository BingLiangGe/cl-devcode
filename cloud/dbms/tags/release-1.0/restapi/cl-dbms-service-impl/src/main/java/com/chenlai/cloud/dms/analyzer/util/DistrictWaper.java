/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.analyzer.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.chenlai.cloud.paas.area.entity.Area;

/**
 * 县、区，地级市 工具类
 * 
 * @author swing.luo
 */
public class DistrictWaper {

	/**
	 * 租户id
	 */
	private Integer tenantId;

	public DistrictWaper(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 存储实例对象
	 */
	private static Map<Integer, DistrictWaper> instanceMap = new java.util.concurrent.ConcurrentHashMap<Integer, DistrictWaper>();

	public static DistrictWaper getInstance(Integer tenanId) {
		DistrictWaper instance = instanceMap.get(tenanId);
		if (instance == null) {
			instance = new DistrictWaper(tenanId);
			instanceMap.put(tenanId, instance);
		}
		return instance;
	}

	/**
	 * key = 城市名称，value = 所属 区、县、地级市
	 */
	private Map<String, List<Area>> districtData = new HashMap<String, List<Area>>();

	/**
	 * 所属 区、县、地级市
	 */
	private Map<String, Area> districtMap = new HashMap<String, Area>();

	/**
	 * 
	 * 添加 区、县、地级市
	 *
	 * @param area
	 */
	public void addDistrict(String cityCode, Area district) {
		List<Area> districtList = findByCity(cityCode);
		if (districtList == null) {
			districtList = new ArrayList<Area>();
			districtData.put(cityCode, districtList);
		}
		districtList.add(district);
		districtMap.put(district.getAreaCode(), district);
	}

	/**
	 * 
	 * 根据城市编号查询县区信息
	 *
	 * @param cityCode 城市编号
	 */
	public List<Area> findByCity(String cityCode) {
		return districtData.get(cityCode);
	}

	/**
	 * 
	 * 根据区域编号获取区域信息
	 *
	 * @param areaCode
	 * @return
	 */
	public Area get(String areaCode) {
		return districtMap.get(areaCode);
	}

	/**
	 * 
	 * 匹配省内所有的 县、区、县级市
	 *
	 * @param area
	 */
	public Area matches(String cityCode, String address) {
		// 省份和城市必须一个有值
		if (StringUtils.isBlank(cityCode)) {
			return null;
		}
		List<Area> cityList = findByCity(cityCode);
		if (cityList != null) {
			return AreaHelper.matches(address, cityList);
		}
		return null;
	}

	/**
	 * 
	 * 匹配省内所有的 县、区、县级市
	 *
	 * @param area
	 */
	public Area matchesByProvince(String provinceCode, String address) {
		List<Area> cityList = CityWaper.getInstance(tenantId).findByProvince(provinceCode);
		if (cityList == null || cityList.isEmpty()) {
			return null;
		}
		List<Area> districtList = new ArrayList<Area>();
		List<Area> allList = new ArrayList<Area>();
		for (Area area : cityList) {
			districtList = districtData.get(area.getAreaCode());
			if (districtList != null && !districtList.isEmpty()) {
				allList.addAll(districtList);
			}
		}
		return AreaHelper.matches(address, allList);
	}

	/**
	 * 
	 * 清空数据
	 *
	 */
	public void clear() {
		if (districtData != null)
			districtData.clear();
		if (districtMap != null)
			districtMap.clear();
	}
}

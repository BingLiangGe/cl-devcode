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
 * 城市 工具类
 * 
 * @author swing.luo
 */
public class CityWaper {

	/**
	 * 存储实例对象
	 */
	private static Map<Integer, CityWaper> instanceMap = new java.util.concurrent.ConcurrentHashMap<Integer, CityWaper>();

	public static CityWaper getInstance(Integer tenanId) {
		CityWaper instance = instanceMap.get(tenanId);
		if (instance == null) {
			instance = new CityWaper();
			instanceMap.put(tenanId, instance);
		}
		return instance;
	}

	/**
	 * key = 省份名称，value = 所属 城市或直辖市
	 */
	private Map<String, List<Area>> cityData = new HashMap<String, List<Area>>();

	/**
	 * 城市
	 */
	private Map<String, Area> cityMap = new HashMap<String, Area>();

	/**
	 * 
	 * 添加 城市或直辖市
	 *
	 * @param area
	 */
	public void addCity(String provinceCode, Area city) {
		List<Area> cityList = findByProvince(provinceCode);
		if (cityList == null) {
			cityList = new ArrayList<Area>();
			cityData.put(provinceCode, cityList);
		}
		cityList.add(city);
		cityMap.put(city.getAreaCode(), city);
	}

	/**
	 * 
	 * 根据区域id获取区域信息
	 *
	 * @param areaCode
	 * @return
	 */
	public Area get(String areaCode) {
		return cityMap.get(areaCode);
	}

	/**
	 * 
	 * 清空数据
	 *
	 */
	public void clear() {
		if (cityData != null)
			cityData.clear();
		if (cityMap != null)
			cityMap.clear();
	}

	/**
	 * 
	 * 添加 城市或直辖市
	 *
	 * @param area
	 */
	public List<Area> findByProvince(String provinceCode) {
		return cityData.get(provinceCode);
	}

	/**
	 * 
	 * 匹配指定省内的城市
	 *
	 * @param area
	 */
	public Area matches(String provinceCode, String address) {
		List<Area> cityList = findByProvince(provinceCode);
		if (StringUtils.isNotBlank(provinceCode)) {
			return AreaHelper.matches(address, cityList);
		}
		return matchesAll(address);
	}

	/**
	 * 
	 * 匹配所有城市
	 *
	 * @param address
	 * @return
	 */
	public Area matchesAll(String address) {
		List<Area> allList = new ArrayList<Area>();
		List<Area> cityList = null;
		for (String key : cityData.keySet()) {
			cityList = cityData.get(key);
			if (cityList != null && !cityList.isEmpty()) {
				allList.addAll(cityList);
			}
		}
		return AreaHelper.matches(address, allList);
	}
}
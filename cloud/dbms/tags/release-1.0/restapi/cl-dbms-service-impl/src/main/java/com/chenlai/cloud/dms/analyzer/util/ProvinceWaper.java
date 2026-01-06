/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.analyzer.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.area.entity.Area;

/**
 * 省份，直辖市工具类
 * 
 * @author swing.luo
 */
public class ProvinceWaper {

	/**
	 * 存储实例对象
	 */
	private static Map<Integer, ProvinceWaper> instanceMap = new java.util.concurrent.ConcurrentHashMap<Integer, ProvinceWaper>();

	public static ProvinceWaper getInstance(Integer tenanId) {
		ProvinceWaper instance = instanceMap.get(tenanId);
		if (instance == null) {
			instance = new ProvinceWaper();
			instanceMap.put(tenanId, instance);
		}
		return instance;
	}

	/**
	 * 省份或直辖市
	 */
	private List<Area> provinceData;

	/**
	 * 省份或直辖市
	 */
	private Map<String, Area> provinceMap;

	/**
	 * 
	 * 省份或直辖市
	 *
	 * @param area
	 */
	public void addProvince(Area province) {
		if (provinceData == null) {
			provinceData = new ArrayList<Area>();
		}
		if (provinceMap == null) {
			provinceMap = new HashMap<String, Area>();
		}
		provinceData.add(province);
		provinceMap.put(province.getAreaCode(), province);
	}

	/**
	 * 
	 * 根据区域id获取区域信息
	 *
	 * @param areaCode
	 * @return
	 */
	public Area get(String areaCode) {
		return provinceMap.get(areaCode);
	}

	/**
	 * 
	 * 在地址中匹配省份信息
	 *
	 * @param address
	 * @return
	 */
	public Area matches(String address) {
		return AreaHelper.matches(address, provinceData);
	}

	/**
	 * 
	 * 清空数据
	 *
	 */
	public void clear() {
		if (provinceData != null)
			provinceData.clear();
		if (provinceMap != null)
			provinceMap.clear();
	}

}

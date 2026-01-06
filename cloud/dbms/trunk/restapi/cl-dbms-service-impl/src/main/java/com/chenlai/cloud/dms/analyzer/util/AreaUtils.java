/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.analyzer.util;

import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.chenlai.cloud.paas.area.entity.Area;

/**
 * 解析省市区工具类
 * 
 * @author swing.luo
 */
public class AreaUtils {
	/**
	 * 日志
	 */
	private static Logger logger = LoggerFactory.getLogger(AreaUtils.class);

	private ProvinceWaper provinceWaper = null;

	private CityWaper cityWaper = null;

	private DistrictWaper districtWaper = null;

	private AreaUtils(Integer tenantId) {
		provinceWaper = ProvinceWaper.getInstance(tenantId);
		cityWaper = CityWaper.getInstance(tenantId);
		districtWaper = DistrictWaper.getInstance(tenantId);
	}

	/**
	 * 存储实例对象
	 */
	private static Map<Integer, AreaUtils> instanceMap = new java.util.concurrent.ConcurrentHashMap<Integer, AreaUtils>();

	/**
	 * 
	 * 获取实例
	 *
	 * @param tenanId
	 * @return
	 */
	public static AreaUtils getInstance(Integer tenantId) {
		AreaUtils instance = instanceMap.get(tenantId);
		if (instance == null) {
			instance = new AreaUtils(tenantId);
			instanceMap.put(tenantId, instance);
		}
		return instance;
	}

	/**
	 * 
	 * 判断租户的实例是否存在
	 *
	 * @param tenanId
	 * @return
	 */
	public static boolean isExists(Integer tenanId) {
		return instanceMap.containsKey(tenanId);
	}

	/**
	 * 
	 * 查找区域
	 *
	 * @param address
	 * @return
	 */
	public Area findArea(String address) {
		Area province = null;
		Area city = null;
		Area district = null;
		String provinceName = null;
		String cityName = null;
		boolean isDebug = logger.isDebugEnabled();
		if (isDebug) {
			logger.debug("开始解析地址 :" + address);
		}
		province = provinceWaper.matches(address);
		if (province != null) {
			provinceName = province.getAreaName();
			if (isDebug) {
				logger.debug("匹配省份成功：" + provinceName);
			}
			// 匹配城市
			city = cityWaper.matches(provinceName, address);
			// 是否根据城市查找
			boolean isCityFind = true;
			if (city == null) {
				city = cityWaper.matchesAll(address);
				if (city != null) {
					int provinceIndex = address.indexOf(provinceName);
					// @@check address空指针错误 - infi.wang
					int cityIndex = address.indexOf(cityName);
					// 谁的索引小，根据谁查找
					isCityFind = cityIndex < provinceIndex;
				} else {
					isCityFind = false;
				}
			} else {
				cityName = city.getAreaName();
			}
			// 匹配
			if (isCityFind) {
				// 在城市中
				district = districtWaper.matches(cityName, address);
			} else {
				// 在省份中查找
				district = districtWaper.matchesByProvince(provinceName, address);
			}
			if (district != null) {
				return district;
			}
			if (city != null) {
				return city;
			}
			return null;
		} else if (isDebug) {
			logger.debug("匹配省份结束：未匹配到省份 。。。");
		}
		return machesAllCity(address);
	}

	/**
	 * 
	 * 根据省市区查询
	 *
	 * @param provinceValue
	 * @param cityValue
	 * @param districtValue
	 * @return
	 */
	public Area findArea(String provinceValue, String cityValue, String districtValue) {
		Area province = null;
		Area city = null;
		Area district = null;
		String provinceName = null;
		String cityName = null;
		boolean isDebug = logger.isDebugEnabled();
		if (isDebug) {
			logger.debug("开始解析省市区:" + provinceValue + "," + cityValue + "," + districtValue);
		}
		if (StringUtils.isBlank(provinceValue) || StringUtils.isBlank(cityValue)) {
			return null;
		}
		province = provinceWaper.matches(provinceValue);
		if (province != null) {
			provinceName = province.getAreaName();
			// 匹配城市
			city = cityWaper.matches(provinceName, cityValue);
			if (city == null) {
				return null;
			} else {
				cityName = city.getAreaName();
			}
			// 匹配区
			if (StringUtils.isNotBlank(districtValue)) {
				district = districtWaper.matches(cityName, districtValue);
			}
			if (district != null) {
				return district;
			}
			if (city != null) {
				return city;
			}
		}
		return null;
	}

	/**
	 * 
	 * 在全部城市中匹配
	 *
	 * @param address
	 * @return
	 */
	private Area machesAllCity(String address) {
		boolean isDebug = logger.isDebugEnabled();
		// 匹配城市
		Area city = cityWaper.matchesAll(address);
		if (city == null) {
			if (isDebug) {
				logger.debug("在全国未匹配到城市 。。。");
			}
			return null;
		}
		// 城市名称
		String cityName = city.getAreaName();
		if (isDebug) {
			logger.debug("在全国成功匹配城市:" + cityName);
		}
		Area district = districtWaper.matches(cityName, address);
		if (district != null) {
			if (isDebug) {
				logger.debug("在" + cityName + "成功匹配城市:" + district.getAreaName());
			}
			return district;
		}
		if (isDebug) {
			logger.debug(cityName + "中未匹配到县/区/地级市");
		}
		return city;
	}

	/**
	 * 
	 * 初始化数据
	 *
	 * @param provinceList 省份数据
	 * @param cityList 城市数据
	 * @param districtList 县区数据
	 */
	public void initData(List<Area> provinceList, List<Area> cityList, List<Area> districtList) {
		String areaName = null;
		if (provinceList != null && !provinceList.isEmpty()) {
			provinceWaper.clear();
			for (Area province : provinceList) {
				areaName = AreaHelper.removProvinceWord(province.getAreaName());
				province.setAreaName(areaName);
				province.setUnit(Area.UNIT_PROVINCE);
				provinceWaper.addProvince(province);
			}
		}

		if (cityList != null && !cityList.isEmpty()) {
			cityWaper.clear();
			for (Area city : cityList) {
				areaName = AreaHelper.removCityWord(city.getAreaName());
				city.setAreaName(areaName);
				city.setUnit(Area.UNIT_CITY);
				cityWaper.addCity(city.getParentCode(), city);
			}
		}

		if (districtList != null && !districtList.isEmpty()) {
			districtWaper.clear();
			for (Area district : districtList) {
				areaName = AreaHelper.removCityWord(district.getAreaName());
				district.setAreaName(areaName);
				district.setUnit(Area.UNIT_DISTRICT);
				districtWaper.addDistrict(district.getParentCode(), district);
			}
		}
	}
}

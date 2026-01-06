/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.analyzer.util;

import java.util.List;

import org.apache.commons.lang.StringUtils;

import com.chenlai.cloud.paas.area.entity.Area;

/**
 * 区域操作工具类
 * 
 * @author swing.luo
 */
public class AreaHelper {

	/**
	 * 省份
	 */
	protected final static String SHENG = "省";

	/**
	 * 市
	 */
	private final static String SHI = "市";

	/**
	 * 地区
	 */
	private final static String DIQU = "地区";

	/**
	 * 自治区
	 */
	private final static String ZIZHIQU = "自治区";

	/**
	 * 区
	 */
	private final static String QU = "区";

	/**
	 * 县
	 */
	private final static String ZIZHIXIAN = "自治县";

	/**
	 * 县
	 */
	private final static String XIAN = "县";

	/**
	 * 州
	 */
	private final static String ZHOU = "州";

	/**
	 * 
	 * 删除结尾的关键字：省、市
	 *
	 * @param value
	 * @param remove
	 * @return
	 */
	public static String removProvinceWord(String value) {
		// 删除后缀 省
		if (StringUtils.endsWith(value, SHENG)) {
			return StringUtils.removeEnd(value, SHENG);
		}
		// 删除后缀 市
		if (StringUtils.endsWith(value, SHI)) {
			return StringUtils.removeEnd(value, SHI);
		}
		return value;
	}

	/**
	 * 
	 * 删除结尾的关键字: 市、州、地区、区、自治区、区
	 *
	 * @param value
	 * @param remove
	 * @return
	 */
	public static String removCityWord(String value) {
		if (value.length() == 2) {
			return value;
		}
		if (StringUtils.endsWith(value, SHI)) {
			return StringUtils.removeEnd(value, SHI);
		}
		if (StringUtils.endsWith(value, ZHOU)) {
			return StringUtils.removeEnd(value, ZHOU);
		}
		if (StringUtils.endsWith(value, DIQU)) {
			return StringUtils.removeEnd(value, DIQU);
		}
		if (StringUtils.endsWith(value, ZIZHIQU)) {
			return StringUtils.removeEnd(value, ZIZHIQU);
		}
		if (StringUtils.endsWith(value, QU)) {
			return StringUtils.removeEnd(value, QU);
		}
		return value;
	}

	/**
	 * 
	 * 删除结尾的关键字: 市、州、地区、区、自治区、区、自治县、县
	 *
	 * @param value
	 * @param remove
	 * @return
	 */
	public static String removDistrictWord(String value) {
		if (value.length() == 2) {
			return value;
		}
		if (StringUtils.endsWith(value, SHI)) {
			return StringUtils.removeEnd(value, SHI);
		}
		if (StringUtils.endsWith(value, ZHOU)) {
			return StringUtils.removeEnd(value, ZHOU);
		}
		if (StringUtils.endsWith(value, DIQU)) {
			return StringUtils.removeEnd(value, DIQU);
		}
		if (StringUtils.endsWith(value, ZIZHIQU)) {
			return StringUtils.removeEnd(value, ZIZHIQU);
		}
		if (StringUtils.endsWith(value, QU)) {
			return StringUtils.removeEnd(value, QU);
		}

		if (StringUtils.endsWith(value, ZIZHIXIAN)) {
			return StringUtils.removeEnd(value, ZIZHIXIAN);
		}
		if (StringUtils.endsWith(value, XIAN)) {
			return StringUtils.removeEnd(value, XIAN);
		}
		return value;
	}

	/**
	 * 
	 * 匹配区域名称是否在地址中存在，如果匹配多个，将根据地址中靠前的第一个 。<br>
	 * 如：广东省深圳市福田区安徽大厦 匹配的省份：广东，安徽 。根据位置取第一个 广东
	 * 
	 * @param address
	 * @param areaList
	 * @return
	 */
	protected static Area matches(String address, List<Area> areaList) {
		// 验证参数不能为空
		if (StringUtils.isBlank(address) || areaList == null || areaList.isEmpty()) {
			return null;
		}
		String areaName = null;
		Area resultArea = null;
		int resultIndex = 0;
		for (Area area : areaList) {
			areaName = area.getAreaName();
			int index = StringUtils.indexOf(address, areaName);
			if (index > StringUtils.INDEX_NOT_FOUND) {
				// 第一次设置
				if (resultArea == null) {
					resultArea = area;
					resultIndex = index;
					continue;
				}
				// 判断索引是否小于 上一个索引，小于上一个索引将替换区域
				if (index < resultIndex) {
					resultArea = area;
					resultIndex = index;
				}
			}
		}
		return resultArea;
	}
}

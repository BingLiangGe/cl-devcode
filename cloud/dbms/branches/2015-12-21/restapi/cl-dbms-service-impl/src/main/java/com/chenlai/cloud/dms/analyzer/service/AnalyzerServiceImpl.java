/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.analyzer.service;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.addkeyword.entity.AddKeyword;
import com.chenlai.cloud.dms.addkeyword.service.IAddKeywordService;
import com.chenlai.cloud.dms.analyzer.util.AreaUtils;
import com.chenlai.cloud.paas.area.entity.Area;
import com.chenlai.cloud.paas.area.service.IAreaService;

/**
 * 解析省市区Service
 * 
 * @author swing.luo
 */
@Service("analyzerService")
public class AnalyzerServiceImpl implements IAnalyzerService {

	@Autowired
	private IAddKeywordService addKeywordService;

	@Autowired
	private IAreaService areaService;

	@Override
	public AddKeyword find(Integer tenantId, String address) {
		AreaUtils utils = null;
		if (!AreaUtils.isExists(tenantId)) {
			utils = AreaUtils.getInstance(tenantId);
			// 初始化省市区信息
			List<Area> provinceList = areaService.findProvince(tenantId);
			List<Area> cityList = areaService.findCity(tenantId);
			List<Area> districtList = areaService.findDistrict(tenantId);
			utils.initData(provinceList, cityList, districtList);
		}
		// 在地址中匹配行政区域
		// @@check utils空指针错误 - infi.wang
		Area area = utils.findArea(address);
		if (area == null) {
			return null;
		}
		return analyzerKeyword(tenantId, area, address);
	}

	@Override
	public AddKeyword find(Integer tenantId, String provinceCode, String cityCode, String districCode, String address) {
		// 匹配 县区地址
		if (StringUtils.isNotBlank(districCode)) {
			return analyzerDistrictKeyword(tenantId, districCode, address);
		}
		// 匹配 城市地址
		if (StringUtils.isNotBlank(cityCode)) {
			return analyzerCityKeyword(tenantId, cityCode, address);
		}
		return null;
	}

	/**
	 * 
	 * 解析区域下关键字
	 *
	 * @param area
	 * @return
	 */
	private AddKeyword analyzerKeyword(Integer tenantId, Area area, String address) {
		AddKeyword keyword = null;
		if (Area.UNIT_CITY == area.getUnit()) {
			keyword = analyzerCityKeyword(tenantId, area.getAreaCode(), address);
		} else {
			keyword = analyzerDistrictKeyword(tenantId, area.getAreaCode(), address);
		}
		return keyword;
	}

	/**
	 * 
	 * 解析省市下关键字
	 *
	 * @param area
	 * @return
	 */
	private AddKeyword analyzerCityKeyword(Integer tenantId, String cityCode, String address) {
		List<AddKeyword> keywordList = addKeywordService.getListByCity(tenantId, cityCode);
		return matchingKeyword(keywordList, address);
	}

	/**
	 * 
	 * 解析区域下关键字
	 *
	 * @param area
	 * @return
	 */
	private AddKeyword analyzerDistrictKeyword(Integer tenantId, String districtCode, String address) {
		List<AddKeyword> keywordList = addKeywordService.getListByDistrict(tenantId, districtCode);
		return matchingKeyword(keywordList, address);
	}

	/**
	 * 
	 * 匹配关键之
	 *
	 * @param keywordList
	 * @param address
	 * @return
	 */
	private static AddKeyword matchingKeyword(List<AddKeyword> keywordList, String address) {
		if (keywordList == null || keywordList.isEmpty()) {
			return null;
		}
		for (AddKeyword AddKeyword : keywordList) {
			if (isOK(AddKeyword, address)) {
				return AddKeyword;
			}
		}
		return null;
	}

	/**
	 * 判断地址与关键字匹配是否成功，成功返回true ，不成功返回false
	 *
	 * @param keywords
	 * @param address
	 * @return
	 */
	private static boolean isOK(AddKeyword keywords, String address) {
		String keyword1 = keywords.getKeyword1();
		if (StringUtils.isNotBlank(keyword1) && StringUtils.indexOf(address, keyword1) < 0) {
			return false;
		}
		String keyword2 = keywords.getKeyword2();
		if (StringUtils.isNotBlank(keyword2) && StringUtils.indexOf(address, keyword2) < 0) {
			return false;
		}
		String keyword3 = keywords.getKeyword3();
		if (StringUtils.isNotBlank(keyword3) && StringUtils.indexOf(address, keyword3) < 0) {
			return false;
		}
		String keyword4 = keywords.getKeyword4();
		if (StringUtils.isNotBlank(keyword4) && StringUtils.indexOf(address, keyword4) < 0) {
			return false;
		}
		return true;
	}

}

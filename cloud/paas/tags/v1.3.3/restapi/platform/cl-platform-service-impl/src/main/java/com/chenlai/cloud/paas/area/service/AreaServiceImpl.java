/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.area.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.area.dao.IAreaDao;
import com.chenlai.cloud.paas.area.entity.Area;

/**
 * 
 * 省市信息服务类
 * 
 * @author gavinzhou
 * @version 1.0.0
 * @date：2015年9月1日-下午5:32:02
 */
@Service
public class AreaServiceImpl implements IAreaService {

	@Autowired
	private IAreaDao areaDao;

	@Override
	public List<Area> findAreaByTenantId(Integer tenantId) {
		List<Area> areas = new ArrayList<Area>();
		if (tenantId != null) {
			areas = areaDao.findAreaByTenantId(tenantId);
		}
		return areas;
	}

	@Override
	public List<Area> findProvince(Integer tenantId) {
		return areaDao.findProvince(tenantId);
	}

	@Override
	public List<Area> findCity(Integer tenantId) {
		return areaDao.findCity(tenantId);
	}

	@Override
	public List<Area> findDistrict(Integer tenantId) {
		return areaDao.findDistrict(tenantId);
	}
}

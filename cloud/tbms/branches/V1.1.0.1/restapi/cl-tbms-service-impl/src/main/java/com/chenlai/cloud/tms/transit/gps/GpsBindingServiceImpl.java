/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.gps;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * GPS绑定设置service实现类
 *
 * @author Henry.liu
 */
@Service("gpsBindingService")
public class GpsBindingServiceImpl implements IGpsBindingService {

	@Autowired
	private IGpsBindingDao gpsBindingDao;

	@Override
	public List<GpsBinding> findGpsBinding(GpsBinding gpsBinding) {
		return gpsBindingDao.findGpsBinding(gpsBinding);
	}

	@Override
	public boolean isExist(Integer tenantId, String vehicleNo) {
		GpsBinding gpsBinding = gpsBindingDao.findByVehicleNo(tenantId, vehicleNo);
		return gpsBinding == null ? false : true;
	}

	@Override
	public boolean save(List<GpsBinding> gpsBindings, Integer userId, Integer tenantId) {
		if (gpsBindings == null || gpsBindings.size() == 0) {
			return false;
		}
		List<GpsBinding> insertList = new ArrayList<GpsBinding>();
		List<GpsBinding> updateList = new ArrayList<GpsBinding>();
		List<GpsBinding> deleteList = new ArrayList<GpsBinding>();
		Date currentTime = new Date();
		for (GpsBinding info : gpsBindings) {
			if (info.inserted()) {
				insertList.add(info);
			} else if (info.updated()) {
				updateList.add(info);
			} else if (info.deleted()) {
				deleteList.add(info);
			}
		}
		// 删除
		for (GpsBinding info : deleteList) {
			delete(info.getGpsBindingId());
		}

		// 更新
		for (GpsBinding info : updateList) {
			update(info);
		}

		// 新增
		for (GpsBinding info : insertList) {
			if (!isExist(tenantId, info.getVehicleNo()) && !judgetGpsNoIsExists(tenantId, info.getGpsNo())
					&& !judgetGpsNoAndVehicleNoIsExists(tenantId, info.getGpsNo(), info.getVehicleNo())) {
				info.setTenantId(tenantId);
				info.setCreator(userId);
				info.setCreateTime(currentTime);
				insert(info);
			} else {
				return false;
			}
		}
		return true;
	}

	@Override
	public boolean insert(GpsBinding gpsBinding) {
		return gpsBindingDao.insert(gpsBinding);
	}

	@Override
	public boolean update(GpsBinding gpsBinding) {
		return gpsBindingDao.update(gpsBinding);
	}

	@Override
	public boolean delete(Integer gpsBindingId) {
		return gpsBindingDao.delete(gpsBindingId);
	}

	@Override
	public boolean saveVehiclePosition(DynamicEntity entity, UserSession user) {
		Map<String, Object> record = entity.getRecord(); // 分析数据后，必须进行下面的转换才能得到数据的原生map
		@SuppressWarnings("unchecked")
		List<Map<String, Object>> main = (List<Map<String, Object>>) record.get("main");
		if (main != null && main.size() > 0) {
			Map<String, Object> dataMap = main.get(0);
			dataMap.put("tenantid", user.getTenantId());
			dataMap.put("creator", user.getUserId());
			dataMap.put("createtime", DateUtil.formatISODate(new Date()));
			gpsBindingDao.saveVehiclePosition(dataMap);
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean judgetGpsNoIsExists(Integer tenantId, String gpsNo) {
		return gpsBindingDao.judgeGpsNoIsExists(tenantId, gpsNo) == null ? false : true;
	}

	@Override
	public boolean judgetGpsNoAndVehicleNoIsExists(Integer tenantId, String gpsNo, String vehicleNo) {
		return gpsBindingDao.judgeGpsNoAndVehicleNoIsExists(tenantId, gpsNo, vehicleNo) == null ? false : true;
	}

}

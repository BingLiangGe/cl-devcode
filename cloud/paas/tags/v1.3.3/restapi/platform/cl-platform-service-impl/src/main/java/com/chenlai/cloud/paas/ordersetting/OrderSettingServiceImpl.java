/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ordersetting;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * Service接口实现
 * 
 * @auther Terry.Zhong
 */
@Service("orderSettingService")
public class OrderSettingServiceImpl implements IOrderSettingService {

	@Autowired
	private IOrderSettingDao orderSettingDao;

	@Override
	public List<IDynamicEntity> findBizField(Integer tenantId, String boCode, String businessType) {

		return orderSettingDao.findBizField(tenantId, boCode, businessType);
	}

	@Override
	public List<IDynamicEntity> findOrderSet(Integer tenantId, String userId) {

		return orderSettingDao.findOrderSet(tenantId, userId);
	}

	@Override
	public void saveOrderSet(Integer tenantId, String userId, List<Map<String, Object>> paramslist) {
		for (Map<String, Object> set : paramslist) {
			int success = 0;
			// 更新语句
			success = orderSettingDao.updateOrderSet(set);
			// 更新语句success ==0表示更新不成功
			if (success == 0) {
				orderSettingDao.saveOrderSet(set);
			}
		}

	}
}
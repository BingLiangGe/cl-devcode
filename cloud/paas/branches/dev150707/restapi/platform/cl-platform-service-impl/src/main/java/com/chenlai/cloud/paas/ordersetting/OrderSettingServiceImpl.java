/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.ordersetting;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizFieldMetaService;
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

	@Autowired
	private IBizFieldMetaService bizFieldMetaService;

	@Override
	public List<IDynamicEntity> findBizField(Integer tenantId, String boCode, String businessType) {
		// 查询业务场景配置字段
		List<IDynamicEntity> list = orderSettingDao.findBizField(tenantId, boCode, businessType);
		if (list == null || list.isEmpty()) {
			return list;
		}

		// 查询该业务对象下的所有业务属性
		List<BizFieldMeta> fieldMetas = bizFieldMetaService.find(tenantId, boCode, 0);
		if (fieldMetas == null || fieldMetas.isEmpty()) {
			return list;
		}

		// 业务属性名称
		String fieldCode = null;
		Iterator<IDynamicEntity> itr = list.iterator();
		Map<String, Object> entity = null;
		while (itr.hasNext()) {
			entity = itr.next();
			fieldCode = (String) entity.get("fieldCode");
			for (BizFieldMeta meta : fieldMetas) {
				if (fieldCode.equals(meta.getFieldCode())) {
					entity.put("fieldName", meta.getFieldName());
					break;
				}
			}
		}

		return list;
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
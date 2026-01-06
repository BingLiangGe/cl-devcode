/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.quote.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.quote.dao.IGroupManageDao;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 客户组接口实现类
 * 
 * @author hardy.cui
 */

@Service("groupManageService")
public class GroupManageServiceImpl implements IGroupManageService {

	@Autowired
	private IGroupManageDao groupManageDao;

	@Override
	public void save(Integer tenantId, String branchCode, List<? extends IDynamicEntity> main) {
		for (int i = 0, len = main.size(); i < len; i++) {
			IDynamicEntity entity = main.get(i);
			Object customerNameObj = entity.get("customerName");
			if (customerNameObj != null && StringUtils.isNotEmpty(customerNameObj.toString())) { // 去掉传过来数据中的[]
				String customerName = customerNameObj.toString();
				customerName = StringUtils.replace(customerName, "[", "");
				customerName = StringUtils.replace(customerName, "]", "");
				customerName = StringUtils.replace(customerName, "\"", "");
				entity.setValue("customerName", customerName);
			}
			entity.setValue("tenantId", tenantId);
			entity.setValue("branchCode", branchCode);

			if (entity.inserted()) {
				groupManageDao.save(entity);
			} else if (entity.updated()) {
				groupManageDao.update(entity);
			} else if (entity.deleted()) {
				groupManageDao.delete(entity);
			}
		}
	}

	@Override
	public List<DynamicEntity> findGroupInfo(Integer tenantId, String branchCode, Object customerName) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);
		params.put("customerName", customerName);
		params.put("branchCode", branchCode);

		List<DynamicEntity> result = groupManageDao.findGroupInfo(params);
		return result;
	}
}

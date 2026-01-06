/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.billsset;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 单据设置Service实现
 * 
 * @author wolf.lang
 */
@Service("billsSetService")
public class BillsSetServiceImpl implements IBillsSetService {

	@Autowired
	private IBillsSetDao billsSetDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public List<IDynamicEntity> findBills(Integer tenantId) throws Exception {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("tenantId", tenantId);

		List<String> fieldNames = new ArrayList<String>();
		fieldNames.add("包装类型");
		fieldNames.add("货物类型");
		fieldNames.add("计费方式");
		fieldNames.add("支付方式");
		fieldNames.add("运输类型");
		fieldNames.add("送货方式");
		fieldNames.add("收货方式");
		fieldNames.add("结算类型");
		params.put("fieldNames", fieldNames);

		List<IDynamicEntity> fields = billsSetDao.findFields(params);
		if ((fields == null || fields.isEmpty()) && tenantId > 0) {
			params.put("tenantId", 0);
			fields = billsSetDao.findFields(params);
		}

		DynamicEntity fieldsEntity = new DynamicEntity();
		for (Map<String, Object> field : fields) {
			fieldsEntity.setValue((String) field.get("fieldCode"), field.get("defaultValue"));
		}
		List<IDynamicEntity> temp = new ArrayList<IDynamicEntity>();
		temp.add(fieldsEntity);

		DynamicEntity entity = new DynamicEntity();
		entity.put("module", "运单录入");
		entity.put("fields", temp);
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		result.add(entity);
		return result;
	}

	@Override
	public void saveBillsSetInfo(Integer tenantId, List<? extends IDynamicEntity> data) {
		IDynamicEntity entity = data.get(0);
		List<IDynamicEntity> fields = entity.getValue("fields");
		for (IDynamicEntity field : fields) {
			Set<String> keySet = field.keySet();
			for (String key : keySet) {
				billsSetDao.update(tenantId, key, field.get(key));
			}
		}
	}

}

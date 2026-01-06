/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.orderimport.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.orderimport.IImportCacheService;

/**
 * 导入操作缓存接口实现
 * 
 * @author infi.wang 2015-10-22
 */
@Service("importCacheService")
public class IImportCacheServiceImpl implements IImportCacheService {

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	// TODO @Cacheable(value = "t:dms_import_lookupdata")会将findAllLookupData的结果集缓存到redis中
	@Override
	public List<Map<String, Object>> findAllLookupData(Integer tenantId, String boCode) throws Exception {
		// 1. 查询该导入对象的所有字段信息
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("boCode", boCode);
		List<IDynamicEntity> allFields = dynamicEntityService.find(tenantId, "bo_bizfieldmeta", paramsMap);
		// 2. 查询不到字段就返回空
		if (CollectionUtils.isEmpty(allFields)) {
			return null;
		}
		// 3. 获得lookup字段的数据集
		List<String> lookupFieldCodes = new ArrayList<String>();
		Map<String, Object> lookupDataMap = new HashMap<String, Object>();
		for (int i = 0, count = allFields.size(); i < count; i++) {
			IDynamicEntity fieldObj = allFields.get(i);
			String fieldCode = (String) fieldObj.get("fieldCode");
			String lookupBoCode = (String) fieldObj.get("lookupSource");

			// lookup字段为空、或者已经查询到数据集，就进行下一次循环
			if (StringUtils.isEmpty(lookupBoCode) || lookupDataMap.containsKey(lookupBoCode))
				continue;

			// 5. 获得lookup的keyfield和namefield
			Map<String, Object> lookupParamsMap = new HashMap<String, Object>();
			lookupParamsMap.put("boCode", lookupBoCode);
			List<IDynamicEntity> lookupObjList = dynamicEntityService.find(tenantId, "bo_bizobjectmeta", lookupParamsMap);
			// 6. 如果找不到lookup对象数据，就执行下一次循环
			if (CollectionUtils.isEmpty(lookupObjList))
				continue;
			// 7. 把lookup字段的code添加到列表中
			lookupFieldCodes.add(fieldCode);
			// 7. 获得lookup的名称字段和主键字段
			String keyField = (String) lookupObjList.get(0).get("keyField");
			String nameField = (String) lookupObjList.get(0).get("nameField");

			// 8. 获得该字段的lookup数据集
			List<IDynamicEntity> lookupData = dynamicEntityService.find(tenantId, lookupBoCode);

			// 9. 设置lookup数据集
			Map<String, Object> lookupMap = new HashMap<String, Object>();
			lookupMap.put("keyField", keyField);
			lookupMap.put("nameField", nameField);
			lookupMap.put("data", lookupData);
			// 10. 将lookup信息添加到最终的map对象中
			lookupDataMap.put(fieldCode, lookupMap);
		}
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("lookupFieldCodes", lookupFieldCodes);
		resultMap.put("lookupDataMap", lookupDataMap);

		List<Map<String, Object>> resultList = new ArrayList<Map<String, Object>>();
		resultList.add(resultMap);
		return resultList;
	}

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service.cachedatafinder;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.chenlai.cloud.paas.bizcache.service.ICacheDataFinder;
import com.chenlai.cloud.paas.bizcache.service.SpecificBizObjectName;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 业务对象缓存数据查询
 *
 * @author Tony.Tong
 */
public class BizObjectCacheFinder implements ICacheDataFinder {

	private static final String BOCODE = "boCode";

	private static final String FIELDS = "fields";

	private static final String QUERY_FIELDS = "queryFields";

	private static final String FIELD_TYPE = "fieldType";

	@Override
	public List<IDynamicEntity> findCacheData(Integer tenantId, String boCode, String includeFields, String excludeFields,
			IDynamicEntityService dynamicEntityService) {
		try {
			List<IDynamicEntity> result = dynamicEntityService.find(tenantId, SpecificBizObjectName.BIZOBJECTMETA);
			List<IDynamicEntity> fields = dynamicEntityService.find(tenantId, SpecificBizObjectName.BIZFIELDMETA);
			if (fields == null || fields.size() == 0) {
				return result;
			}
			IDynamicEntity fldObj;
			String findBoCode, preBoCode = null;
			List<IDynamicEntity> boFields = null;
			List<IDynamicEntity> boQueryFields = null;
			IDynamicEntity boObjMeta;
			// 循环遍历字段对象列表，并分拆字段对象到相应的业务对象中
			for (int i = 0, len = fields.size(); i < len; i++) {
				fldObj = fields.get(i);
				findBoCode = fldObj.getValue(BOCODE);
				if (preBoCode == null || !findBoCode.equalsIgnoreCase(preBoCode)) {
					boFields = new ArrayList<IDynamicEntity>();
					boQueryFields = new ArrayList<IDynamicEntity>();
					boObjMeta = getBizObjectMeta(result, findBoCode);
					if (boObjMeta != null) {
						boObjMeta.setValue(FIELDS, boFields);
						boObjMeta.setValue(QUERY_FIELDS, boQueryFields);
					}
					preBoCode = findBoCode;
				}
				Integer fieldType = fldObj.getValue(FIELD_TYPE);
				if (fieldType == null || fieldType == 0) { // 业务字段
					boFields.add(fldObj);
				} else { // 查询条件字段
					boQueryFields.add(fldObj);
				}
			}
			return result;
		} catch (SQLException e) {
			throw new CLException(e);
		}
	}

	private IDynamicEntity getBizObjectMeta(List<IDynamicEntity> bizObjectMetas, String boCode) {
		IDynamicEntity bizObjectMeta;
		String findBoCode;
		for (int i = 0, len = bizObjectMetas.size(); i < len; i++) {
			bizObjectMeta = bizObjectMetas.get(i);
			findBoCode = bizObjectMeta.getValue(BOCODE);
			if (boCode.equalsIgnoreCase(findBoCode)) {
				return bizObjectMeta;
			}
		}
		return null;
	}
}

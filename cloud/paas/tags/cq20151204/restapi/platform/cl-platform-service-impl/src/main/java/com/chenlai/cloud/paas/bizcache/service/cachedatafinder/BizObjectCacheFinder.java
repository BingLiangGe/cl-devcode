/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service.cachedatafinder;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.bizcache.entity.CacheConfig;
import com.chenlai.cloud.paas.bizcache.service.ICacheDataFinder;
import com.chenlai.cloud.paas.bizcache.service.SpecificBizObjectName;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 业务对象缓存数据查询
 *
 * @author Tony.Tong
 */
public class BizObjectCacheFinder implements ICacheDataFinder {

	/**
	 * 业务对象属性
	 */
	private static final String BOCODE = "boCode";

	/**
	 * 租户ID属性
	 */
	private static final String TENANT_ID = "tenantId";

	/**
	 * 业务字段
	 */
	private static final String FIELDS = "fields";

	/**
	 * 查询字段
	 */
	private static final String QUERY_FIELDS = "queryFields";

	/**
	 * 字段类型
	 */
	private static final String FIELD_TYPE = "fieldType";

	@Override
	public List<IDynamicEntity> findCacheData(Integer tenantId, String boCode, String branchCode, List<CacheConfig> cacheConfigs,
			IDynamicEntityService dynamicEntityService) {
		try {
			// 查找当前租户配置的业务对象信息
			List<IDynamicEntity> result = dynamicEntityService.find(tenantId, SpecificBizObjectName.BIZOBJECTMETA);

			// 当前租户现有的业务对象列表
			Map<String, String> bocodeMap = this.getBoCodeMap(result);

			// 查找当前租户配置的业务对象属性信息
			List<IDynamicEntity> fields = dynamicEntityService.find(tenantId, SpecificBizObjectName.BIZFIELDMETA);

			// 当前租户现有的属性对象列表
			Map<String, String> fieldMap = this.getBoCodeMap(fields);

			// 缺失业务对象的业务对象
			List<String> bocodeList = this.getLostBoCodeList(cacheConfigs, bocodeMap);

			// 缺失业务字段的业务对象
			List<String> fieldList = this.getLostBoCodeList(cacheConfigs, fieldMap);

			// 把缺失的业务对象从租户为0的数据中补上
			List<IDynamicEntity> temp = this.getBizMetaList(tenantId, SpecificBizObjectName.BIZOBJECTMETA, bocodeList, dynamicEntityService);
			if (temp.size() > 0 && result != null) {
				result.addAll(temp);
			}

			// 把缺失的业务属性从租户为0的数据中补上
			temp = this.getBizMetaList(tenantId, SpecificBizObjectName.BIZFIELDMETA, fieldList, dynamicEntityService);
			if (temp.size() > 0 && fields != null) {
				fields.addAll(temp);
			}

			// 如果业务字段为空时，直接返回
			if (fields == null || fields.size() == 0) {
				return result;
			}

			// 把业务属性合并到业务对象中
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
				if (fieldType == null || fieldType == 0) {
					// 业务字段
					boFields.add(fldObj);
				} else {
					// 查询条件字段
					boQueryFields.add(fldObj);
				}
			}

			return result;
		} catch (SQLException e) {
			throw new CLException(e);
		}
	}

	/**
	 * 返回缺失的业务对象、业务字段列表
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param bocodes 缺失的业务对象编码集合
	 * @return
	 */
	private List<IDynamicEntity> getBizMetaList(Integer tenantId, String boCode, List<String> bocodes, IDynamicEntityService dynamicEntityService)
			throws SQLException {
		// 结果集
		List<IDynamicEntity> list = new ArrayList<IDynamicEntity>();
		if (tenantId == 0 || bocodes.size() == 0) {
			return list;
		}

		// 查找租户为0业务对象信息
		List<IDynamicEntity> entities = dynamicEntityService.find(0, boCode);
		if (entities == null || entities.size() == 0) {
			return list;
		}

		// 业务对象编码
		String bocode = null;
		IDynamicEntity dynamicEntity = null;
		for (String string : bocodes) {
			for (IDynamicEntity entity : entities) {
				bocode = entity.getValue(BOCODE);
				if (string.equals(bocode)) {
					dynamicEntity = new DynamicEntity(entity);
					dynamicEntity.setValue(TENANT_ID, tenantId);
					list.add(dynamicEntity);
				}
			}
		}

		return list;
	}

	/**
	 * 从当前租户所有的业务属性、业务字段中取出业务对象编码
	 *
	 * @param entities 当前租户所有的业务对象、业务字段列表
	 * @return Map<string, string>,其中key与value皆为业务对象编码
	 */
	private Map<String, String> getBoCodeMap(List<IDynamicEntity> entities) {
		// 当前租户现有的业务字段列表
		Map<String, String> map = new HashMap<String, String>();
		if (entities == null || entities.size() == 0) {
			return map;
		}

		// 业务对象编码
		String bocode = null;
		for (IDynamicEntity entity : entities) {
			bocode = entity.getValue(BOCODE);
			if (!map.containsKey(bocode)) {
				map.put(bocode, bocode);
			}
		}

		return map;
	}

	/**
	 * 从当前租户所有的缓存配置中查找缺失的业务对象编码
	 *
	 * @param cacheConfigs 缓存配置列表
	 * @param map 现有的业务对象编码
	 * @return List<String>,其中T为业务对象编码
	 */
	private List<String> getLostBoCodeList(List<CacheConfig> cacheConfigs, Map<String, String> map) {
		// 缺失的业务对象编码列表
		List<String> list = new ArrayList<String>();
		if (cacheConfigs == null || cacheConfigs.size() == 0) {
			return list;
		}

		// 业务对象编码
		String bocode = null;
		for (CacheConfig cacheConfig : cacheConfigs) {
			bocode = cacheConfig.getBoCode();
			if (!map.containsKey(bocode) && !list.contains(bocode)) {
				list.add(bocode);
			}
		}

		return list;
	}

	/**
	 * 根据业务对象编码查找业务对象
	 *
	 * @param bizObjectMetas 所有业务对象实体
	 * @param boCode 业务对象编码
	 * @return
	 */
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

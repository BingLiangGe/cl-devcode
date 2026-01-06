/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.log.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import com.chenlai.cloud.paas.bizlog.IBizLogDao;
import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;

/**
 * 将日志中的ID、CODE转义成显示的名称
 * 
 * @author jerry.chen
 */
public class TranslateLogKeyField2NameFieldJob {

	@Autowired
	private IBizLogDao bizLogDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IBizObjectMetaService bizObjectMetaService;

	public void excute() {

		// 在日志明细表查找出未被翻译的字段
		List<Map<String, Object>> boentityList = bizLogDao.findLogBoCode();

		// 枚举的类型字段
		List<Map<String, Object>> enumvalues = bizLogDao.findEnumvalues();

		for (Map<String, Object> iDynamicEntity : boentityList) {

			Integer logId = (Integer) iDynamicEntity.get("logId");
			Integer tenantId = (Integer) iDynamicEntity.get("tenantId");
			String boCode = (String) iDynamicEntity.get("boCode");
			String fieldCode = (String) iDynamicEntity.get("fieldCode");
			String fieldValue = (String) iDynamicEntity.get("fieldValue");
			String oldValue = (String) iDynamicEntity.get("oldValue");

			// 先找出枚举类型的字段
			for (Map<String, Object> map : enumvalues) {
				String objectBocode = (String) map.get("bocode");
				String enumcode = (String) map.get("enumcode");
				String enumvalue = (String) map.get("enumvalue");
				Integer tId = (Integer) map.get("tenantid");

				if (fieldCode.equals(objectBocode) && fieldValue.equals(enumcode) && tenantId.equals(tId)) {
					bizLogDao.update(logId, tenantId, boCode, fieldCode, enumvalue);
				}
				if (fieldCode.equals(objectBocode) && oldValue.equals(enumcode) && tenantId.equals(tId)) {
					bizLogDao.updateOld(logId, tenantId, boCode, fieldCode, enumvalue);
				}
				continue;
			}

			// 查找出表名
			Map<String, Object> tableMap = bizLogDao.findLookupSource(tenantId, boCode, fieldCode);
			if ((tableMap == null || tableMap.isEmpty()) && tenantId > 0) {
				tableMap = bizLogDao.findLookupSource(0, boCode, fieldCode);
			}
			if (tableMap == null || tableMap.isEmpty()) {
				continue;
			}

			// fieldCode对应的业务对象名称
			String realSource = (String) tableMap.get("realSource");
			if (realSource == null || "".equals(realSource)) {
				continue;
			}

			// 查找出bo_object表对应的字段
			Map<String, Object> fieldMap = bizLogDao.findFieldName(tenantId, realSource);
			if ((fieldMap == null || fieldMap.isEmpty()) && tenantId > 0) {
				fieldMap = bizLogDao.findFieldName(0, realSource);
			}
			if ((fieldMap == null || fieldMap.isEmpty())) {
				continue;
			}

			String keyfield = (String) fieldMap.get("keyfield");
			String codefield = (String) fieldMap.get("codefield");
			String namefield = (String) fieldMap.get("namefield");

			// 查找出bo_object中存储的数据库名称
			BizObjectMeta bizObjectMeta = bizObjectMetaService.find(tenantId, realSource);
			StringBuffer tableName = new StringBuffer();
			if (bizObjectMeta != null && bizObjectMeta.getDbschema() != null && !"".equals(bizObjectMeta.getDbschema())) {
				tableName.append(bizObjectMeta.getDbschema()).append(".");
			}
			tableName.append(realSource);

			// 判断表中是否有租户ID
			List<Map<String, Object>> allFieldMapList = bizLogDao.findAllFieldValue(tableName.toString(), keyfield.toLowerCase(),
					codefield.toLowerCase(), fieldValue);

			Map<String, Object> fieldValueMap = null;

			for (Map<String, Object> map : allFieldMapList) {
				Object tId = map.get("tenantid");
				if (tId != null) {
					fieldValueMap = bizLogDao.findFieldValuebytenantId(tenantId, tableName.toString(), keyfield.toLowerCase(),
							codefield.toLowerCase(), namefield.toLowerCase(), fieldValue);
				} else {
					fieldValueMap = bizLogDao.findFieldValue(tableName.toString(), keyfield.toLowerCase(), codefield.toLowerCase(),
							namefield.toLowerCase(), fieldValue);
				}
			}

			if (fieldValueMap != null) {
				String name = (String) fieldValueMap.get("name");
				bizLogDao.update(logId, tenantId, boCode, fieldCode, name);
			}

			Map<String, Object> fieldOldValueMap = null;

			for (Map<String, Object> map : allFieldMapList) {
				Object tId = map.get("tenantid");
				if (tId != null) {
					fieldOldValueMap = bizLogDao.findFieldValuebytenantId(tenantId, tableName.toString(), keyfield.toLowerCase(),
							codefield.toLowerCase(), namefield.toLowerCase(), oldValue);
				} else {
					fieldOldValueMap = bizLogDao.findFieldValue(tableName.toString(), keyfield.toLowerCase(), codefield.toLowerCase(),
							namefield.toLowerCase(), oldValue);
				}
			}

			if (fieldOldValueMap != null) {
				String oldname = (String) fieldOldValueMap.get("name");
				bizLogDao.updateOld(logId, tenantId, boCode, fieldCode, oldname);
			}
		}
	}
}

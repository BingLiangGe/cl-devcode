/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.dataimport.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.dataimport.dao.IImportTemplateDao;
/**
 * 订单导入设置服务实现类
 * 
 * @author Lance.Lin
 */
@Service("importMapperService")
public class ImportMapperServiceImpl implements IImportMapperService {

	@Autowired
	private IImportTemplateDao importTemplateDao;

	@Override
	public List<IDynamicEntity> findImportMapper(Integer tenantId, String boCode, String addfield1, String addfield2, String addfield3) {
		return importTemplateDao.findImportTemplate(tenantId, boCode, addfield1, addfield2, addfield3);
	}

	@Override
	public void saveImportMapper(String addfield1, String addfield2, String addfield3, Integer tenantId, String boCode,
			List<? extends IDynamicEntity> tableData) {

		List<IDynamicEntity> excelHeads = findImportMapper(tenantId, boCode, addfield1, addfield2, addfield3);
		for (int i = 0, len = tableData.size(); i < len; i++) {
			IDynamicEntity entity = tableData.get(i);
			List<IDynamicEntity> importMappers = entity.getValue("importMapper");
			for (int j = 0; j < importMappers.size(); j++) {
				Map<String, Object> importMapper = importMappers.get(j);
				Object importHeader = importMapper.get("importHeader");
				// 查询新插入的模版ID
				if (importHeader != null) {
					for (int e = 0; e < excelHeads.size(); e++) {
						Map<String, Object> excelHead = excelHeads.get(e);
						Integer importId = Integer.parseInt(excelHead.get("importId").toString());
						entity.put("importId", importId);
					}
					entity.put("tenantId", tenantId);
					entity.put("fieldCode", importMapper.get("fieldCode"));
					entity.put("importHeader", importHeader);
					importTemplateDao.insertImportMapper(entity);
				}
			}
		}
	}
}

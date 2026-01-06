/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.dataimport.service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.util.CSVUtil;
import com.chenlai.cloud.paas.common.util.ExcelUtil;
import com.chenlai.cloud.paas.dataimport.dao.IImportTemplateDao;

/**
 * 订单导入设置服务实现类
 * 
 * @author Lance.Lin
 */
@Service("importTemplateService")
public class ImportTemplateServiceImpl implements IImportTemplateService {

	@Autowired
	private IImportTemplateDao importTemplateDao;

	@Override
	public List<IDynamicEntity> findImportTemplate(Integer tenantId, String boCode, String addfield0, String addfield1, String addfield2) {
		return importTemplateDao.findImportTemplate(tenantId, boCode, addfield0, addfield1, addfield2);
	}

	@Override
	public List<Map<String, Object>> importTemplate(String fileName, InputStream in) throws Exception {

		// 获得解析的Excel的数据
		List<String> headerList = new ArrayList<String>();

		if (StringUtils.isNotEmpty(fileName)) {
			String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
			if ("csv".equals(fileType.toLowerCase())) {
				headerList = CSVUtil.getCSVHead(in, "GBK");
			} else {
				headerList = ExcelUtil.getHeader(in);
			}
		}

		List<Map<String, Object>> importTemplateList = new ArrayList<Map<String, Object>>();
		for (int j = 0; j < headerList.size(); j++) {
			Map<String, Object> headNameMap = new HashMap<String, Object>();
			headNameMap.put("headerName", headerList.get(j));
			importTemplateList.add(headNameMap);
		}

		return importTemplateList;
	}

	@Override
	public boolean saveImportTemplate(String addfield0, String addfield1, String addfield2, Integer tenantId, String boCode,
			List<? extends IDynamicEntity> tableData) {

		List<IDynamicEntity> importTemplates = findImportTemplate(tenantId, boCode, addfield0, addfield1, addfield2);
		for (int i = 0, len = tableData.size(); i < len; i++) {
			IDynamicEntity entity = tableData.get(i);
			List<IDynamicEntity> importMappers = entity.getValue("importMapper");
			for (int j = 0; j < importMappers.size(); j++) {
				for (int e = 0; e < importTemplates.size(); e++) {
					Map<String, Object> importTemplate = importTemplates.get(e);
					if (importTemplate.get("importId") != null) {

						Integer importId = Integer.parseInt(importTemplate.get("importId").toString());
						// 删除原数据
						importTemplateDao.deleteImportMapper(tenantId, importId);
						importTemplateDao.deleteImportTemplate(tenantId, addfield0, addfield1, addfield2, boCode);
					}
				}
			}
		}

		// 插入一行新数据
		importTemplateDao.insertImportTemplate(tenantId, boCode, addfield0, addfield1, addfield2);
		return true;
	}
}

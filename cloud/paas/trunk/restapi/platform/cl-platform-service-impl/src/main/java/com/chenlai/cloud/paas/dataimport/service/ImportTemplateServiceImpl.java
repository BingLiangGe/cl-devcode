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
		List<Object> headerList = new ArrayList<Object>();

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
	public boolean saveImportTemplate(String addfield0, String addfield1, String addfield2, Integer tenantId, String boCode) {
		// 1. 通过业务编码查询模板id
		Integer importId = findImportTemplateId(tenantId, boCode, addfield0, addfield1, addfield2);
		// 2. 如果没有查到模板就新增模板
		if (importId == null) {
			// 插入一行新数据
			importTemplateDao.insertImportTemplate(tenantId, boCode, addfield0, addfield1, addfield2);
		}
		return true;
	}

	@Override
	public Integer findImportTemplateId(Integer tenantId, String boCode, String addfield0, String addfield1, String addfield2) {
		return importTemplateDao.findImportTemplateId(tenantId, boCode, addfield0, addfield1, addfield2);
	}

	@Override
	public List<IDynamicEntity> findImportFieldCodes(Integer tenantId, String boCode) {
		List<IDynamicEntity> list = importTemplateDao.findImportFieldCodes(tenantId, boCode);
		if ((list == null || list.isEmpty()) && tenantId > 0) {
			list = importTemplateDao.findImportFieldCodes(0, boCode);
		}

		return list;
	}

	@Override
	public List<IDynamicEntity> findImportTemplateAll(Integer tenantId, String boCode) {
		return importTemplateDao.findImportTemplateAll(tenantId, boCode);
	}
}

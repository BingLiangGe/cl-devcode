/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.export;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;

/**
 * 数据导出模板维护的业务处理实现
 * 
 * @author arvin.yang
 */
@Service("exportTemplateService")
public class ExportTemplateServiceImpl implements IExportTemplateService {

	Logger log = LoggerFactory.getLogger(ExportTemplateServiceImpl.class);

	@Autowired
	private IExportTemplatetDao exportTempletDao;

	@Autowired
	private IBizObjectMetaService bizObjectMetaService;

	@Override
	public List<ExportTemplate> findTemplatetName(String boCode, Integer tenantId, String owner) {
		return exportTempletDao.findTemplateName(boCode, tenantId, owner);
	}

	@Override
	public void addExportTemplate(List<ExportTemplate> insertRows, Integer tenantId, Integer ownerType, String owner, String boCode,
			String templateName) {
		// 查询bocode的信息
		String productCode = null;
		BizObjectMeta bizObjectMeta = bizObjectMetaService.find(tenantId, boCode);
		if (bizObjectMeta != null) {
			productCode = bizObjectMeta.getProductCode();
		}

		for (ExportTemplate exportTemplate : insertRows) {
			exportTemplate.setTenantId(tenantId);
			exportTemplate.setBoCode(boCode);
			exportTemplate.setOwner(owner);
			exportTemplate.setOwnerType(ownerType);
			exportTemplate.setTemplateName(templateName);
			exportTemplate.setProductCode(productCode);
			exportTempletDao.addExportTemplateField(exportTemplate);
			if (log.isInfoEnabled()) {
				log.info("保存模板字段：【" + exportTemplate.getTemplateName() + "." + exportTemplate.getFieldCode() + "】 成功！");
			}
		}

	}

	@Override
	public void updateExportTemplate(List<ExportTemplate> insertRows, String boCode, Integer tenantId, Integer ownerType, String owner,
			String templateName) {
		exportTempletDao.deleteExportTemplate(tenantId, ownerType, owner, templateName);
		this.addExportTemplate(insertRows, tenantId, ownerType, owner, boCode, templateName);
	}
}

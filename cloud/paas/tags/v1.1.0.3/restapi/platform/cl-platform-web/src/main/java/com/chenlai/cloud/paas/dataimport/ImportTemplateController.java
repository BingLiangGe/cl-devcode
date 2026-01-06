/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.dataimport;

import java.io.InputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.Plupload;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.PluploadUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.dataimport.service.IImportMapperService;
import com.chenlai.cloud.paas.dataimport.service.IImportTemplateService;

/**
 * 出库订单信息导入控制器
 * 
 * @author Lance.Lin
 */
@RestController
@RequestMapping(value = "/dataimport")
public class ImportTemplateController {

	@Autowired
	private IImportTemplateService importTemplateService;

	@Autowired
	private IImportMapperService importMapperService;

	// 上传路径定义
	public static final String FileDir = "/uploadfile/";

	/**
	 * 导入模版
	 *
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/findimportheader", method = RequestMethod.POST)
	public List<Map<String, Object>> importTemplate(Plupload plupload, HttpServletRequest request) throws Exception {
		plupload.setRequest(request);
		String fileName = plupload.getName();
		InputStream in = PluploadUtil.uploadStream(plupload);
		return importTemplateService.importTemplate(fileName, in);
	}

	/**
	 * 保存模版
	 *
	 * @param entity
	 * @param request
	 * @throws SQLException
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity saveImportTemplate(@RequestBody DynamicExchangeEntity entity, HttpServletRequest request) throws SQLException {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<? extends IDynamicEntity> main = entity.getMain();
		String addField0 = "";
		String addField1 = "";
		String addField2 = "";
		String boCode = null;
		for (int i = 0, len = main.size(); i < len; i++) {
			IDynamicEntity entitys = main.get(i);
			if (entitys.get("addField0") != null) {
				addField0 = entitys.get("addField0").toString();
			}
			if (entitys.get("addField1") != null) {
				addField1 = entitys.get("addField1").toString();
			}
			if (entitys.get("addField2") != null) {
				addField2 = entitys.get("addField2").toString();
			}
			boCode = entitys.get("boCode").toString();
		}

		boolean saveImportTemplate = importTemplateService.saveImportTemplate(addField0, addField1, addField2, sessionUser.getTenantId(), boCode,
				main);
		if (saveImportTemplate) {
			importMapperService.saveImportMapper(addField0, addField1, addField2, sessionUser.getTenantId(), boCode, main);
		}

		List<IDynamicEntity> data = new ArrayList<IDynamicEntity>();
		entity.setMain(data);
		return entity;
	}

	/**
	 * 查询表头
	 *
	 * @param request
	 * @param entity
	 * @return
	 * @throws SQLException
	 */
	@RequestMapping(value = "/findimporttemplate", method = RequestMethod.POST)
	public DynamicExchangeEntity findImportTemplate(HttpServletRequest request, @RequestBody DynamicExchangeEntity entity) throws SQLException {

		Map<String, Object> criteria = entity.getSimpleCriteria();
		String addField0 = "";
		String addField1 = "";
		String addField2 = "";
		if (criteria.get("addField0") != null) {
			addField0 = criteria.get("addField0").toString();
		}
		if (criteria.get("addField1") != null) {
			addField0 = criteria.get("addField1").toString();
		}
		if (criteria.get("addField2") != null) {
			addField0 = criteria.get("addField2").toString();
		}
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		List<IDynamicEntity> importTemplates = importTemplateService.findImportTemplate(sessionUser.getTenantId(), criteria.get("boCode").toString(),
				addField0, addField1, addField2);
		List<IDynamicEntity> resultList = new ArrayList<IDynamicEntity>();
		DynamicEntity row = new DynamicEntity();
		row.setValue("importMapper", importTemplates);
		for (int i = 0; i < importTemplates.size(); i++) {
			Map<String, Object> importTemplate = importTemplates.get(i);
			row.setValue("importId", importTemplate.get("importId"));
			row.setValue("tenantId", importTemplate.get("tenantId"));
			row.setValue("boCode", importTemplate.get("boCode"));
		}
		row.setValue("importMapper", importTemplates);
		resultList.add(row);
		entity.setMain(resultList);
		return entity;
	}
}

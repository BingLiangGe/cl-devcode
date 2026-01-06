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
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.PluploadUtil;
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
	public DynamicExchangeEntity saveImportTemplate(@RequestBody DynamicExchangeEntity entity) throws SQLException {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<? extends IDynamicEntity> main = entity.getMain();
		String addField0 = null;
		String addField1 = null;
		String addField2 = null;
		String boCode = null;
		for (int i = 0, len = main.size(); i < len; i++) {
			IDynamicEntity entitys = main.get(i);
			Object addFieldZero = entitys.get("addField0");
			Object addFieldOne = entitys.get("addField1");
			Object addFieldTwo = entitys.get("addField2");
			if (addFieldZero != null) {
				addField0 = addFieldZero.toString();
			}
			if (addFieldOne != null) {
				addField1 = addFieldOne.toString();
			}
			if (addFieldTwo != null) {
				addField2 = addFieldTwo.toString();
			}
			boCode = entitys.get("boCode").toString();
		}

		boolean saveImportTemplate = importTemplateService.saveImportTemplate(addField0, addField1, addField2, tenantId, boCode);

		if (saveImportTemplate) {
			importMapperService.saveImportMapper(addField0, addField1, addField2, tenantId, boCode, main);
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
	public DynamicExchangeEntity findImportTemplate(@RequestBody DynamicExchangeEntity entity) throws SQLException {

		Map<String, Object> criteria = entity.getSimpleCriteria();
		String addField0 = null;
		String addField1 = null;
		String addField2 = null;

		Object addFieldZero = criteria.get("addField0");
		Object addFieldOne = criteria.get("addField1");
		Object addFieldTwo = criteria.get("addField2");
		if (addFieldZero != null) {
			addField0 = addFieldZero.toString();
		}
		if (addFieldOne != null) {
			addField1 = addFieldOne.toString();
		}
		if (addFieldTwo != null) {
			addField2 = addFieldTwo.toString();
		}
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<IDynamicEntity> importTemplates = importTemplateService.findImportTemplate(tenantId, criteria.get("boCode").toString(), addField0,
				addField1, addField2);
		List<IDynamicEntity> resultList = new ArrayList<IDynamicEntity>();
		DynamicEntity row = new DynamicEntity();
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

	/**
	 * 
	 * 查询模板列头信息
	 *
	 * @param entity 动态实体对象
	 * @return 返回模板列头信息
	 * @author infi.wang 2015-09-29
	 */
	@RequestMapping(value = "/fieldcodes/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findImportFieldCodes(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> criteria = entity.getSimpleCriteria();
		String boCode = (String) criteria.get("boCode");
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<IDynamicEntity> fieldCods = importTemplateService.findImportFieldCodes(tenantId, boCode);
		entity.setMain(fieldCods);
		return entity;
	}

	/**
	 * 
	 * 查询所有客户显示的模板id信息
	 *
	 * @param entity 动态实体对象
	 * @return 返回所有客户显示的模板id信息
	 * @author infi.wang 2015-09-29
	 */
	@RequestMapping(value = "/template/all/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findImportTemplateAll(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> criteria = entity.getSimpleCriteria();
		String boCode = (String) criteria.get("boCode");
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<IDynamicEntity> templates = importTemplateService.findImportTemplateAll(tenantId, boCode);
		entity.setMain(templates);
		return entity;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.waybill;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.MapUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IBizFieldMetaService;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.bizobject.service.IViewBizFieldMetaService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.Plupload;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.PluploadUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.tms.customer.entity.Customer;

/**
 * 运单信息导入控制器
 * 
 * @author Wolf.lang
 */
@RestController
@RequestMapping(value = "/waybill/orderset")
public class WayBillSetController {

	@Autowired
	private IOrderImportSetService orderImportSetService;

	@Autowired
	private IBizFieldMetaService bizFieldMetaService;

	@Autowired
	private IBizObjectMetaService bizObjectMetaService;

	@Autowired
	private IViewBizFieldMetaService viewBizFieldMetaService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IWayBillService wayBillService;

	// 上传路径定义
	public static final String FileDir = "/uploadfile/";

	/**
	 * 导入模版
	 * 
	 * @param request
	 * @return
	 * @throws IOException
	 */
	@RequestMapping(value = "/import", method = RequestMethod.POST)
	public boolean importTemplate(Plupload plupload, HttpServletRequest request) throws IOException {
		plupload.setRequest(request);
		String fileName = plupload.getName();
		InputStream in = PluploadUtil.uploadStream(plupload);

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		String customerId = request.getParameter("customerId");
		String orderType = request.getParameter("orderType");

		return orderImportSetService.importTemplate(fileName, in, sessionUser.getTenantId(), customerId, orderType);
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

		Map<String, Object> extraInfo = entity.getExtraInfo();
		if (MapUtils.isNotEmpty(extraInfo)) {
			Integer customerId = Integer.valueOf(extraInfo.get("customerId").toString());
			Integer orderType = Integer.valueOf(extraInfo.get("orderType").toString());
			Integer tenantId = sessionUser.getTenantId();
			Integer userId = Integer.valueOf(sessionUser.getUserId());
			orderImportSetService.saveImportTemplate(customerId, orderType, tenantId, userId, entity.getMain());
		}
		List<IDynamicEntity> data = new ArrayList<IDynamicEntity>();
		entity.setMain(data);
		return entity;
	}

	/**
	 * 查询模版
	 * 
	 * @param request
	 * @return
	 * @throws SQLException
	 */
	@RequestMapping(value = "/find-template", method = RequestMethod.POST)
	public DynamicExchangeEntity queryTemplate(HttpServletRequest request) throws SQLException {
		String customerId = request.getParameter("customerId");
		String orderType = request.getParameter("orderType");

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		List<OrderImportSet> orderImportSets = orderImportSetService.findTemplateList(customerId, orderType, sessionUser.getTenantId());
		entity.setMain(orderImportSets);
		return entity;
	}

	/**
	 * 查询客户
	 * 
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/find-customers", method = RequestMethod.POST)
	public DynamicExchangeEntity findCustomers(HttpServletRequest request) {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		List<Customer> customers = orderImportSetService.findCustomers(sessionUser);

		entity.setMain(customers);
		return entity;
	}

	@RequestMapping(value = "/match", method = RequestMethod.POST)
	public DynamicExchangeEntity match(HttpServletRequest request, @RequestParam Integer customerId) throws SQLException {
		String orderType = request.getParameter("orderType");

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		entity = orderImportSetService.match(entity, customerId, orderType, sessionUser.getTenantId());
		return entity;
	}

	@RequestMapping(value = "/find-excelhead", method = RequestMethod.POST)
	public DynamicExchangeEntity findExcelHead(HttpServletRequest request, @RequestBody DynamicExchangeEntity entity1) {
		Map<String, Object> criteria = entity1.getSimpleCriteria();
		Integer customerId = Integer.valueOf(criteria.get("customerId").toString());
		String orderType = (String) criteria.get("orderType");

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		entity = orderImportSetService.findExcelHead(entity, sessionUser.getTenantId(), customerId, orderType);
		return entity;
	}
}

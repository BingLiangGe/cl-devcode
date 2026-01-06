/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.waybill;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.entity.ViewBizFieldMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizFieldMetaService;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.bizobject.service.IViewBizFieldMetaService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.Plupload;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.PluploadUtil;
import com.chenlai.cloud.paas.customer.Customer;

/**
 * 运单信息导入控制器
 *
 * @author Wolf.lang
 */
@RestController
@RequestMapping(value = "/waybill/import")
public class WayBillImportController {

	private static Logger logger = LoggerFactory.getLogger(WayBillImportController.class);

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
	 *
	 * 获得当前客户的导入模版
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/find-template", method = RequestMethod.POST)
	public StaticExchangeEntity<ViewBizFieldMeta> findWaybillImportTemplate(Integer customerId, Integer showErrorMsg) {
		// 返回结果
		StaticExchangeEntity<ViewBizFieldMeta> result = new StaticExchangeEntity<ViewBizFieldMeta>();

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 是否在表头显示错误提示
		boolean flag = true;
		if (showErrorMsg != null && 0 == showErrorMsg) {
			flag = false;
		}

		// 暂存各个结果数据
		Map<String, List<ViewBizFieldMeta>> entities = new HashMap<String, List<ViewBizFieldMeta>>();

		// 获得动态模版的数据
		List<ViewBizFieldMeta> rows = orderImportSetService.createWaybillDS(tenantId, customerId, flag);

		// 读取运单费用字段定义的列表
		entities.put("waybillImport", rows);

		result.setExtraEntities(entities);

		return result;
	}

	/**
	 *
	 * 导入Excel数据
	 *
	 * @param plupload
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/excel", method = RequestMethod.POST)
	public DynamicExchangeEntity importExcelData(Plupload plupload, HttpServletRequest request) throws Exception {
		plupload.setRequest(request);
		String fileName = plupload.getName();
		InputStream in = PluploadUtil.uploadStream(plupload);

		String customerIdStr = request.getParameter("customerId");
		Integer customerId = null;
		if (StringUtils.isNotEmpty(customerIdStr)) {
			customerId = Integer.valueOf(customerIdStr);
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		List<DynamicEntity> result = orderImportSetService.importWayBill(in, fileName, tenantId, customerId, branchCode);
		for (int i = 0, len = result.size(); i < len; i++) { // 标记是否存在错误信息，校验保存的时候需要用到
			Object errMsg = result.get(i).getValue("errMsg");
			if (errMsg != null && StringUtils.isNotEmpty(errMsg.toString())) {
				entity.setErrorMessage(MessageHelper.getMessage("t1021"));
				break;
			}
		}
		entity.setMain(result);

		return entity;
	}

	/**
	 *
	 * 提交
	 *
	 * @param plupload
	 * @param request
	 * @return
	 * @throws IllegalStateException
	 * @throws IOException
	 */
	@RequestMapping(value = "/submit", method = RequestMethod.POST)
	public DynamicExchangeEntity submitWaybillImportInfo(@RequestBody DynamicExchangeEntity entity) {
		try {
			// 得到登录用户的信息
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();
			String branchCode = userSession.getBranchCode();
			Integer userId = userSession.getUserId();

			// saveType 1:保存运单信息 2:保存客户信息
			String saveType = "1";
			// sendSms 0:不发送提货密码 1:发送提货密码
			String sendSms = "0";

			// 判断保存类型
			if (saveType != null && "1".equals(saveType)) {
				// 业务对象编码
				String wayBillCode = "wb_waybill";
				String goodsCode = "wb_waybillgoods";
				String feeCode = "wb_waybillfee";
				String childBillCode = "wb_waybillchildbills";

				// 保存运单信息
				wayBillService.saveImportWayBill(tenantId, userId, branchCode, wayBillCode, goodsCode, feeCode, childBillCode, sendSms, entity);
			}
		} catch (SQLException e) {
			logger.error("保存运单信息出错:", e);
			e.printStackTrace();
		}
		entity.setMain(new ArrayList<IDynamicEntity>());
		return entity;
	}

	/**
	 * 查询客户
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/find-customers", method = RequestMethod.POST)
	public DynamicExchangeEntity findCustomers() {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		List<Customer> customers = orderImportSetService.findCustomers(userSession);

		entity.setMain(customers);
		return entity;
	}
}

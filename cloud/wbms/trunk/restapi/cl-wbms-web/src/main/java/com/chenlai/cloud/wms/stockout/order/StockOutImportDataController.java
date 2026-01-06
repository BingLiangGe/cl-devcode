/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.orderimport.IImportService;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderService;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutImportDataService;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderService;

/**
 * 出库订单Controller
 *
 * @author swing.luo
 */
@RestController
@RequestMapping("/stockout/importdata")
public class StockOutImportDataController {
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IStockOutImportDataService stockOutImportDataService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IStockOutOrderService stockOutOrderService;

	@Autowired
	private IStockInOrderService stockInOrderService;

	@Autowired
	private IImportService importService;

	/**
	 *
	 * 导入Excel数据
	 *
	 * @param plupload 导入的文件
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/uploadfile", method = RequestMethod.POST)
	public List<DynamicEntity> importExcelData(@RequestBody Map<String, Object> condition) throws Exception {

		Object importIdObj = condition.get("importId");
		Integer importId = null;
		if (importIdObj != null) {
			importId = NumberUtils.toInt(importIdObj.toString());
		}
		String boCode = (String) condition.get("bocode");
		String addfield0 = (String) condition.get("addfield0");
		List<String> excelHeader = (List<String>) condition.get("excelHeader");
		List<Map<String, Object>> exceldata = (List<Map<String, Object>>) condition.get("excelData");

		// 1. 记录时间
		SimpleDateFormat dataFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS");
		Date startDate = new Date();

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 如果模板id为空，就要用bocode来查询到模板id
		if (importId == null || importId.equals(-1)) {
			// 1. 查询模板id
			importId = importService.findImportId(tenantId, boCode, addfield0, null, null);

			// 2. 如果没有查询到importId，就表示配置有错误，终止导入程序
			if (importId == null) {
				log.error("没有查询到该客户对应模板，就表示配置有错误，终止导入程序");
				throw new CLException("w1055");
			}
		}

		// 校验上传的数据
		List<DynamicEntity> result = stockInOrderService.importStockInOrder(excelHeader, exceldata, tenantId, importId, boCode);

		for (int i = 0, len = result.size(); i < len; i++) { // 标记是否存在错误信息，校验保存的时候需要用到
			DynamicEntity dynamicEntity = result.get(i);
			Object errMsg = dynamicEntity.getValue("errMsg");
			Object colErrMsg = dynamicEntity.getValue("colErrMsg");
			if (colErrMsg != null) {
				throw new CLException("w5000", new String[] { (String) colErrMsg });
			}
			if (errMsg != null && StringUtils.isNotEmpty(errMsg.toString())) {
				throw new CLException("w5001");
			}
		}
		// 1. 记录结束时间
		Date endDate = new Date();
		log.info("订单导入解析完成时间：" + dataFormat.format(endDate));
		long differenceSecond = (endDate.getTime() - startDate.getTime()) / 1000;
		log.info("订单导入数据解析用时：" + differenceSecond + "秒");
		return result;
	}
}

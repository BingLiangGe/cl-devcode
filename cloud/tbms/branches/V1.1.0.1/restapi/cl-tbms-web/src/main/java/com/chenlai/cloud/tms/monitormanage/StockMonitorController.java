/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 发货监控
 * 
 * @author Elvis.cai
 */
@RestController
@RequestMapping("/stockMonitor")
public class StockMonitorController {

	@Autowired
	private IStockMonitorService stockMonitorService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	// 扫描类型为09，库存扫描
	public static final String scanType = "09";

	/**
	 * PDA数据导入
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/stockpdaimport", method = RequestMethod.POST)
	public DynamicExchangeEntity queryPdaData(HttpServletRequest request, @RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer asChildBill = 0;// 需要判断扫描子单

		// 验证数据
		DynamicExchangeEntity result = new DynamicExchangeEntity();
		List<IDynamicEntity> dataList = new ArrayList<IDynamicEntity>();
		Map<String, Object> map = entity.getSimpleCriteria();
		Object importTypeObj = "0";// 判断需不需要扫描子单
		String startTime = null;
		String endTime = null;
		if (map != null) {
			if (map.get("scanTime") != null) {
				List<String> createTimes = (List<String>) map.get("scanTime");
				startTime = createTimes.get(0);

				if (createTimes.size() > 1) {
					endTime = createTimes.get(1);
				}
			}
		}

		try {
			// 查询主单是否作为子单的配置
			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("tenantId", tenantId);
			List<IDynamicEntity> entities = dynamicEntityService.find(tenantId, "pub_tenantsetting", paramsMap);
			if (entities != null && entities.size() > 0) {
				asChildBill = entities.get(0).getValue("asChildBill");
			}

			// 查询数据列表
			dataList = stockMonitorService.getPdaData(tenantId, branchCode, asChildBill, startTime, endTime, String.valueOf(importTypeObj), scanType);
		} catch (SQLException e) {
			e.printStackTrace();
		}

		result.setMain(dataList);
		return result;
	}

	/**
	 * 导入对比数据
	 *
	 * @return
	 */
	@RequestMapping(value = "/queryStock", method = RequestMethod.POST)
	public DynamicExchangeEntity queryStock(HttpServletRequest request, @RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		// 验证数据
		DynamicExchangeEntity result = new DynamicExchangeEntity();
		List<IDynamicEntity> dataList = new ArrayList<IDynamicEntity>();
		dataList = stockMonitorService.getStockData(tenantId, branchCode);

		result.setMain(dataList);
		return result;
	}

	/**
	 * 获取库存存在，库存扫描不存在的数据
	 *
	 * @return
	 */
	@RequestMapping(value = "/queryStockNoInPda", method = RequestMethod.POST)
	public DynamicExchangeEntity queryStockNoInPda(HttpServletRequest request, @RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		// 验证数据
		DynamicExchangeEntity result = new DynamicExchangeEntity();
		List<IDynamicEntity> dataList = new ArrayList<IDynamicEntity>();
		dataList = stockMonitorService.getInStockData(tenantId, branchCode);
		result.setMain(dataList);
		return result;
	}

}

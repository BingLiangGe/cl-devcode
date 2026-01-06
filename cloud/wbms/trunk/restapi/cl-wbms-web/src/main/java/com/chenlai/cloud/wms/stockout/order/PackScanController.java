/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stockout.order.entity.PackScan;
import com.chenlai.cloud.wms.stockout.order.service.IPackScanService;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderService;

/**
 * 装箱单打印Controller
 *
 * @author Lance.Lin
 */
@RestController
@RequestMapping("/stockout/packscan")
public class PackScanController {

	@Autowired
	private IPackScanService packScanService;

	@Autowired
	private IUserService userService;

	@Autowired
	private IStockOutOrderService stockOutOrderService;

	@Autowired
	private IStockDetailService stockDetailService;

	/**
	 *
	 * 出库打印查询
	 *
	 * @param result
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/querypackscan", method = RequestMethod.POST)
	public StaticExchangeEntity<PackScan> queryPackScan(@RequestBody StaticExchangeEntity<PackScan> result) {

		PackScan packScan = new PackScan();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		packScan.setTenantId(tenantId);
		packScan.setOrderId((Integer) result.getSimpleCriteria().get("orderId"));
		List<PackScan> packScans = packScanService.findPackScan(packScan);

		result.setMain(packScans);
		return result;

	}

	/**
	 *
	 * 装箱扫描上传
	 *
	 * @param entity
	 * @param request
	 * @return
	 * @author gavinzhou
	 */
	@RequestMapping(value = "/commit", method = RequestMethod.POST)
	public StaticExchangeEntity<PackScan> packScanUpload(@RequestBody StaticExchangeEntity<PackScan> entity, HttpServletRequest request) {
		List<PackScan> outPackScans = entity.getMain();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<String> goodsNos = new ArrayList<String>();
		if (outPackScans != null && outPackScans.size() > 0) {
			for (PackScan outPackScan : outPackScans) {
				outPackScan.setTenantId(tenantId);
				goodsNos.add(outPackScan.getGoodsNo());
			}
			if (!goodsNos.isEmpty()) {
				// 删除已经上传过的货品
				packScanService.deleteInList(tenantId, goodsNos);
			}
			packScanService.commitOutPack(outPackScans);
		}
		return entity;
	}
}

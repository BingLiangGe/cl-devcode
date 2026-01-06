/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.ngscan;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stockin.ngscan.entity.NgScan;
import com.chenlai.cloud.wms.stockin.ngscan.service.INgScanService;

/**
 * 问题件扫描上传控制器
 *
 * @author gavinzhou
 */
@RestController
@RequestMapping("/problem")
public class NgScanController {

	@Autowired
	public INgScanService ngScanService;

	@Autowired
	public IStockDetailService stockDetailService;

	/**
	 * 不合格
	 */
	private final static Integer UNQUALIFIED = 2;

	@RequestMapping(value = "/upload", method = RequestMethod.POST)
	public StaticExchangeEntity<NgScan> ngScanUpload(@RequestBody StaticExchangeEntity<NgScan> entity) {
		List<NgScan> ngScans = entity.getMain();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		List<String> goodsNos = new ArrayList<String>();
		if (ngScans != null && ngScans.size() > 0) {
			ngScanService.saveNgScan(ngScans);
			for (int i = 0, j = ngScans.size(); i < j; i++) {
				NgScan ngScan = ngScans.get(i);
				goodsNos.add(ngScan.getGoodsNo());
			}
			// 上传成功，修改货物状态
			ngScanService.updateByGoodsNos(tenantId, branchCode, goodsNos, UNQUALIFIED);
		} else {
			entity.setErrorCode("w20001");
			entity.setErrorMessage(MessageHelper.getMessage("w20001"));
		}
		return entity;
	}
}

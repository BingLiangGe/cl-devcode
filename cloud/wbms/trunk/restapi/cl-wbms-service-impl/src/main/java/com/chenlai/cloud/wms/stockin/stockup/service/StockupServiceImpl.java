/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockup.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.wms.stockin.stockup.dao.IStockUpDetailDao;
import com.chenlai.cloud.wms.stockin.stockup.dao.IStockupDao;
import com.chenlai.cloud.wms.stockin.stockup.entity.Stockup;
import com.chenlai.cloud.wms.stockin.stockup.entity.StockupDetail;

/**
 * 上架清单实现层
 * 
 * @author infi.wang
 */
@Service("StockupService")
public class StockupServiceImpl implements IStockupService {
	@Autowired
	private IStockupDao stockUpDao;

	@Autowired
	private IStockUpDetailDao stockUpDetailDao;

	@Override
	public void saveInStockupDetailList(List<StockupDetail> stockUpDetails) {

		stockUpDetailDao.saveInStockupDetailList(stockUpDetails);
	}

	@Override
	public Integer saveInStockup(Stockup stockup) {
		return stockUpDao.saveInStockup(stockup);
	}

	@Override
	public List<Stockup> findStockupList(Integer tenantid, String branchCode, String stockUpCode, String stockUpDate) {
		return stockUpDao.findStockupList(tenantid, branchCode, stockUpCode, stockUpDate);
	}

	@Override
	public List<StockupDetail> findListByStockUpId(Integer tenantid, Integer stockupId) {
		List<StockupDetail> resultList = new ArrayList<StockupDetail>();
		if (tenantid != null && stockupId != null) {
			resultList = stockUpDetailDao.findListByStockUpId(tenantid, stockupId);
		}
		return resultList;
	}

	@Override
	public Integer findTotalQuantityByStockUpId(Integer tenantid, Integer stockupId) {
		Integer totalQuantity = null;
		if (null != tenantid && stockupId != null) {
			totalQuantity = stockUpDetailDao.findTotalQuantityByStockUpId(tenantid, stockupId);
		}
		return totalQuantity;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stock.stock.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stock.stock.dao.IStockDao;
import com.chenlai.cloud.wms.stock.stock.dao.IStockDetailDao;
import com.chenlai.cloud.wms.stock.stock.entity.Stock;

/**
 * 库存service 实现类
 * 
 * @author bruce.li
 */
@Service("stStockService")
public class StockServiceImpl implements IStockService {

	@Autowired
	private IStockDao stockDao;

	@Autowired
	private IStockDetailDao stockDetailDao;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public List<Stock> findStockByWholeCode(Integer tenantId, String warehouseCode) {
		List<Stock> resultList = new ArrayList<Stock>();
		if (tenantId != null && !StringUtils.isEmpty(warehouseCode)) {
			resultList = stockDetailDao.findStockByWholeCode(tenantId, warehouseCode);
		}
		return resultList;
	}

	@Override
	public List<Integer> findGoodsIdByParam(Integer goodsId, Integer customerId, String lotNo, String wareHouseCode, String startTime, String endTime) {

		return null;
	}

	/**
	 * TODO.异常抛出要完善
	 */
	@Override
	public void saveStock(Integer tenantId, String boCode, List<? extends IDynamicEntity> dynamicEntities) {
		try {
			dynamicEntityService.save(tenantId, boCode, dynamicEntities);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public List<IDynamicEntity> findStockSummaryByGoods(Integer tenantId, String warehouseCode, Integer customerId, Integer goodsId,
			String goodsCode, Integer orderId, String lotNo, String queryStartStockIntime, String queryEndStockIntime, String goodsName) {
		return stockDao.findGoodsStockCountByMutiParams(tenantId, warehouseCode, customerId, goodsId, goodsCode, goodsName, lotNo, orderId,
				queryStartStockIntime, queryEndStockIntime);
	}

	@Override
	public List<Stock> findStockByCustomerId(Integer tenantId, String branchCode, Integer customerId) {
		List<Stock> resultStocks = null;
		if (customerId != null) {
			resultStocks = stockDao.findStockByCustomerId(tenantId, branchCode, customerId);
		}
		return resultStocks;
	}

	@Override
	public void updateStockStateByOrderIds(Integer tenantId, Integer state, List<Integer> orderIds) {
		stockDao.updateStockStateByOrderIds(tenantId, state, orderIds);
	}

	@Override
	public void reduceStockOutqty(Integer tenantId, String branchCode, Integer goodsId, Integer qty) {
		stockDao.reduceStockOutqty(tenantId, branchCode, goodsId, qty);
	}

	@Override
	public void addStocks(List<Stock> stocks) {
		if (stocks != null) {
			stockDao.addStocks(stocks);
		}
	}

	@Override
	public Stock findStockByGoodsId(Integer tenantId, String branchCode, Integer customerid, Integer goodsId) {
		return stockDao.findStockByGoodsId(tenantId, branchCode, customerid, goodsId);
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stock;

import java.sql.SQLException;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.tms.waybill.IWayBillGoodsService;
import com.chenlai.cloud.tms.waybill.IWayBillService;

/**
 * 库存实现类
 * 
 * @author jerry.chen
 */
@Service("stockService")
public class StockServiceImpl implements IStockService {

	private static Logger logger = LoggerFactory.getLogger(StockServiceImpl.class);

	@Autowired
	private IStockDao stockDao;

	@Autowired
	private IWayBillGoodsService wayBillGoodsService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IStockChangeService stockChangeService;

	/**
	 * 自提登记信息显示操作
	 */
	private static final String WAYBILL_ACTION_SIGN_DISPLAY = "1";

	/**
	 * 自提信息登记
	 */
	private static final String WAYBILL_ACTION_SIGN = "2";

	@Override
	public List<Stock> findStock(Stock stock) {
		return stockDao.findStock(stock);
	}

	@Override
	public void decreaseStock(int stockId, int quantity) {
		stockDao.decreaseStock(stockId, quantity);
	}

	@Override
	public Stock findStockByWayBillNo(Stock stock) {
		return stockDao.findStockByWayBillNo(stock);
	}

	@Override
	public List<Stock> findStockByEntity(Stock stock) {
		// 查询库存运单信息
		List<Stock> stocks = stockDao.findStockByEntity(stock);

		if (stocks != null && stocks.size() > 0) {

			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,
			// 只有当key的内存地址相等时才认为是重复,所以这里用new String(wayBillNo)作为key
			if (stock.getWayBillNos() != null && stock.getWayBillNos().size() > 0) {

				IdentityHashMap<String, Stock> stockMap = new IdentityHashMap<String, Stock>();
				for (Stock stk : stocks) {
					stockMap.put(new String(stk.getWayBillNo()), stk);
				}

				// 清空库存List，重新排序后再依次放入
				stocks.clear();

				Iterator<String> iterator = null;
				for (String wayBillNo : stock.getWayBillNos()) {
					iterator = stockMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (wayBillNo.equals(key)) {
							stocks.add(stockMap.get(key));
						}
					}
				}
			}

			for (Stock stk : stocks) {
				// 根据运单状态，在页面上显示不同操作，1：自提信息 2：自提登记
				if (stk.getWayBillState() == IWayBillService.WAYBILL_STATE_ON_SIGNED) {
					stk.setWayBillAction(WAYBILL_ACTION_SIGN_DISPLAY);
				} else if (stk.getWayBillState() == IWayBillService.WAYBILL_STATE_ON_STOCKIN) {
					stk.setWayBillAction(WAYBILL_ACTION_SIGN);
				}
			}
		}
		return stocks;
	}

	@Override
	public void updateStockAddStowageCount(Stock stock) {
		stockDao.updateStockAddStowageCount(stock);
	}

	@Override
	public void insertStock(Stock stock) {
		stockDao.insertStock(stock);
	}

	@Override
	public void updateStock(Stock stock) {
		stockDao.updateStock(stock);
	}

	@Override
	public void deleteStock(Stock stock) {
		stockDao.deleteStock(stock);
	}

	@Override
	public void deleteStockByTenantIdAndWaybillNo(Integer tenantId, String wayBillNo) {
		stockDao.deleteStockByTenantIdAndWaybillNo(tenantId, wayBillNo);
	}

	@Override
	public Stock findStockByBillDetailId(Stock stock) {
		return stockDao.findStockByBillDetailId(stock);
	}

	@Override
	public List<Stock> findStockListByBillDetailId(Stock stock) {
		return stockDao.findStockListByBillDetailId(stock);
	}

	@Override
	public void updateStockAddPreStowageCount(Integer tenantId, Integer billDetailId, Integer quantity, String stockBranch) {
		stockDao.updateStockAddPreStowageCount(tenantId, billDetailId, quantity, stockBranch);
	}

	@Override
	public void updateStockAddDispatchedCount(Stock stock) {
		stockDao.updateStockAddDispatchedCount(stock);
	}

	@Override
	public void updateCurrStockAddDispatchedCount(Stock stock) {
		stockDao.updateCurrStockAddDispatchedCount(stock);
	}

	@Override
	public List<Stock> findStockByWayBillNoBranchCode(Integer tenantId, String wayBillNo, String branchCode) {
		return stockDao.findStockByWayBillNoBranchCode(tenantId, wayBillNo, branchCode);
	}

	@Override
	public void updateCurrStock(Stock stock) {
		stockDao.updateCurrStock(stock);
	}

	@Override
	public void updateStockVersionByIdAndVersionRollBack(Integer tenantId, String boCode, List<IDynamicEntity> entities) {
		List<Integer> results;
		try {
			results = dynamicEntityService.update(tenantId, boCode, entities);

			// 添加库存异动
			for (IDynamicEntity entity : entities) {
				Integer stockChangeNum = (Integer) entity.get("stockChangeNum");

				StockChange stockChange = new StockChange();
				stockChange.setBillDetailId((Integer) entity.get("stockChangeBillDetailId"));
				stockChange.setTenantId((Integer) entity.get("tenantId"));
				if (stockChangeNum >= 0) {
					stockChange.setChangeType(IStockChangeService.STOWAGE_ADD);
				} else {
					stockChange.setChangeType(IStockChangeService.STOWAGE_MIN);
				}
				stockChange.setBranchCode((String) entity.get("stockChangeBranchCode"));
				stockChange.setOrderNo((String) entity.get("stockChangeStowageNo"));
				stockChange.setUpdateTime(new Date());
				stockChange.setQuantity(stockChangeNum);
				stockChange.setWaybillNo((String) entity.get("stockChangeWayBillNo"));

				addStockChange(stockChange);
			}
			// 添加库存异动
		} catch (SQLException e) {
			// 2. sql异常，把sqlexception转成clexception
			logger.error(MessageHelper.getMessage("t-stock-save-failure"), e);
			throw new CLException("3001", MessageHelper.getMessage("t3017"));
		}
		// 1. 如果库存更新不成功，就抛出辰来异常，将数据回滚。（更新条件是版本和库存id）
		if (results == null || results.contains(0)) {
			throw new CLException("2000", MessageHelper.getMessage("t3018"));
		}
	}

	@Override
	public Integer findCountBranchByWayBillNo(Integer tenantId, String wayBillNo) {
		return stockDao.findCountBranchByWayBillNo(tenantId, wayBillNo);
	}

	@Override
	public void updateDispatchedCount(Stock stock) {
		stockDao.updateDispatchedCount(stock);
	}

	// 登记库存异动信息
	private void addStockChange(StockChange stockChange) {
		stockChangeService.save(stockChange);
	}

	@Override
	public List<Stock> findStockByWayBillNoOnly(int tenantId, String wayBillNo, String branchCode) {
		return stockDao.findStockByWayBillNoOnly(tenantId, wayBillNo, branchCode);
	}

}

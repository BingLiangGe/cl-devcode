/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stock.stock.dao.IStockDetailDao;
import com.chenlai.cloud.wms.stock.stock.entity.Stock;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail.StockDetailState;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetailExtensional;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder.InOrderState;
import com.chenlai.cloud.wms.stockin.stockin.service.IStockInScanService;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderGoodsService;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseInfo;
import com.chenlai.cloud.wms.warehouse.service.IWarehouseService;

/**
 * 库存详情实现类
 *
 * @author swing.luo
 */
@Service("stockDetailService")
public class StockDetailServiceImpl implements IStockDetailService {

	@Autowired
	private IStockDetailDao stockDetailDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IStockInScanService stockInScanService;

	@Autowired
	private IWarehouseService warehouseService;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private IStockOutOrderGoodsService stockOutOrderGoodsService;

	/**
	 * 库存查询，根据类型，库位号或者货物编号查询
	 */
	@Override
	public List<StockDetail> getStockDetail(Integer tenantId, String branchCode, String goodsCode, String wareHouseCode) {
		return stockDetailDao.getStockDetail(tenantId, branchCode, goodsCode, wareHouseCode);
	}

	/**
	 * 保存库存详情
	 */
	@Override
	public void saveStockDetail(Integer tenantId, String boCode, List<? extends IDynamicEntity> dynamicEntities) {
		try {
			dynamicEntityService.save(tenantId, boCode, dynamicEntities);
		} catch (SQLException e) {
			throw new CLException(e);
		}
	}

	@Override
	public List<IDynamicEntity> findPrefixCodeByGoodsCriteria(Integer tenantId, String tenantName, String userCode, String warehouseCode,
			Integer orderId, Integer goodsId, Integer customerId, String lotNo, Date startOperateTime, Date endOperateTime) {
		return stockDetailDao.findPrefixCodeByGoodsCriteria(tenantId, warehouseCode, orderId, goodsId, customerId, lotNo, startOperateTime,
				endOperateTime);
	}

	@Override
	public void addStockDetail(List<StockDetail> stockDetails) {
		stockDetailDao.addStockDetail(stockDetails);
	}

	@Override
	public void addStock(List<Stock> stocks) {
		stockDetailDao.addStock(stocks);
	}

	@Override
	public List<WarehouseInfo> findWareHouseTreeForStockInAffirm(UserSession user, Map<String, Object> simpleCriteria) throws SQLException {
		// 1. 查询pda中商品所在的库位号
		Integer orderId = (Integer) simpleCriteria.get("orderId");
		Integer goodsId = (Integer) simpleCriteria.get("goodsId");
		List<IDynamicEntity> warehouseCodeByGoods = stockInScanService.findWarehouseCodeByCriteria(user.getTenantId(), user.getBranchCode(), orderId,
				goodsId);
		// 2. 查商品所在的库位树
		return warehouseService.findWarehouseTreeByThisWarehouseCode(user, warehouseCodeByGoods);
	}

	@Override
	public List<Map<String, Object>> getWarehouseInfoByGoodsId(Integer tenantId, Integer goodsId, Integer state) {
		return stockDetailDao.getWarehouseInfoByGoodsId(tenantId, goodsId, state);
	}

	@Override
	public List<StockDetail> getDetailListByGoodsIdAndWarehouseCodes(Integer tenantId, Integer goodsId, Integer state, List<String> warehouseCodes) {
		return stockDetailDao.getDetailListByGoodsIdAndWarehouseCodes(tenantId, goodsId, state, warehouseCodes);
	}

	@Override
	public void upadteState(Integer tenantId, List<Integer> stockDetailIds, int state) {
		stockDetailDao.upadteState(tenantId, stockDetailIds, state);
	}

	@Override
	public void updateStockDetailState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds,
			Integer ngMark) {
		stockDetailDao.updateStockDetailState(state, criteriaState, tenantId, branchCode, orderIds, ngMark);
	}

	@Override
	public List<StockDetail> findStockDetailByGoodsId(Integer tenantId, String branchCode, Integer goodsId, Integer state) {
		List<StockDetail> resultList = new ArrayList<StockDetail>();
		if (!StringUtils.isEmpty(branchCode) && goodsId != null) {
			resultList = stockDetailDao.findStockDetailByGoodsId(tenantId, branchCode, goodsId, state);
		}
		return resultList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OrderGoods> findStockDetailCountByState(Integer tenantId, Map<String, Object> criteriaMap) {
		String barCode = "";
		Integer customerId = null;
		String goodsName = "";
		Date stockinTimeStart = null;
		Date stockinTimeEnd = null;
		String barcode = null;
		List<String> conditionBarCodes = null;
		// 多个货号查询
		barCode = (String) criteriaMap.get("barCode");
		if (barCode != null) {
			conditionBarCodes = new ArrayList<String>();
			String arrays[] = barCode.split("\n");
			for (String barCodes : arrays) {
				barcode = barCodes.trim();
				// 判断List集合中是否存再重复
				if (conditionBarCodes.contains(barcode)) {
					continue;
				}
				conditionBarCodes.add(barcode);
			}
		}

		goodsName = (String) criteriaMap.get("goodsName");
		Object customerIdParam = criteriaMap.get("customerId");
		if (customerIdParam != null) {
			customerId = NumberUtils.toInt(customerIdParam.toString());
		}
		// 输入时间
		Object stockinTimeParam = criteriaMap.get("stockinTime");
		if (stockinTimeParam != null) {
			List<String> stockinTimes = (List<String>) stockinTimeParam;
			if (stockinTimes != null && stockinTimes.size() > 0) {
				stockinTimeStart = DateUtil.parseISODate(stockinTimes.get(0));
				if (stockinTimes.size() > 1) {
					stockinTimeEnd = DateUtil.parseISODate(stockinTimes.get(1));
				}
			}
		}
		return stockDetailDao.findStockDetailCountByState(tenantId, conditionBarCodes, customerId, goodsName, stockinTimeStart, stockinTimeEnd);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<OrderGoods> findGoodsDetailByState(Integer tenantId, Map<String, Object> criteriaMap) {
		String barCode = "";
		Integer state = null;
		Integer customerId = null;
		Integer ngMark = null;
		Date stockinTimeStart = null;
		Date stockinTimeEnd = null;
		List<Integer> states = null;
		barCode = (String) criteriaMap.get("barCode");
		Object stateParam = criteriaMap.get("state");
		if (stateParam != null && StringUtils.isNotEmpty(stateParam.toString())) {
			state = NumberUtils.toInt(stateParam.toString());
		}
		Object customerIdParam = criteriaMap.get("customerId");
		if (customerIdParam != null && StringUtils.isNotEmpty(customerIdParam.toString())) {
			customerId = NumberUtils.toInt(customerIdParam.toString());
		}
		Object ngMarkParam = criteriaMap.get("ngMark");
		if (ngMarkParam != null && StringUtils.isNotEmpty(ngMarkParam.toString())) {
			ngMark = NumberUtils.toInt(ngMarkParam.toString());
		}
		// 输入时间
		Object stockinTimeParam = criteriaMap.get("stockinTime");
		if (stockinTimeParam != null) {
			List<String> stockinTimes = (List<String>) stockinTimeParam;
			if (stockinTimes != null && stockinTimes.size() > 0) {
				stockinTimeStart = DateUtil.parseISODate(stockinTimes.get(0));
				if (stockinTimes.size() > 1) {
					stockinTimeEnd = DateUtil.parseISODate(stockinTimes.get(1));
				}
			}
		}
		Object stateAllParam = criteriaMap.get("stateAll");
		if (stateAllParam != null && !StringUtils.isEmpty(stateAllParam.toString())) {
			states = new ArrayList<Integer>();
			states.add(StockDetailState.ARRIVE.getValue());
			states.add(StockDetailState.AVAILABLE.getValue());
			states.add(StockDetailState.WAIT_DOWN.getValue());
			states.add(StockDetailState.WAIT_OUT.getValue());
		}
		return stockDetailDao.findGoodsDetailByState(tenantId, barCode, state, customerId, ngMark, stockinTimeStart, stockinTimeEnd, states);
	}

	@Override
	public List<StockDetailExtensional> findWarehouseByWarehouseCode(Integer tenantId, String warehouseCode) {
		return stockDetailDao.findWarehouseByWarehouseCode(tenantId, warehouseCode);
	}

	@Override
	public List<StockDetailExtensional> findGoodsByWarehouseCode(Integer tenantId, String warehouseCode) {
		return stockDetailDao.findGoodsByWarehouseCode(tenantId, warehouseCode);
	}

	@Override
	public void deleteStockByGoodsNos(Integer tenantId, String branchCode, Integer goodsId, List<String> goodsNos) {
		if (goodsNos != null && goodsNos.size() > 0) {
			stockDetailDao.deleteStockByGoodsNos(tenantId, branchCode, goodsId, goodsNos);
		}
	}

	@Override
	public List<OrderGoods> findGoodsByWarehouseHead(Integer tenantId, Map<String, Object> criteriaMap) {
		String warehouseCode = (String) criteriaMap.get("warehouseCode");
		return stockDetailDao.findGoodsByWarehouseHead(tenantId, warehouseCode);
	}

	@Override
	public void updateByGoodsNo(Integer tenantId, String branchCode, String goodsNo, Integer ngMark) {
		stockDetailDao.updateByGoodsNo(tenantId, branchCode, goodsNo, ngMark);
	}

	@Override
	public void updateStockDetailByGoodsNo(Integer tenantId, String branchCode, String goodsNo, Integer state) {
		stockDetailDao.updateStockDetailByGoodsNo(tenantId, branchCode, goodsNo, state);
	}

	@Override
	public void updateStateByGoodsNos(Integer tenantId, String branchCode, List<String> goodsNos, int newState) {
		stockDetailDao.updateStateByGoodsNos(tenantId, branchCode, goodsNos, newState);
	}

	@Override
	public StockDetail findByWarehouseCodeAndGoodsNo(Integer tenantId, String goodsNo, String warehouseCode) {
		StockDetail stockDetail = null;
		if (!StringUtils.isEmpty(goodsNo) && !StringUtils.isEmpty(warehouseCode)) {
			stockDetail = stockDetailDao.findByWarehouseCodeAndGoodsNo(tenantId, goodsNo, warehouseCode);
		}
		return stockDetail;
	}

	@Override
	public List<OrderGoods> findStockDetailByGoodsName(Integer tenantId, Map<String, Object> simpleCriteMap) {
		String goodsName = (String) simpleCriteMap.get("goodsName");
		return stockDetailDao.findStockDetailByGoodsName(tenantId, goodsName);
	}

	@Override
	public Integer getStockQuantityByGoodsId(Integer tenantId, String branchCode, Integer goodsId) {
		Integer resultInt = 0;
		// 查询所有“可用库存”的货物，排除不合格货物
		List<StockDetail> stockDetails = findStockDetailByGoodsId(tenantId, branchCode, goodsId, StockDetailState.AVAILABLE.getValue());
		// 制单状态的订单所占库存
		Integer sum = stockOutOrderGoodsService.getQuantityByOrderStateAndGoodsId(tenantId, goodsId, InOrderState.PLACE_AN_ORDER.getValue());
		if (stockDetails.size() > sum) {
			resultInt = stockDetails.size() - sum;
		}
		return resultInt;
	}

	@Override
	public StockDetail findByGoodsNo(Integer tenantId, String goodsNo) {
		StockDetail stockDetail = new StockDetail();
		if (!StringUtils.isEmpty(goodsNo)) {
			stockDetail = stockDetailDao.findByGoodsNo(tenantId, goodsNo);
		}
		return stockDetail;
	}

	@Override
	public Integer findStockDetailByNotStates(Integer tenantId, Integer goodsId, int[] states) {
		Integer count = 0;
		if (null != goodsId && states.length > 0) {
			count = stockDetailDao.findStockDetailByNotStates(tenantId, goodsId, states);
		}
		return count;
	}
}

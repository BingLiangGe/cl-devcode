/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.prestockin.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.wms.common.WMSConstant;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stock.stock.entity.Stock;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stock.stock.service.IStockService;
import com.chenlai.cloud.wms.stockin.order.dao.IStockInOrderGoodsDao;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderService;
import com.chenlai.cloud.wms.stockin.prestockin.dao.IPreStockInScanDao;
import com.chenlai.cloud.wms.stockin.prestockin.entity.PreStockInScan;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;

/**
 * 收货扫描保存
 * 
 * @author Bill XU
 */
@Service("preStockInService")
public class PreStockInServiceImpl implements IPreStockInService {

	@Autowired
	private IPreStockInScanDao preStockInScanDao;

	@Autowired
	private IDynamicEntityService dynamicEntityServicec;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IStockDetailService stockDetailService;

	@Autowired
	private IStockInOrderGoodsDao stockInOrderGoodsDao;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private IStockInOrderService stockInOrderService;

	@Override
	public void saveGoodsFromPda(List<PreStockInScan> preStockInScans) {
		if (preStockInScans != null && preStockInScans.size() > 0) {
			preStockInScanDao.commitStockInScanDatas(preStockInScans);
		}

	}

	@Override
	public List<Scan> findPreStockInScan(Scan scan) {

		// 查询收货扫描信息
		List<Scan> preStockInScans = preStockInScanDao.findPreStockInScan(scan);

		if (preStockInScans != null && preStockInScans.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(goodsNo)作为key
			if (scan.getGoodsNos() != null && scan.getGoodsNos().size() > 0) {
				Map<String, Scan> ngScansMap = new HashMap<String, Scan>();
				for (Scan ns : preStockInScans) {
					ngScansMap.put(ns.getGoodsNo().trim(), ns);
				}
				// 清空库存List，重新排序后再依次放入
				preStockInScans.clear();
				Scan scanEntity = null;
				for (String goodsNo : scan.getGoodsNos()) {
					scanEntity = ngScansMap.get(goodsNo.trim());
					if (scanEntity != null) {
						preStockInScans.add(scanEntity);
					}
				}
			}
		}
		return preStockInScans;
	}

	@Override
	public boolean delete(Integer tenantId, String goodsNo, String branchCode, Integer orderId) {
		preStockInScanDao.delete(tenantId, goodsNo, branchCode);
		// 删除库存
		List<String> goodsNos = new ArrayList<String>();
		goodsNos.add(goodsNo);
		stockDetailService.deleteStockByGoodsNos(tenantId, branchCode, null, goodsNos);
		// 修改入库订单状态为:4-收货中
		stockInOrderService.updateStateByOrderId(tenantId, orderId, Integer.parseInt(WMSConstant.STOCKIN_STATUS_FOUR));
		return true;
	}

	@Override
	public String checkPreIsFinish(Integer tenantId, Integer orderId) {
		String result = "";
		int Total = 0;// 总的需要上架的货物数量
		int fact = 0;// 实际已上架的货物数量
		if (null != tenantId && null != orderId) {
			StockInOrder stockInOrder = stockInOrderService.getStockInOrderById(orderId, tenantId);
			if (null != stockInOrder) {
				Total = stockInOrder.getTotalQuantity();
			}
			fact = preStockInScanDao.findPreSumByOrderId(tenantId, orderId);
			if (Total == fact) {
				result = WMSConstant.YES_FINISH_ERROR;
			} else if (fact > 0 && fact < Total) {
				result = WMSConstant.NOT_FINISH_ERROR;
			}
		}
		return result;
	}

	@Override
	public List<PreStockInScan> findByGoodsNos(Integer tenantId, Integer customerId, Set<String> goodsNos) {
		List<PreStockInScan> preStockInScans = new ArrayList<PreStockInScan>();
		if (goodsNos != null && goodsNos.size() > 0) {
			preStockInScans = preStockInScanDao.findByGoodsNos(tenantId, customerId, goodsNos);
		}
		return preStockInScans;
	}

	@Override
	public void commitPreDataAndSaveStock(Integer tenantId, String branchCode, List<PreStockInScan> preStockInScans) {
		if (preStockInScans != null && preStockInScans.size() > 0) {
			saveGoodsFromPda(preStockInScans);
			List<Stock> stocks = new ArrayList<Stock>();
			List<StockDetail> stockDetails = new ArrayList<StockDetail>();
			// 数据上传成功，更新库存
			for (int i = 0; i < preStockInScans.size(); i++) {
				PreStockInScan preStockInScan = preStockInScans.get(i);
				Stock stock = packStock(preStockInScan);
				StockDetail stockDetail = packStockDetail(preStockInScan);
				stocks.add(stock);
				stockDetails.add(stockDetail);
			}
			// 保存主表
			stockService.addStocks(stocks);
			// 保存明细表
			stockDetailService.addStockDetail(stockDetails);
		}
	}

	/**
	 * 
	 * 封装库存明细表数据
	 *
	 * @param preStockInScan
	 * @return
	 */
	private StockDetail packStockDetail(PreStockInScan preStockInScan) {
		StockDetail stockDetail = null;
		if (preStockInScan != null) {
			stockDetail = new StockDetail();
			stockDetail.setTenantId(preStockInScan.getTenantId());
			stockDetail.setBranchCode(preStockInScan.getBranchCode());
			stockDetail.setOrderId(preStockInScan.getOrderId());
			stockDetail.setGoodsId(preStockInScan.getGoodsId());
			stockDetail.setCustomerId(preStockInScan.getCustomerId());
			stockDetail.setWarehouseCode("0");// 收货时默认为0，上架时再改为实际库位码
			stockDetail.setGoodsNo(preStockInScan.getGoodsNo());
			stockDetail.setQuantity(preStockInScan.getQuantity() == 0 ? 1 : preStockInScan.getQuantity());
			stockDetail.setStockType("1");
			// 收货时给默认值，上架时再改为实际值
			stockDetail.setPrefixCode("");
			stockDetail.setLayerNo(0);
			stockDetail.setRowNo(0);
			stockDetail.setColumnNo(0);
			stockDetail.setStockinTime(new Date());
			stockDetail.setState(StockDetail.StockDetailState.PREDISTRIBUTION.getValue());// 默认为到货状态
			Goods goods = goodsService.findById(preStockInScan.getTenantId(), preStockInScan.getGoodsId());
			if (goods != null) {
				stockDetail.setPackageTypeId(goods.getPackageTypeId());
			}
			stockDetail.setNgMark(1);// 默认为合格
		}
		return stockDetail;
	}

	/**
	 * 
	 * 封装库存主表数据
	 *
	 * @param preStockInScan
	 * @return
	 */
	private Stock packStock(PreStockInScan preStockInScan) {
		Stock stock = null;
		if (preStockInScan != null) {
			stock = new Stock();
			stock.setTenantId(preStockInScan.getTenantId());
			stock.setBranchCode(preStockInScan.getBranchCode());
			stock.setCustomerId(preStockInScan.getCustomerId());
			stock.setGoodsId(preStockInScan.getGoodsId());
			stock.setQuantity(preStockInScan.getQuantity() == 0 ? 1 : preStockInScan.getQuantity());
			Goods goods = goodsService.findById(preStockInScan.getTenantId(), preStockInScan.getGoodsId());
			if (goods != null) {
				stock.setPackageTypeId(goods.getPackageTypeId());
			}
		}
		return stock;
	}

	@Override
	public PreStockInScan findByGoodsNo(Integer tenantId, String goodsNo) {
		PreStockInScan preStockInScan = new PreStockInScan();
		if (!StringUtils.isEmpty(goodsNo)) {
			preStockInScan = preStockInScanDao.findByGoodsNo(tenantId, goodsNo);
		}
		return preStockInScan;
	}
}

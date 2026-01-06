package com.chenlai.cloud.wms.stockin.stockin.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.wms.common.WMSConstant;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stock.stock.dao.IStockDetailDao;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stock.stock.service.IStockService;
import com.chenlai.cloud.wms.stockin.order.dao.IStockInOrderGoodsDao;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderService;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;
import com.chenlai.cloud.wms.stockin.stockin.dao.IStockInScanDao;
import com.chenlai.cloud.wms.stockin.stockin.entity.StockInScan;
import com.chenlai.cloud.wms.stockin.stockin.entity.StockInScanExtended;

/**
 * 收货扫描保存实现类
 * 
 * @author Bill Xu
 */
@Service("stockInScanService")
public class StockInScanServiceImpl implements IStockInScanService {

	@Autowired
	private IStockInScanDao stockInScanDao;

	@Autowired
	private IStockInOrderGoodsDao stockInOrderGoodsDao;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private IStockDetailService stockDetailService;

	@Autowired
	private IStockInOrderService stockInOrderService;

	@Autowired
	private IStockDetailDao stockDetailDao;

	@Override
	public void commitGoodsFromPda(List<StockInScan> stockInScans) {
		if (null != stockInScans && stockInScans.size() > 0) {
			Map<String, Object> param = new HashMap<String, Object>();
			param.put("list", stockInScans);
			stockInScanDao.commitGoodsFromPda(param);
		}

	}

	@Override
	public List<IDynamicEntity> findWarehouseCodeByCriteria(Integer tenantId, String branchCode, Integer orderId, Integer goodsId) {
		return stockInScanDao.findWarehouseCodeByCriteria(tenantId, branchCode, orderId, goodsId);
	}

	@Override
	public List<StockInScanExtended> findStockInScanCountByCriteria(Integer tenantId) {
		return stockInScanDao.findStockInScanCountByCriteria(tenantId);
	}

	@Override
	public List<StockInScanExtended> findStockInScanDetailForAffirm(Integer tenantId, Integer orderId) {
		return stockInScanDao.findStockInScanDetailForAffirm(tenantId, orderId);
	}

	@Override
	public List<StockInScanExtended> findStockDetailForAffirm(Integer tenantId, Integer orderId) {
		return stockInScanDao.findStockDetailForAffirm(tenantId, orderId);
	}

	@Override
	public List<Scan> findStockInScan(Scan scan) {
		// 查询上架扫描信息
		List<Scan> stockInScans = stockInScanDao.findStockInScan(scan);

		if (stockInScans != null && stockInScans.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(goodsNo)作为key
			if (scan.getGoodsNos() != null && scan.getGoodsNos().size() > 0) {
				Map<String, Scan> ngScansMap = new HashMap<String, Scan>();
				for (Scan ns : stockInScans) {
					ngScansMap.put(ns.getGoodsNo().trim(), ns);
				}
				// 清空库存List，重新排序后再依次放入
				stockInScans.clear();
				Scan scanEntity = null;
				for (String goodsNo : scan.getGoodsNos()) {
					scanEntity = ngScansMap.get(goodsNo.trim());
					if (scanEntity != null) {
						stockInScans.add(scanEntity);
					}
				}
			}
		}
		return stockInScans;
	}

	@Override
	public boolean delete(Integer tenantId, String goodsNo, String branchCode, Integer orderId) {
		stockInScanDao.delete(tenantId, goodsNo, branchCode);
		// 修改入库订单状态为:5-已收货
		stockInOrderService.updateStateByOrderId(tenantId, orderId, Integer.parseInt(WMSConstant.STOCKIN_STATUS_FIVE));
		// 修改库存状态： 1-到货
		stockDetailService.updateStockDetailByGoodsNo(tenantId, branchCode, goodsNo, StockDetail.StockDetailState.ARRIVE.getValue());
		return true;
	}

	@Override
	public void commitDateAndUpdateStock(Integer tenantId, String branchCode, List<StockInScan> stockInScans, List<StockDetail> stockDetails) {
		if (stockInScans != null && stockInScans.size() > 0) {
			// 上传数据
			commitGoodsFromPda(stockInScans);
			// 更新库存
			updateStockDetail(stockDetails);
		}
	}

	/**
	 * 
	 * 更新库存
	 *
	 * @param stockDetails
	 * @author gavinzhou
	 */
	public void updateStockDetail(List<StockDetail> stockDetails) {
		if (stockDetails != null && stockDetails.size() > 0) {
			stockDetailDao.batchUpdateStockDetail(stockDetails);
		}

	}
}

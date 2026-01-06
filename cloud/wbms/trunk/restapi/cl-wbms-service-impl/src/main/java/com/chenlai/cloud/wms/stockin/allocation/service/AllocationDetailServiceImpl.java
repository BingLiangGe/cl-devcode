/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.allocation.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stockin.allocation.dao.IAllocationDetailDao;
import com.chenlai.cloud.wms.stockin.allocation.entity.Allocation;
import com.chenlai.cloud.wms.stockin.allocation.entity.AllocationDetail;

/**
 * 上架预分配详细信息服务实现类
 *
 * @author Bill XU
 */

@Service("allocationDetailService")
public class AllocationDetailServiceImpl implements IAllocationDetailService {

	@Autowired
	private IAllocationDetailDao allocationDetailDao;

	@Autowired
	private IStockDetailService stockDetailService;

	@Override
	public List<AllocationDetail> getAllocationDetailById(Integer tenantId, String orderId) {
		List<AllocationDetail> list = new ArrayList<AllocationDetail>();
		if (!StringUtils.isEmpty(orderId)) {
			list = allocationDetailDao.findDetailById(tenantId, orderId);
		}
		return list;
	}

	@Override
	public void saveGoodsFromAllocation(UserSession sessionUser, DynamicExchangeEntity entity, String allocationCode) {

		// 1. 获得库存数据对象
		List<StockDetail> stockDetails = getStockDetails(sessionUser.getTenantId(), entity);
		if (stockDetails == null || stockDetails.size() == 0) {
			return;
		}
		// 2. 保存st_stockdetail表数据
		stockDetailService.addStockDetail(stockDetails);

		// 3. 保存分配订单主表数据
		Allocation allocation = getAllocations(sessionUser.getUserId(), stockDetails, allocationCode);
		allocationDetailDao.addAllocation(allocation);

		// 4. 保存分配订单明细表数据
		List<AllocationDetail> allocationDetails = getAllocationDetails(stockDetails, allocation.getAllocationId());
		allocationDetailDao.addAllocationDetail(allocationDetails);
	}

	@Override
	public void saveGoodsFromStockDetail(UserSession sessionUser, DynamicExchangeEntity entity, String allocationCode) {
		// 1. 获得库存数据对象
		List<StockDetail> stockDetails = getStockDetailsBySeqNo(sessionUser, entity);
		if (stockDetails == null || stockDetails.size() == 0) {
			return;
		}
		// 2. 保存st_stockdetail表数据
		stockDetailService.addStockDetail(stockDetails);
	}

	/**
	 *
	 * 获得分配主表数据
	 *
	 * @param staffId 员工编号
	 * @param stockDetails 库存明细数据
	 * @param allocationCode 分配编号
	 * @return 分配主表数据列表
	 */
	private Allocation getAllocations(Integer staffId, List<StockDetail> stockDetails, String allocationCode) {
		Allocation allocation = new Allocation();
		allocation.setAllocationCode(allocationCode);
		allocation.setTenantId(stockDetails.get(0).getTenantId());
		allocation.setBranchCode(stockDetails.get(0).getBranchCode());
		allocation.setCustomerId(stockDetails.get(0).getCustomerId());
		allocation.setOrderId(stockDetails.get(0).getOrderId());
		allocation.setOperatorId(staffId);
		allocation.setOperateTime(new Date());
		return allocation;
	}

	/**
	 *
	 * 获得分配明细表数据
	 *
	 * @param stockDetails 库存明细数据
	 * @param allocationId 分配编号
	 * @return 分配明细数据
	 */
	private List<AllocationDetail> getAllocationDetails(List<StockDetail> stockDetails, Integer allocationId) {
		List<AllocationDetail> allocationDetails = new ArrayList<AllocationDetail>();
		for (StockDetail stockDetail : stockDetails) {
			AllocationDetail allocationDetail = new AllocationDetail();
			allocationDetail.setAllocationId(allocationId);
			allocationDetail.setTenantId(stockDetail.getTenantId());
			allocationDetail.setBranchCode(stockDetail.getBranchCode());
			allocationDetail.setCustomerId(stockDetail.getCustomerId());
			allocationDetail.setOrderId(stockDetail.getOrderId());
			allocationDetail.setGoodsId(stockDetail.getGoodsId());
			allocationDetail.setWarehouseCode(stockDetail.getWarehouseCode());
			allocationDetail.setSeqNo(stockDetail.getSeqNo());
			allocationDetail.setQuantity(stockDetail.getQuantity());
			if (!allocationDetails.contains(allocationDetail)) {
				allocationDetails.add(allocationDetail);
			}
		}
		return allocationDetails;
	}

	/**
	 *
	 * 获得库存数据对象
	 *
	 * @param tenantId 租户ID
	 * @param entity 动态实体对象
	 * @return 库存数据列表
	 */
	private List<StockDetail> getStockDetailsBySeqNo(UserSession sessionUser, DynamicExchangeEntity entity) {
		if (entity == null || entity.getMain() == null) {
			return null;
		}

		List<? extends IDynamicEntity> entityList = entity.getMain();
		List<StockDetail> stockDetails = new ArrayList<StockDetail>();
		Integer tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();

		for (Map<String, Object> item : entityList) {
			// 3. 把商品一件一件存放到仓位
			// 给要保存的仓位对象赋值
			StockDetail stockDetail = new StockDetail();
			stockDetail.setTenantId(tenantId);
			stockDetail.setBranchCode(branchCode);
			stockDetail.setOrderId((Integer) item.get("orderId"));
			stockDetail.setGoodsId((Integer) item.get("goodsId"));
			stockDetail.setWarehouseCode((String) item.get("warehouseCode"));
			stockDetail.setQuantity((Integer) item.get("quantity"));
			stockDetail.setStockType((String) item.get("stockType"));
			stockDetail.setPrefixCode((String) item.get("prefixCode"));
			stockDetail.setRowNo((Integer) item.get("rowNo"));
			stockDetail.setColumnNo((Integer) item.get("columnNo"));
			stockDetail.setLayerNo((Integer) item.get("layerNo"));
			stockDetail.setCustomerId((Integer) item.get("customerId"));
			stockDetail.setSeqNo((Integer) item.get("seqNo"));
			stockDetail.setStockinTime(new Date());
			stockDetails.add(stockDetail);
		}
		return stockDetails;
	}

	/**
	 *
	 * 获得库存数据对象
	 *
	 * @param tenantId 租户ID
	 * @param entity 动态实体对象
	 * @return 库存数据列表
	 */
	private List<StockDetail> getStockDetails(Integer tenantId, DynamicExchangeEntity entity) {
		if (entity == null || entity.getMain() == null) {
			return null;
		}

		List<? extends IDynamicEntity> entityList = entity.getMain();
		List<StockDetail> stockDetails = new ArrayList<StockDetail>();
		for (Map<String, Object> item : entityList) {
			// 1. 把商品存放在仓位中的序列转换为列表（是分配前商品已经存放的序列号）
			List<String> seqNoList = new ArrayList<String>();
			Object seqNosObj = item.get("seqNos");
			if (!StringUtils.isEmpty(seqNosObj)) {
				String[] seqNos = ((String) seqNosObj).split(",");
				seqNoList.addAll(Arrays.asList(seqNos));
			}

			// 本仓位一共存放了寄件商品
			Integer quantity = (Integer) item.get("quantity");

			// 2. 把商品分布放入库存，一个仓位有N件产品，就在st_stockdetail中保存N件产品
			if (quantity == null || quantity == 0) {
				continue;
			}

			String branchCode = (String) item.get("branchCode");
			Integer orderId = (Integer) item.get("orderId");
			Integer goodsId = (Integer) item.get("goodsId");
			String warehouseCode = (String) item.get("warehouseCode");
			String stockType = (String) item.get("stockType");
			String prefixCode = (String) item.get("prefixCode");
			Integer rowNo = (Integer) item.get("rowNo");
			Integer columnNo = (Integer) item.get("columnNo");
			Integer layerNo = (Integer) item.get("layerNo");
			Integer customerId = (Integer) item.get("customerId");
			Date stockInTime = new Date();
			Integer seqNoListCount = seqNoList.size();
			// 3. 把商品一件一件存放到仓位
			for (int i = 1; i <= quantity; i++) {
				// 给要保存的仓位对象赋值
				StockDetail stockDetail = new StockDetail();
				stockDetail.setTenantId(tenantId);
				stockDetail.setBranchCode(branchCode);
				stockDetail.setOrderId(orderId);
				stockDetail.setGoodsId(goodsId);
				stockDetail.setWarehouseCode(warehouseCode);
				stockDetail.setQuantity(1);
				stockDetail.setStockType(stockType);
				stockDetail.setPrefixCode(prefixCode);
				stockDetail.setRowNo(rowNo);
				stockDetail.setColumnNo(columnNo);
				stockDetail.setLayerNo(layerNo);
				stockDetail.setCustomerId(customerId);
				stockDetail.setSeqNos(seqNoList);
				stockDetail.setStockinTime(stockInTime);

				// 计算序列号
				Integer seqNo = 1;
				while (true) {
					if (seqNoListCount == 0) {
						stockDetail.setSeqNo(seqNo);
						seqNoList.add(seqNo.toString());
						seqNo++;
						break;
					} else {
						if (!seqNoList.contains(seqNo.toString())) {
							stockDetail.setSeqNo(seqNo);
							seqNoList.add(String.valueOf(seqNo));
							seqNo++;
							break;
						} else {
							seqNo++;
						}
					}
				}
				stockDetails.add(stockDetail);
			}
		}
		return stockDetails;
	}

	@Override
	public void addAllocationDetail(List<AllocationDetail> allocationDetails) {
		allocationDetailDao.addAllocationDetail(allocationDetails);
	}

	@Override
	public void addAllocation(Allocation allocation) {
		allocationDetailDao.addAllocation(allocation);
	}

}

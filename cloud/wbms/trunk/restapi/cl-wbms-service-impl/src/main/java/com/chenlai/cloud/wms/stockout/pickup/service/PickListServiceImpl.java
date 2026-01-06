/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.pickup.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail.StockDetailState;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrderGoods;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderGoodsService;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderService;
import com.chenlai.cloud.wms.stockout.pickup.dao.IPickListDao;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickList;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickListDetail;
import com.chenlai.cloud.wms.util.PickingListUtils;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseSequence;
import com.chenlai.cloud.wms.warehouse.service.IWarehouseSequenceService;

/**
 * 拣货清单实现类
 * 
 * @author swing.luo
 */
@Service("pickListService")
public class PickListServiceImpl implements IPickListService {

	@Autowired
	private IPickListDao pickListDao;

	@Autowired
	private IStockOutOrderGoodsService stockOutOrderGoodsService;

	@Autowired
	private IStockOutOrderService stockOutOrderService;

	@Autowired
	private IStockDetailService stockDetailService;

	@Autowired
	private IPickListDetailService pickListDetailService;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private IWarehouseSequenceService warehouseSequenceService;

	@Override
	public void save(Integer orderId, PickList pickList) {
		pickListDao.insert(pickList);
		// 保存拣货详情
		savePickListDetail(pickList.getTenantId(), orderId, pickList.getPickListId());
		// 设置出库订单状态为拣货中
		stockOutOrderService.updateState(pickList.getTenantId(), orderId, StockOutOrder.OutOrderState.IN_PICK.getValue());
	}

	@Override
	public List<PickList> getPickListByOrderId(Integer tenantId, Integer orderId) {
		return pickListDao.getPickListByOrderId(tenantId, orderId);
	}

	/**
	 * 
	 * 获取拣货详情
	 * 
	 * @param tenantId
	 * @param orderId
	 * @param pickListId
	 * @return
	 */
	private void savePickListDetail(Integer tenantId, Integer orderId, Integer pickListId) {
		List<PickListDetail> detailList = null;
		List<StockOutOrderGoods> goodsList = null;
		List<StockDetail> stockDetailList = null;
		List<Integer> stockDetailIds = null;
		PickListDetail pickListDetail = null;
		StockOutOrderGoods orderGoods = null;
		Integer goodsId = null;
		Integer quantity = null;
		String warehouseCode = null;
		Integer warehouseSeq = 0;
		Map<String, Integer> warehouseSeqMap = null;
		try {
			detailList = new ArrayList<PickListDetail>();
			stockDetailIds = new ArrayList<Integer>();

			goodsList = stockOutOrderGoodsService.getByOrderId(tenantId, orderId);
			// 判断出库订单的货物明细是否为空
			if (goodsList == null || goodsList.isEmpty()) {
				throw new CLException("w4004");
			}

			warehouseSeqMap = new HashMap<String, Integer>();
			for (int i = 0; i < goodsList.size(); i++) {
				orderGoods = goodsList.get(i);
				goodsId = orderGoods.getGoodsId();
				quantity = orderGoods.getQuantity();
				// 获取货物的库位存放详细信息
				stockDetailList = getGoodsStockDetailList(tenantId, goodsId, quantity);
				if (stockDetailList != null) {
					// 获取所有库位号
					for (StockDetail stockDetail : stockDetailList) {
						pickListDetail = conversionPickListDetail(orderId, pickListId, stockDetail);
						detailList.add(pickListDetail);
						stockDetailIds.add(stockDetail.getStockDetailId());
						// 设置库位序列号
						if (!StringUtils.equals(warehouseCode, stockDetail.getWarehouseCode())) {
							warehouseCode = stockDetail.getWarehouseCode();
							if (warehouseSeqMap.containsKey(warehouseCode)) {
								Integer seqNo = warehouseSeqMap.get(warehouseCode);
								pickListDetail.setPickSeqno(seqNo);
								continue;
							}
							warehouseSeq++;
						}
						pickListDetail.setPickSeqno(warehouseSeq);
					}
				}
			}
			// 保存拣货详情
			pickListDetailService.insertList(detailList);
			// 将库位状态修改为待下架
			stockDetailService.upadteState(tenantId, stockDetailIds, StockDetail.StockDetailState.WAIT_DOWN.getValue());
		} catch (Exception e) {
			throw e;
		} finally {
			goodsList = null;
			stockDetailList = null;
			pickListDetail = null;
			orderGoods = null;
			goodsId = null;
			quantity = null;
		}
	}

	/**
	 * 
	 * 获取货物的库位详细信息
	 *
	 * @param tenantId
	 * @param goodsId
	 * @param totalQuantity
	 * @return
	 */
	public List<StockDetail> getGoodsStockDetailList(Integer tenantId, Integer goodsId, Integer totalQuantity) {
		List<Map<String, Object>> resultList = null;
		List<String> pickWarehouseCodes = null;
		List<StockDetail> stockDetailList = null;
		int stockGoodsTotal = 0;
		Map<String, Integer> warehouseSeqMap = null;
		String warehouseCode = null;
		Integer seqNo = null;
		try {
			resultList = stockDetailService.getWarehouseInfoByGoodsId(tenantId, goodsId, StockDetailState.AVAILABLE.getValue());
			if (resultList == null || resultList.isEmpty()) {
				Goods goods = goodsService.findById(tenantId, goodsId);
				if (goods == null) {
					throw new CLException("w0001");// 不存在货物信息
				}
				throw new CLException("w3004", new String[] { goods.getGoodsCode() });// 当前库存不能满足该物品数量提取
			}
			// 库位序列号Map信息
			warehouseSeqMap = getWarehouseSeqMap(tenantId, resultList);
			// 设置库位序列号，并排序
			for (Map<String, Object> dynamicEntity : resultList) {
				stockGoodsTotal += (Integer) dynamicEntity.get("quantity");
				warehouseCode = (String) dynamicEntity.get("warehouseCode");
				seqNo = warehouseSeqMap.get(warehouseCode);
				if (seqNo == null) {
					seqNo = 0;
				}
				dynamicEntity.put("seqNo", seqNo);
			}
			// 判断货物库存是否满足拣货数量
			if (stockGoodsTotal < totalQuantity) {
				Goods goods = goodsService.findById(tenantId, goodsId);
				if (goods == null) {
					throw new CLException("w0001");// 不存在货物信息
				}
				throw new CLException("w3004", new String[] { goods.getGoodsCode() });// 当前库存不能满足该物品数量提取
			}
			// 仓位排序
			sortResult(resultList);
			// 需要拣货的库位号
			pickWarehouseCodes = filterWarehouseCodes(resultList, totalQuantity);
			stockDetailList = stockDetailService.getDetailListByGoodsIdAndWarehouseCodes(tenantId, goodsId, StockDetailState.AVAILABLE.getValue(),
					pickWarehouseCodes);
			if (stockDetailList.size() > totalQuantity) {
				return stockDetailList.subList(0, totalQuantity);
			}
			return stockDetailList;
		} catch (Exception e) {
			throw e;
		} finally {
			resultList = null;
			pickWarehouseCodes = null;
			stockDetailList = null;
			stockGoodsTotal = 0;
			warehouseCode = null;
		}
	}

	/**
	 * 
	 * 获取库位号序列的Map
	 *
	 * @param tenantId
	 * @param resultList
	 * @return
	 */
	public Map<String, Integer> getWarehouseSeqMap(Integer tenantId, List<Map<String, Object>> resultList) {
		Map<String, Integer> warehouseSeqMap = null;
		List<WarehouseSequence> warehouseSequenceList = null;
		List<String> warehouseCodes = null;
		String warehouseCode = null;
		WarehouseSequence model = null;// 查询条件
		try {

			warehouseSeqMap = new HashMap<String, Integer>();
			// 获取所有库位号
			warehouseCodes = new ArrayList<String>(resultList.size());
			for (Map<String, Object> dynamicEntity : resultList) {
				warehouseCode = (String) dynamicEntity.get("warehouseCode");
				warehouseCodes.add(warehouseCode);
			}
			model = new WarehouseSequence();
			model.setTenantId(tenantId);
			model.setWarehouseCodes(warehouseCodes);

			// 序号查询
			warehouseSequenceList = warehouseSequenceService.queryWarehouseSequence(model);
			if (warehouseSequenceList == null || warehouseSequenceList.isEmpty()) {
				return warehouseSeqMap;
			}
			for (WarehouseSequence sequence : warehouseSequenceList) {
				warehouseSeqMap.put(sequence.getWarehouseCode(), sequence.getSeqNo());
			}
			return warehouseSeqMap;
		} catch (Exception e) {
			// 获取库位线路的序列异常
			throw new CLException(e, "w4005", MessageHelper.getMessage("w4005"));
		} finally {
			warehouseSeqMap = null;
			warehouseSequenceList = null;
			warehouseCodes = null;
			warehouseCode = null;
			model = null;
		}

	}

	/**
	 * 
	 * 排序库位信息的结果
	 *
	 * @param resultList
	 */
	private static void sortResult(List<Map<String, Object>> resultList) {
		Collections.sort(resultList, new Comparator<Map<String, Object>>() {
			@Override
			public int compare(Map<String, Object> o1, Map<String, Object> o2) {
				return NumberUtils.toInt(o1.get("seqNo").toString()) - NumberUtils.toInt(o2.get("seqNo").toString());
			}
		});
	}

	/**
	 * 
	 * 过滤掉满足条件的库位信息
	 *
	 * @param resultList
	 * @param totalQuantity
	 * @return
	 */
	private static List<String> filterWarehouseCodes(List<Map<String, Object>> resultList, int totalQuantity) {
		List<String> pickWarehouseCodes = new ArrayList<String>();
		int diff = 0;
		int quantity = 0;
		String warehouseCode = null;
		try {
			diff = totalQuantity;
			for (Map<String, Object> map : resultList) {
				warehouseCode = (String) map.get("warehouseCode");
				quantity = NumberUtils.toInt(map.get("quantity").toString());
				diff -= quantity;
				pickWarehouseCodes.add(warehouseCode);
				if (diff <= 0) {
					break;
				}
			}
			return pickWarehouseCodes;
		} catch (Exception e) {
			throw e;
		} finally {
			pickWarehouseCodes = null;
			diff = 0;
			quantity = 0;
			warehouseCode = null;
		}
	}

	/**
	 * 
	 * 库位详情转换为拣货详情
	 *
	 * @param orderId
	 * @param pickListId
	 * @param stockDetail
	 * @return
	 */
	private PickListDetail conversionPickListDetail(Integer orderId, Integer pickListId, StockDetail stockDetail) {
		PickListDetail pickListDetail = new PickListDetail();
		pickListDetail.setPickListId(pickListId);
		pickListDetail.setOrderId(orderId);
		pickListDetail.setTenantId(stockDetail.getTenantId());
		pickListDetail.setGoodsId(stockDetail.getGoodsId());
		pickListDetail.setQuantity(stockDetail.getQuantity());
		pickListDetail.setTenantId(stockDetail.getTenantId());
		pickListDetail.setWareHouseCode(stockDetail.getWarehouseCode());
		pickListDetail.setStockDetailId(stockDetail.getStockDetailId());
		pickListDetail.setNgMark(stockDetail.getNgMark());
		pickListDetail.setGoodsNo(stockDetail.getGoodsNo());
		pickListDetail.setPickSeqno(stockDetail.getPickSeqno());
		return pickListDetail;
	}

	@Override
	public void deleteByOrderId(Integer tenantId, Integer orderId) {
		List<PickListDetail> detailList = pickListDetailService.getDetailsByOrderId(tenantId, orderId);
		List<Integer> stockDetailIds = new ArrayList<Integer>(detailList.size());
		for (PickListDetail detail : detailList) {
			stockDetailIds.add(detail.getStockDetailId());
		}
		// 将库存状态修改可用库存
		updateStockDetailStateByOrderId(tenantId, orderId, StockDetail.StockDetailState.AVAILABLE.getValue());
		// 将出库订单状态修改为 确认
		stockOutOrderService.updateState(tenantId, orderId, StockOutOrder.OutOrderState.CONFIRM.getValue());

		// 删除拣货清单
		pickListDao.deleteByOrderId(tenantId, orderId);
		// 删除拣货清单明细
		pickListDetailService.deleteByOrderId(tenantId, orderId);

	}

	@Override
	public void updateStockDetailStateByOrderId(Integer tenantId, Integer orderId, int state) {
		List<PickListDetail> detailList = pickListDetailService.getDetailsByOrderId(tenantId, orderId);
		List<Integer> stockDetailIds = new ArrayList<Integer>(detailList.size());
		for (PickListDetail detail : detailList) {
			stockDetailIds.add(detail.getStockDetailId());
		}
		// 将库存状态修改可用库存
		stockDetailService.upadteState(tenantId, stockDetailIds, state);
	}

	@Override
	public List<OrderGoods> getPickListGoods(Integer tenantId, Integer orderId) {
		List<PickListDetail> detailList = null;
		List<Goods> goodsList = null;
		List<Integer> goodsIds = null;
		PickingListUtils utils = null;
		try {
			detailList = pickListDetailService.getDetailsByOrderId(tenantId, orderId);
			if (detailList == null || detailList.isEmpty()) {
				return null;
			}
			goodsIds = new ArrayList<Integer>();
			for (PickListDetail detail : detailList) {
				if (!goodsIds.contains(detail.getGoodsId())) {
					goodsIds.add(detail.getGoodsId());
				}
			}
			goodsList = goodsService.findByIds(tenantId, goodsIds);
			utils = new PickingListUtils(detailList, goodsList);
			return utils.builder();
		} catch (Exception e) {
			throw e;
		} finally {
			detailList = null;
			goodsList = null;
			goodsIds = null;
			if (utils != null) {
				utils.release();
				utils = null;
			}
		}
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.GoodsType;
import com.chenlai.cloud.wms.goods.packagetype.service.IPackageTypeService;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail.StockDetailState;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetailExtensional;
import com.chenlai.cloud.wms.stock.stock.entity.StockGoods;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stock.stock.service.IStockService;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderGoodsService;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderService;
import com.chenlai.cloud.wms.stockout.order.service.IStockOutOrderGoodsService;

/**
 * 客户库存Controler.
 *
 * @author bruce.li
 *
 */
@RestController
@RequestMapping("/stock")
public class StockController {

	private static Logger log = LoggerFactory.getLogger(StockController.class);

	@Autowired
	private IStockService stockService;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private IStockDetailService stockDetailService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IStockInOrderGoodsService stockInOrderGoodsService;

	@Autowired
	private IStockInOrderService stockInOrderService;

	@Autowired
	private IStockOutOrderGoodsService stockOutOrderGoodsService;

	@Autowired
	private IPackageTypeService packageTypeService;

	/**
	 * 库存概要查询
	 *
	 * @param request
	 * @param branchCode
	 * @param waresHouseCode
	 * @param goodsCode 货物条码
	 * @param stockType
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "/querysummary", method = RequestMethod.POST)
	public StaticExchangeEntity<StockSearchSummary> getOrderSummary(String branchCode, String waresHouseCode, String goodsCode) {

		// 保存返回的结果
		StaticExchangeEntity<StockSearchSummary> stockInSummary = new StaticExchangeEntity<StockSearchSummary>();

		if (log.isInfoEnabled()) {
			log.info("branchCode: " + branchCode + "waresHouseCode: " + waresHouseCode + ";goodsCode:" + goodsCode);
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<StockDetail> stockDetails = stockDetailService.getStockDetail(tenantId, branchCode, goodsCode, waresHouseCode);
		Map<String, StockSearchSummary> searchResult = new HashMap<String, StockSearchSummary>();

		for (StockDetail stockDetail : stockDetails) {
			StockSearchSummary stockSearchResult = null;
			String key = stockDetail.getWarehouseCode() + ":" + stockDetail.getGoodsNo();
			if (searchResult.containsKey(key)) {
				stockSearchResult = searchResult.get(key);
				stockSearchResult.add();
			} else {
				stockSearchResult = new StockSearchSummary(stockDetail.getWarehouseCode(), stockDetail.getOrderId(), stockDetail.getGoodsId());
				Goods goods = goodsService.findById(tenantId, stockDetail.getGoodsId());
				stockSearchResult.setGoodsCode(goods.getGoodsCode());
				stockSearchResult.setGoodsName(goods.getGoodsName());
				stockSearchResult.setGoodsNo(stockDetail.getGoodsNo());
				searchResult.put(key, stockSearchResult);
			}
		}

		List<StockSearchSummary> details = new ArrayList<StockSearchSummary>(searchResult.values());
		stockInSummary.setMain(details);
		return stockInSummary;
	}

	/**
	 *
	 * 库位详情页面(infi.wang 2015-06-26根据二期需求修改，查询库位详情的方法彻底修改)
	 *
	 * @param condition 动态实体对象
	 * @param request HttpServletRequest对象
	 * @return 库位商品详情
	 */
	@SuppressWarnings("rawtypes")
	@RequestMapping(value = "warehouse/bywarehousecode/find", method = RequestMethod.POST)
	public StaticExchangeEntity findWarehouseByWarehouseCode(@RequestBody StaticExchangeEntity condition) {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// 验证数据
		String warehouseCode = "";
		Map<String, Object> map = condition.getSimpleCriteria();
		if (map != null) {
			if (map.get("warehouseCode") != null) {
				warehouseCode = (String) map.get("warehouseCode");
			}
		}
		// 1. 库位信息
		List<StockDetailExtensional> warehouseInfos = stockDetailService.findWarehouseByWarehouseCode(tenantId, warehouseCode);
		// 2. 货物明细
		List<StockDetailExtensional> goods = stockDetailService.findGoodsByWarehouseCode(tenantId, warehouseCode);
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("warehouseInfos", warehouseInfos);
		resultMap.put("goods", goods);
		condition.setExtraInfo(resultMap);
		return condition;
	}

	/**
	 *
	 * 商品库存汇总信息
	 *
	 * @param condition 动态实体对象
	 * @param request HttpServletRequest对象
	 * @return 库位商品详情
	 */
	@RequestMapping(value = "stocksummary/bygoods/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findStockSummaryByGoods(@RequestBody DynamicExchangeEntity condition) {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		DynamicExchangeEntity result = new DynamicExchangeEntity();
		// 查询条件
		String warehouseCode = null; // 库位号
		Integer customerId = null; // 客户Id
		Integer goodsId = null; // 商品Id
		String goodsCode = null; // 商品编码
		Integer orderId = null; // 订单Id
		String lotNo = null; // 批次号
		String queryStartStockIntime = null; // 入库时间 >=
		String queryEndStockIntime = null; // 入库时间 <=
		String goodsName = null; // 商品名称

		Map<String, Object> map = condition.getSimpleCriteria();
		if (map != null) {
			if (map.get("warehouseCode") != null) {
				warehouseCode = String.valueOf(map.get("warehouseCode").toString());
			}
			if (map.get("customerId") != null) {
				customerId = Integer.valueOf(map.get("customerId").toString());
			}
			if (map.get("goodsId") != null) {
				goodsId = Integer.valueOf(map.get("goodsId").toString());
			}
			if (map.get("goodsCode") != null) {
				goodsCode = String.valueOf(map.get("goodsCode").toString());
			}
			if (map.get("orderId") != null) {
				orderId = Integer.valueOf(map.get("orderId").toString());
			}
			if (map.get("lotNo") != null) {
				lotNo = String.valueOf(map.get("lotNo").toString());
			}
			if (map.get("operateTime") != null) {
				@SuppressWarnings("unchecked")
				List<String> stockInTime = (List<String>) map.get("operateTime");
				// 入库时间查询条件
				if (stockInTime != null) {
					String startTime = stockInTime.get(0);
					if (StringUtils.isNotBlank(startTime)) {
						queryStartStockIntime = startTime;
					}
					if (stockInTime.size() > 1 && StringUtils.isNotBlank(stockInTime.get(1))) {
						queryEndStockIntime = stockInTime.get(1);
					}
				}
			}
			if (map.get("goodsName") != null) {
				goodsName = String.valueOf(map.get("goodsName").toString());
			}
		}
		List<IDynamicEntity> main = stockService.findStockSummaryByGoods(tenantId, warehouseCode, customerId, goodsId, goodsCode, orderId, lotNo,
				queryStartStockIntime, queryEndStockIntime, goodsName);
		result.setMain(main);
		return result;
	}

	/**
	 *
	 * 查询客户库存概要
	 *
	 * @param request
	 * @param branchCode 所属仓库
	 * @return
	 */
	@RequestMapping(value = "/query/summary", method = RequestMethod.POST)
	public StaticExchangeEntity<StockGoods> queryStock(String branchCode) {
		StaticExchangeEntity<StockGoods> resp = new StaticExchangeEntity<StockGoods>();
		Map<String, List<StockGoods>> resultMap = new HashMap<String, List<StockGoods>>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		if (!StringUtils.isEmpty(branchCode)) {
			Integer customerId = userSession.getCustomerId();
			// 过滤重复货品,利用set集合,并根据分类统计货品数量。
			Set<StockGoods> stockGoodsSet = new HashSet<StockGoods>();
			List<Goods> goodsList = goodsService.findByCustomerId(tenantId, branchCode, customerId);
			// 实际可用货物库存数量
			Map<String, Integer> countByBarCode = new HashMap<String, Integer>();
			// 不区分货物状态的库存数量
			Map<String, Integer> allCountByBarCode = new HashMap<String, Integer>();
			for (int i = 0, j = goodsList.size(); i < j; i++) {
				Goods goods = goodsList.get(i);
				int fact_sum = stockDetailService.getStockQuantityByGoodsId(tenantId, branchCode, goods.getGoodsId());
				int[] states = { StockDetailState.ARRIVE.getValue(), StockDetailState.IN_UP.getValue(), StockDetailState.AVAILABLE.getValue(),
						StockDetailState.WAIT_DOWN.getValue(), StockDetailState.WAIT_OUT.getValue() };
				int all_count_sum = stockDetailService.findStockDetailByNotStates(tenantId, goods.getGoodsId(), states);
				// 基于barCode统计货品库存数量
				if (countByBarCode.containsKey(goods.getBarCode())) {
					Integer oldCount = countByBarCode.get(goods.getBarCode());
					countByBarCode.put(goods.getBarCode(), oldCount + fact_sum);
					Integer allOldCount = allCountByBarCode.get(goods.getBarCode());
					allCountByBarCode.put(goods.getBarCode(), allOldCount + all_count_sum);
				} else {
					countByBarCode.put(goods.getBarCode(), fact_sum);
					allCountByBarCode.put(goods.getBarCode(), all_count_sum);
				}
				StockGoods stockGoods = new StockGoods();
				stockGoods.setBrand(goods.getBrand());
				stockGoods.setBarCode(goods.getBarCode());
				stockGoods.setImgUrl(goods.getImgUrl());
				stockGoods.setGoodsTypeName(goods.getGoodsTypeName());
				stockGoods.setGoodsName(goods.getGoodsName());
				stockGoodsSet.add(stockGoods);
			}
			// 根据分类名进行分组
			for (StockGoods obj : stockGoodsSet) {
				Integer count = countByBarCode.get(obj.getBarCode());
				Integer allcount = allCountByBarCode.get(obj.getBarCode());
				String goodsTypeName = obj.getGoodsTypeName();
				obj.setQuantity(count);
				obj.setAllStockQuantity(allcount);
				if (resultMap.containsKey(goodsTypeName)) {
					resultMap.get(goodsTypeName).add(obj);
				} else {
					List<StockGoods> stockGoodsList = new ArrayList<StockGoods>();
					stockGoodsList.add(obj);
					resultMap.put(goodsTypeName, stockGoodsList);
				}
			}
			resp.setExtraEntities(resultMap);
		} else {
			resp.setErrorCode("w20001");
			resp.setErrorMessage(MessageHelper.getMessage("w20001"));
		}
		return resp;
	}

	/**
	 *
	 * 查询货物明细
	 *
	 * @param request
	 * @param branchCode 所属仓库
	 * @param goodsId 商品id
	 * @return
	 */
	@RequestMapping(value = "/query/detail", method = RequestMethod.POST)
	public StaticExchangeEntity<StockDetail> queryDetail(String branchCode, String barCode) {
		StaticExchangeEntity<StockDetail> resp = new StaticExchangeEntity<StockDetail>();
		if (!StringUtils.isEmpty(branchCode) && !StringUtils.isEmpty(barCode)) {
			List<StockDetail> stockDetails = new ArrayList<StockDetail>();
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();
			Integer customerId = userSession.getCustomerId();
			List<Goods> goodslist = goodsService.findByBarCode(tenantId, branchCode, barCode, customerId);
			if (goodslist != null && goodslist.size() > 0) {
				for (int i = 0, j = goodslist.size(); i < j; i++) {
					StockDetail stockDetail = new StockDetail();
					Goods goods = goodslist.get(i);
					if (goods != null) {
						int fact_sum = stockDetailService.getStockQuantityByGoodsId(tenantId, branchCode, goods.getGoodsId());
						int[] states = { StockDetailState.ARRIVE.getValue(), StockDetailState.IN_UP.getValue(),
								StockDetailState.AVAILABLE.getValue(), StockDetailState.WAIT_DOWN.getValue(), StockDetailState.WAIT_OUT.getValue() };
						int all_count_sum = stockDetailService.findStockDetailByNotStates(tenantId, goods.getGoodsId(), states);
						GoodsType goodsType = goodsService.findGoodsTypeById(tenantId, goods.getGoodsTypeId());
						if (goodsType != null) {
							String strGoodsSku = getGoodsSku(goods, goodsType);
							stockDetail.setGoodsSku(strGoodsSku);
						}
						stockDetail.setAllStockQuantity(all_count_sum);
						stockDetail.setGoodsId(goods.getGoodsId());
						stockDetail.setQuantity(fact_sum);
						stockDetail.setGoodsName(goods.getGoodsName());
						stockDetail.setGoodsCode(goods.getGoodsCode());
						stockDetail.setGoodsImgUrl(goods.getImgUrl());
						stockDetails.add(stockDetail);
					}
				}
			}
			resp.setMain(stockDetails);
		} else {
			resp.setErrorCode("w20001");
			resp.setErrorMessage(MessageHelper.getMessage("w20001"));
		}
		return resp;
	}

	/**
	 *
	 * 获取货物属性，返回json
	 *
	 * @param goods 货物
	 * @param goodsType 货色类型模版
	 * @return
	 */
	private String getGoodsSku(Goods goods, GoodsType goodsType) {
		Map<String, String> resultMap = new HashMap<String, String>();
		// @@check 重复执行代码：goods.getExt...， 需提取到变量 - Tony
		if (!StringUtils.isEmpty(goods.getExt1()) && !StringUtils.isEmpty(goodsType.getExtprop1())) {
			resultMap.put(goodsType.getExtprop1(), goods.getExt1());
		}
		if (!StringUtils.isEmpty(goods.getExt2()) && !StringUtils.isEmpty(goodsType.getExtprop2())) {
			resultMap.put(goodsType.getExtprop2(), goods.getExt2());
		}
		if (!StringUtils.isEmpty(goods.getExt3()) && !StringUtils.isEmpty(goodsType.getExtprop3())) {
			resultMap.put(goodsType.getExtprop3(), goods.getExt3());
		}
		if (!StringUtils.isEmpty(goods.getExt4()) && !StringUtils.isEmpty(goodsType.getExtprop4())) {
			resultMap.put(goodsType.getExtprop4(), goods.getExt4());
		}
		if (!StringUtils.isEmpty(goods.getExt5()) && !StringUtils.isEmpty(goodsType.getExtprop5())) {
			resultMap.put(goodsType.getExtprop5(), goods.getExt5());
		}
		if (!StringUtils.isEmpty(goods.getExt6()) && !StringUtils.isEmpty(goodsType.getExtprop6())) {
			resultMap.put(goodsType.getExtprop6(), goods.getExt6());
		}
		if (!StringUtils.isEmpty(goods.getExt7()) && !StringUtils.isEmpty(goodsType.getExtprop7())) {
			resultMap.put(goodsType.getExtprop7(), goods.getExt7());
		}
		if (!StringUtils.isEmpty(goods.getExt8()) && !StringUtils.isEmpty(goodsType.getExtprop8())) {
			resultMap.put(goodsType.getExtprop8(), goods.getExt8());
		}
		if (!StringUtils.isEmpty(goods.getExt9()) && !StringUtils.isEmpty(goodsType.getExtprop9())) {
			resultMap.put(goodsType.getExtprop9(), goods.getExt9());
		}
		if (!StringUtils.isEmpty(goods.getExt10()) && !StringUtils.isEmpty(goodsType.getExtprop10())) {
			resultMap.put(goodsType.getExtprop10(), goods.getExt10());
		}
		return JSON.toJSONString(resultMap);
	}

	/**
	 * 返回PDA的接口类
	 *
	 * @author Bill XU
	 *
	 */
	@SuppressWarnings("unused")
	private class StockSearchSummary extends AbstractStaticEntity {

		private static final long serialVersionUID = 4956133141832348317L;

		private String wareHouseCode;

		private Integer orderId;

		private Integer goodsId;

		private String goodsCode;

		private String goodsName;

		private int quantity;

		private String goodsNo;

		public StockSearchSummary(String wareHouseCode, Integer orderId, Integer goodsId) {
			super();
			this.wareHouseCode = wareHouseCode;
			this.orderId = orderId;
			this.goodsId = goodsId;
			this.quantity = 1;
		}

		public String getWareHouseCode() {
			return wareHouseCode;
		}

		public void setWareHouseCode(String wareHouseCode) {
			this.wareHouseCode = wareHouseCode;
		}

		public Integer getGoodsId() {
			return goodsId;
		}

		public void setGoodsId(Integer goodsId) {
			this.goodsId = goodsId;
		}

		public String getGoodsCode() {
			return goodsCode;
		}

		public void setGoodsCode(String goodsCode) {
			this.goodsCode = goodsCode;
		}

		public String getGoodsName() {
			return goodsName;
		}

		public void setGoodsName(String goodsName) {
			this.goodsName = goodsName;
		}

		public int getQuantity() {
			return quantity;
		}

		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}

		public void add() {
			this.quantity++;
		}

		public Integer getOrderId() {
			return orderId;
		}

		public void setOrderId(Integer orderId) {
			this.orderId = orderId;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + getOuterType().hashCode();
			result = prime * result + ((goodsId == null) ? 0 : goodsId.hashCode());
			result = prime * result + ((orderId == null) ? 0 : orderId.hashCode());
			result = prime * result + ((wareHouseCode == null) ? 0 : wareHouseCode.hashCode());
			return result;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj) {
				return true;
			}
			if (obj == null) {
				return false;
			}
			if (getClass() != obj.getClass()) {
				return false;
			}
			StockSearchSummary other = (StockSearchSummary) obj;
			if (!getOuterType().equals(other.getOuterType())) {
				return false;
			}
			if (goodsId == null) {
				if (other.goodsId != null) {
					return false;
				}
			} else if (!goodsId.equals(other.goodsId)) {
				return false;
			}
			if (orderId == null) {
				if (other.orderId != null) {
					return false;
				}
			} else if (!orderId.equals(other.orderId)) {
				return false;
			}
			if (wareHouseCode == null) {
				if (other.wareHouseCode != null) {
					return false;
				}
			} else if (!wareHouseCode.equals(other.wareHouseCode)) {
				return false;
			}
			return true;
		}

		private StockController getOuterType() {
			return StockController.this;
		}

		public String getGoodsNo() {
			return goodsNo;
		}

		public void setGoodsNo(String goodsNo) {
			this.goodsNo = goodsNo;
		}

	}

	/**
	 * 库位详细接口信息
	 *
	 * @param request
	 * @param orderId
	 * @param goodsId
	 * @param waresHouseCode
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "querydetail", method = RequestMethod.POST)
	public StaticExchangeEntity<StockGoods> getOrderdetail(String goodsNo, String wareHouseCode) {
		// 保存返回的结果
		StaticExchangeEntity<StockGoods> res = new StaticExchangeEntity<StockGoods>();
		if (log.isInfoEnabled()) {
			log.info("wareHouseCode: " + wareHouseCode);
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		StockDetail stockDetail = stockDetailService.findByWarehouseCodeAndGoodsNo(tenantId, goodsNo, wareHouseCode);
		if (stockDetail != null) {
			List<StockGoods> stockGoodsList = new ArrayList<StockGoods>();
			StockGoods stockGoods = new StockGoods();
			Goods goods = goodsService.findById(tenantId, stockDetail.getGoodsId());
			if (goods != null) {
				GoodsType goodsType = goodsService.findGoodsTypeById(tenantId, goods.getGoodsTypeId());
				String goodSku = getGoodsSku(goods, goodsType);
				stockGoods.setGoodsSku(goodSku);
				stockGoods.setGoodsTypeName(goodsType.getGoodsTypeName());
				stockGoods.setPackageTypeName(goods.getPackageTypeName());
			}
			try {
				IDynamicEntity dynamicEntity = dynamicEntityService.findById(tenantId, "pub_customer", userSession.getCustomerId());
				stockGoods.setCustomerCode((String) dynamicEntity.getValue("customerCode"));
				stockGoods.setCustomerName((String) dynamicEntity.getValue("customerShortName"));
				stockGoodsList.add(stockGoods);
				res.setMain(stockGoodsList);

			} catch (SQLException e) {
				log.error("查询客户出错:", e);
				res.setErrorCode("p1006");
				res.setErrorMessage(MessageHelper.getMessage("p1006"));
			}
		}
		return res;
	}

}

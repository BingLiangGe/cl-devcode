/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.prestockin;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.common.WMSConstant;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.GoodsType;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail.StockDetailState;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrderGoods;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderGoodsService;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderService;
import com.chenlai.cloud.wms.stockin.prestockin.entity.PreStockInScan;
import com.chenlai.cloud.wms.stockin.prestockin.service.IPreStockInService;
import com.chenlai.cloud.wms.stockin.stockin.service.IStockInScanService;

/**
 * PDA收货查询及收货数据上传
 *
 * @author Bill Xu
 */

@RestController
@RequestMapping("/prestock")
public class PreStockInController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IStockInOrderService stockInOrderService;

	@Autowired
	private IPreStockInService preStockInService;

	@Autowired
	private IStockInScanService stockInScanService;

	@Autowired
	private IStockInOrderGoodsService stockInOrderGoodsService;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private IStockDetailService stockDetailService;

	/**
	 * 查询收货概要信息
	 *
	 * @param request
	 * @param customerId 客户id
	 * @param branchCode 所属仓库
	 * @param orderDate 下单时间
	 * @param orderCode 订单号
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "/order/querysummary", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInOrder> getOrderSummary(String branchCode, String customerId, String orderCode, String orderDate) {
		// 保存返回的结果
		StaticExchangeEntity<StockInOrder> stockInSummary = new StaticExchangeEntity<StockInOrder>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		if (log.isInfoEnabled()) {
			log.info("tenantId: " + tenantId + ";branchCode:" + branchCode + ";customerId: " + customerId + ";orderCode:" + orderCode + ";orderDate:"
					+ orderDate);
		}
		List<StockInOrder> stockOrders = new ArrayList<StockInOrder>();
		// 收货
		stockOrders = stockInOrderService.getStockInOrderSummary(tenantId, branchCode, customerId, orderCode, new String[] {
				WMSConstant.STOCKIN_STATUS_THREE, WMSConstant.STOCKIN_STATUS_FOUR }, orderDate);
		for (StockInOrder stockOrder : stockOrders) {
			try {
				IDynamicEntity dynamicEntity = dynamicEntityService.findById(tenantId, "pub_customer", stockOrder.getCustomerId());
				stockOrder.setCustomerCode((String) dynamicEntity.getValue("customerCode"));
				stockOrder.setCustomerName((String) dynamicEntity.getValue("customerShortName"));
			} catch (SQLException e) {
				log.error("查询客户出错:", e);
				stockInSummary.setErrorCode("p1006");
				stockInSummary.setErrorMessage(MessageHelper.getMessage("p1006"));
			}
		}
		stockInSummary.setMain(stockOrders);
		return stockInSummary;
	}

	/**
	 * 查询入库详细信息
	 *
	 * @param request
	 * @param orderId
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "/order/detail", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInOrderGoods> getOrderDetail(String orderId) {
		// 保存返回的结果
		StaticExchangeEntity<StockInOrderGoods> stockInGoods = new StaticExchangeEntity<StockInOrderGoods>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		if (log.isInfoEnabled()) {
			log.info("orderId:" + orderId);
		}
		List<StockInOrderGoods> stockOrderGoods = stockInOrderGoodsService.getOrderGoodsById(tenantId, orderId);
		for (StockInOrderGoods stockOrderGood : stockOrderGoods) {
			Goods good = goodsService.findById(tenantId, stockOrderGood.getGoodsId());
			if (good != null) {
				GoodsType goodsType = goodsService.findGoodsTypeById(tenantId, good.getGoodsTypeId());
				if (goodsType != null) {
					String goodsSku = getGoodsSku(good, goodsType);
					stockOrderGood.setGoodsCode(good.getGoodsCode());
					stockOrderGood.setGoodsName(good.getGoodsName());
					stockOrderGood.setGoodsSku(goodsSku);
					stockOrderGood.setBarCode(good.getBarCode());
				}
			}
		}
		stockInGoods.setMain(stockOrderGoods);
		return stockInGoods;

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
		// @@check 重复执行代码：goods.getExt..., 需提取到变量 - Tony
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
	 * 收货扫描上传
	 *
	 * @param request
	 * @param orderId
	 * @return
	 * @author Bill Xu
	 */
	@RequestMapping(value = "/order/commit", method = RequestMethod.POST)
	public StaticExchangeEntity<PreStockInScan> commitStockIn(@RequestBody StaticExchangeEntity<PreStockInScan> entity) {
		List<PreStockInScan> preStockInScans = entity.getMain();
		if (preStockInScans == null) {
			entity.setErrorCode("w20001");
			entity.setErrorMessage(MessageHelper.getMessage("w20001"));
			return entity;
		}
		Integer orderId = null;
		String branchCode = "";

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		orderId = preStockInScans.get(0).getOrderId();
		branchCode = preStockInScans.get(0).getBranchCode();
		preStockInService.commitPreDataAndSaveStock(tenantId, branchCode, preStockInScans);
		// 判断是否收货完成
		String checkResult = preStockInService.checkPreIsFinish(tenantId, orderId);
		if (!StringUtils.isEmpty(checkResult) && WMSConstant.YES_FINISH_ERROR.equals(checkResult)) {
			List<Integer> orderIds = new ArrayList<Integer>();
			orderIds.add(orderId);
			// 收货完成，入库单状态改为已收货,货物状态改为到货
			stockInOrderService.updateStateByOrderId(tenantId, orderId, Integer.parseInt(WMSConstant.STOCKIN_STATUS_FIVE));
			stockDetailService.updateStockDetailState(StockDetailState.ARRIVE.getValue(), null, tenantId, branchCode, orderIds, null);
		} else if (!StringUtils.isEmpty(checkResult) && WMSConstant.NOT_FINISH_ERROR.equals(checkResult)) {
			// 收货未完成，入库单状态改为收货中
			stockInOrderService.updateStateByOrderId(tenantId, orderId, Integer.parseInt(WMSConstant.STOCKIN_STATUS_FOUR));
		}
		return entity;
	}
}

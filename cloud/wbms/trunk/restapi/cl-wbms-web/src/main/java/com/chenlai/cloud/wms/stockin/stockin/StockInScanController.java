/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.stockin;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.common.WMSConstant;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail;
import com.chenlai.cloud.wms.stock.stock.entity.StockDetail.StockDetailState;
import com.chenlai.cloud.wms.stock.stock.service.IStockDetailService;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderService;
import com.chenlai.cloud.wms.stockin.prestockin.entity.PreStockInScan;
import com.chenlai.cloud.wms.stockin.prestockin.service.IPreStockInService;
import com.chenlai.cloud.wms.stockin.stockin.entity.StockInScan;
import com.chenlai.cloud.wms.stockin.stockin.entity.StockInScanExtended;
import com.chenlai.cloud.wms.stockin.stockin.service.IStockInScanService;

/**
 * PDA上架信息上传
 *
 * @author Bill XU
 */

@RestController
@RequestMapping("/stockinscan")
public class StockInScanController {

	@Autowired
	private IStockInScanService stockInScanService;

	@Autowired
	private IStockInOrderService stockInOrderService;

	@Autowired
	private IPreStockInService preStockInService;

	@Autowired
	private IStockDetailService stockDetailService;

	/**
	 * 查询上架扫描表的统计数据
	 *
	 * @param request
	 * @param orderId
	 * @return
	 */
	@RequestMapping(value = "/count/find", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInScanExtended> findStockInScanCountByCriteria(@RequestBody StaticExchangeEntity<StockInScanExtended> entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<StockInScanExtended> stockInScanCountList = stockInScanService.findStockInScanCountByCriteria(tenantId);
		entity.setMain(stockInScanCountList);
		return entity;
	};

	/**
	 * 查询上架扫描表商品明细数据
	 *
	 * @param request
	 * @param orderId
	 * @return
	 */
	@RequestMapping(value = "/detail/find", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInScanExtended> findStockInScanDetailForAffirm(@RequestBody StaticExchangeEntity<StockInScanExtended> entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> criteriaMap = entity.getSimpleCriteria();
		Integer orderId = (Integer) criteriaMap.get("orderId");
		List<StockInScanExtended> stockInScanCountList = stockInScanService.findStockInScanDetailForAffirm(tenantId, orderId);
		entity.setMain(stockInScanCountList);
		return entity;
	};

	/**
	 * 查询库存表商品明细数据
	 *
	 * @param request
	 * @param orderId
	 * @return
	 */
	@RequestMapping(value = "/stock/find", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInScanExtended> findStockDetailForAffirm(@RequestBody StaticExchangeEntity<StockInScanExtended> entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> criteriaMap = entity.getSimpleCriteria();
		Integer orderId = (Integer) criteriaMap.get("orderId");
		List<StockInScanExtended> stockInScanCountList = stockInScanService.findStockDetailForAffirm(tenantId, orderId);
		entity.setMain(stockInScanCountList);
		return entity;
	};

	/**
	 * 上架详细信息上传
	 *
	 * @entity 数据
	 * @param request
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "/order/commit", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInScan> commitStockInScan(@RequestBody StaticExchangeEntity<StockInScan> entity, HttpServletRequest request) {
		List<StockInScan> stockInScansStrJson = entity.getMain();
		if (stockInScansStrJson == null) {
			entity.setErrorCode("w20001");
			entity.setErrorMessage(MessageHelper.getMessage("w20001"));
			return entity;
		}
		String branchCode = "";
		List<StockDetail> stockDetails = new ArrayList<StockDetail>();
		Set<Integer> orderIds = new HashSet<Integer>();// 本次上架的货物所属订单集合
		Set<String> goodsNos = new HashSet<String>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		if (stockInScansStrJson != null && stockInScansStrJson.size() > 0) {
			branchCode = stockInScansStrJson.get(0).getBranchCode();
			for (StockInScan stockInScan : stockInScansStrJson) {
				String goodsNo = stockInScan.getGoodsNo();
				goodsNos.add(goodsNo);
				StockDetail stockDetail = stockDetailService.findByGoodsNo(tenantId, goodsNo);
				if (stockDetail != null && stockDetail.getState() == StockDetailState.AVAILABLE.getValue()) {
					entity.setErrorCode("w20007");
					entity.setErrorMessage(MessageHelper.getMessage("w20007", new Object[] { goodsNo }));
					return entity;
				}
				PreStockInScan preInScan = preStockInService.findByGoodsNo(tenantId, goodsNo);
				if (preInScan != null) {
					orderIds.add(preInScan.getOrderId());
					// 补充扫描数据
					stockInScan.setCustomerId(preInScan.getCustomerId());
					stockInScan.setGoodsId(preInScan.getGoodsId());
					stockInScan.setOrderId(preInScan.getOrderId());
					StockDetail stockdetail = new StockDetail();
					stockdetail.setTenantId(tenantId);
					packStockDetail(entity, stockdetail, stockInScan);
					if (!StringUtils.isEmpty(entity.getErrorCode())) {
						return entity;
					}
					stockDetails.add(stockdetail);
				} else {
					entity.setErrorCode("w20004");
					entity.setErrorMessage(MessageHelper.getMessage("w20004", new Object[] { stockInScan.getGoodsNo() }));
					return entity;
				}
			}
			stockInScanService.commitDateAndUpdateStock(tenantId, branchCode, stockInScansStrJson, stockDetails);
			List<Integer> orderIdsList = new ArrayList<Integer>(orderIds);
			// 订单状态改为入库中
			stockInOrderService.updateStockInOrderState(Integer.parseInt(WMSConstant.STOCKIN_STATUS_SIX), null, tenantId, branchCode, orderIdsList,
					userSession.getUserId(), new Date());
		}
		return entity;
	}

	/**
	 *
	 * 封装数据
	 * 
	 * @param stockdetail
	 * @param entity
	 * @param preInScan 收货数据
	 * @param stockInScan 上架数据
	 * @return
	 */
	private StaticExchangeEntity<StockInScan> packStockDetail(StaticExchangeEntity<StockInScan> entity, StockDetail stockdetail,
			StockInScan stockInScan) {
		if (stockInScan != null) {
			stockdetail.setGoodsNo(stockInScan.getGoodsNo());
			String warehouseCode = stockInScan.getWarehouseCode();
			stockdetail.setWarehouseCode(warehouseCode);
			if (warehouseCode.length() > 6) {
				stockdetail.setPrefixCode(warehouseCode.substring(0, warehouseCode.length() - 6));
				// 层warehouseCode后两位
				int layerno = Integer.parseInt(warehouseCode.substring((warehouseCode.length() - 2)));
				// 列warehouseCode倒数第三第四位
				int columnno = Integer.parseInt(warehouseCode.substring(warehouseCode.length() - 4, warehouseCode.length() - 2));
				// 行warehouseCode倒数第五第六位
				int rowno = Integer.parseInt(warehouseCode.substring(warehouseCode.length() - 6, warehouseCode.length() - 4));
				stockdetail.setLayerNo(layerno);
				stockdetail.setColumnNo(columnno);
				stockdetail.setRowNo(rowno);
				stockdetail.setStockinTime(stockInScan.getOperateTime());
			} else {
				entity.setErrorCode("w20006");
				entity.setErrorMessage(MessageHelper.getMessage("w20006", new Object[] { warehouseCode }));
			}
		}
		return entity;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.order;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.orderimport.IImportService;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrderGoods;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderService;

/**
 * 入库订单导入
 *
 * @author Arvin.yang
 */
@RestController
public class StockInOrderImportDataController {
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IStockInOrderService stockInOrderService;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private IImportService importService;

	// @@check 缺失注释 - Tony
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "stockin/importdata/uploadfile", method = RequestMethod.POST)
	public List<DynamicEntity> importExcelData(@RequestBody Map<String, Object> condition) throws Exception {
		Object importIdObj = condition.get("importId");
		Integer importId = null;
		if (importIdObj != null) {
			importId = NumberUtils.toInt(importIdObj.toString());
		}
		String boCode = (String) condition.get("bocode");
		String addfield0 = (String) condition.get("addfield0");
		List<String> excelHeader = (List<String>) condition.get("excelHeader");
		List<Map<String, Object>> exceldata = (List<Map<String, Object>>) condition.get("excelData");

		// 1. 记录时间
		SimpleDateFormat dataFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS");
		Date startDate = new Date();
		log.info("订单导入开始解析时间：" + dataFormat.format(startDate));

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 如果模板id为空，就要用bocode来查询到模板id
		if (importId == null || importId.equals(-1)) {
			// 1. 查询模板id
			importId = importService.findImportId(tenantId, boCode, addfield0, null, null);

			// 2. 如果没有查询到importId，就表示配置有错误，终止导入程序
			if (importId == null) {
				log.error("没有查询到该客户对应模板，就表示配置有错误，终止导入程序");
				throw new CLException("w1055");
			}
		}

		// 校验上传的数据
		List<DynamicEntity> result = stockInOrderService.importStockInOrder(excelHeader, exceldata, tenantId, importId, boCode);

		for (int i = 0, len = result.size(); i < len; i++) { // 标记是否存在错误信息，校验保存的时候需要用到
			DynamicEntity dynamicEntity = result.get(i);
			Object errMsg = dynamicEntity.getValue("errMsg");
			Object colErrMsg = dynamicEntity.getValue("colErrMsg");
			if (colErrMsg != null) {
				throw new CLException("w5000", new String[] { (String) colErrMsg });
			}
			if (errMsg != null && StringUtils.isNotEmpty(errMsg.toString())) {
				throw new CLException("w5001");
			}
		}
		// 1. 记录结束时间
		Date endDate = new Date();
		log.info("订单导入解析完成时间：" + dataFormat.format(endDate));
		long differenceSecond = (endDate.getTime() - startDate.getTime()) / 1000;
		log.info("订单导入数据解析用时：" + differenceSecond + "秒");
		return result;
	}

	/**
	 * 订单导入，提交数据
	 *
	 * @param entities
	 * @param request
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "stockin/importdata/importdata", method = RequestMethod.POST)
	public DynamicExchangeEntity saveStockInOrderByImport(@RequestBody DynamicExchangeEntity condition) throws Exception {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		Map<String, Object> extraInfo = new HashMap<String, Object>();

		List<IDynamicEntity> data = (List<IDynamicEntity>) condition.getMain();
		Map<String, StockInOrder> stockInOrdersMap = new HashMap<String, StockInOrder>();
		List<StockInOrderGoods> stockInOrderGoodsList = new ArrayList<StockInOrderGoods>();
		Map<String, Integer> totalQuantityMap = new HashMap<String, Integer>();

		// @@check 重复执行代码：data.size(), 提取到变量 - Tony
		for (int i = 0, count = data.size(), len = count; i < len; i++) {

			IDynamicEntity entity = data.get(i);

			String orderCode = (String) entity.get("orderCode"); // 取得订单编号

			if (totalQuantityMap.get(orderCode) != null && entity.get("orderCode").equals(orderCode)) {
				int totalQuantity = totalQuantityMap.get(orderCode).intValue();
				int orderQuantity = Integer.parseInt((String) entity.get("quantity"));
				totalQuantityMap.put(orderCode, totalQuantity + orderQuantity);
			} else {
				totalQuantityMap.put(orderCode, Integer.parseInt((String) entity.get("quantity")));
			}

			// 封装订单明细goods
			StockInOrderGoods stoInOrderGoods = new StockInOrderGoods();
			String goodsCode = (String) entity.get("goodsCode");
			if (goodsCode != null && !"".equals(goodsCode)) {
				Goods goods = goodsService.findByCode(tenantId, goodsCode);
				stoInOrderGoods.setGoodsId(goods.getGoodsId());
			}
			stoInOrderGoods.setLotNo(entity.get("lotNo") != null ? (String) entity.get("lotNo") : "");
			// @@check 重复执行代码：user.get..., 与user有关的代码均需提取到循环外 - Tony
			stoInOrderGoods.setTenantId(tenantId);
			stoInOrderGoods.setQuantity(entity.get("quantity") != null ? Integer.parseInt((String) entity.get("quantity")) : null);
			stoInOrderGoods.setOrderCode(orderCode);
			stockInOrderGoodsList.add(stoInOrderGoods);// 订单导入文件的每一行数据都是一个订单的明细数据

			Map<String, Object> idMap = (Map<String, Object>) entity.get("idMap");
			Integer customerId = 0;
			if (idMap != null) {
				Object customerObject = idMap.get("customerId");
				if (customerObject != null) {
					customerId = NumberUtils.toInt(customerObject.toString());
				}
			}
			// 入库订单主表
			if (stockInOrdersMap.get(orderCode) == null) {
				StockInOrder stockInOrder = new StockInOrder();
				stockInOrder.setOrderCode(orderCode);
				stockInOrder.setTenantId(tenantId);
				stockInOrder.setBranchCode(branchCode);
				stockInOrder.setOperatorId(userId);
				// @@check 重复执行代码：new Date(), 提取到循环外 - Tony
				stockInOrder.setOperateTime(new Date());

				stockInOrder.setCustomerName(entity.get("customerName") != null ? (String) entity.get("customerName") : null);
				stockInOrder.setOrderDate(entity.get("orderDate") != null ? new Date() : null);
				stockInOrder.setChargeMode(entity.get("chargeMode") != null ? 1 : 1);
				stockInOrder.setPickUp(entity.get("pickUp") != null ? 1 : 0);
				stockInOrder.setPickUpAddress(entity.get("pickUpAddress") != null ? (String) entity.get("pickUpAddress") : null);
				stockInOrder.setArrivingTime(entity.get("arrivingTime") != null ? DateUtil.parseISODate((String) entity.get("arrivingTime"))
						: new Date());

				stockInOrder.setCustomerId(customerId);
				Integer sales = (Integer) idMap.get("sales");
				stockInOrder.setSales(sales != null ? sales.toString() : "");
				stockInOrder.setTotalQuantity(0);
				stockInOrder.setUnStockQty(0);
				stockInOrder.setState(1);
				stockInOrdersMap.put(orderCode, stockInOrder);
			}
		}

		Iterator<String> iter = stockInOrdersMap.keySet().iterator();
		while (iter.hasNext()) {
			String key = iter.next();
			StockInOrder stockInOrder = stockInOrdersMap.get(key);
			// @@check 重复执行代码：totalQuantityMap.get(key), 提取到变量 - Tony
			stockInOrder.setTotalQuantity(totalQuantityMap.get(key));
			stockInOrder.setUnStockQty(totalQuantityMap.get(key));
		}

		try {
			stockInOrderService.saveStockInOrder(stockInOrdersMap, stockInOrderGoodsList);
			extraInfo.put("status", "入库订单保存成功");
		} catch (Exception e) {
			extraInfo.put("status", "入库订单保存失败");
		}
		condition.setExtraInfo(extraInfo);
		return condition;
	}
}

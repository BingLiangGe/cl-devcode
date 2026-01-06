/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.order;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrderGoods;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderGoodsService;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderService;

/**
 * 收货入库
 *
 * @author Bill Xu
 */
@SuppressWarnings("unchecked")
@RestController
public class PreStockInOrderController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IStockInOrderService stockInOrderService;

	@Autowired
	private IStockInOrderGoodsService stockInOrderGoodsService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	// @@check url太通用了，应带业务含义 - Tony
	@RequestMapping(value = "order/save", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInOrder> add(@RequestBody StaticExchangeEntity<StockInOrder> entity) {
		List<StockInOrder> stockInOrders = entity.getMain();
		Map<String, Object> extraInfo = new HashMap<String, Object>();
		if (stockInOrders == null || stockInOrders.size() == 0) {
			entity.setExtraInfo(extraInfo);
			extraInfo.put("status", 0);
			extraInfo.put("message", MessageHelper.getMessage("wi1103"));
			return entity;
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		Integer customerId = userSession.getCustomerId();
		// Integer staffId = userSession.getStaffId();

		StockInOrder stockInOrder = stockInOrders.get(0);
		if (stockInOrder.getCustomerId() == null) {
			stockInOrder.setCustomerId(customerId);
		}
		try {
			// 如果存在订单编号，那么则属于更新，如果不存在订单编号，则属于新增
			if (!StringUtils.isEmpty(stockInOrder.getOrderCode())) {
				stockInOrderService.updateStockInOrder(stockInOrder, tenantId, userId, branchCode);
				extraInfo.put("status", 1);
				extraInfo.put("message", MessageHelper.getMessage("wu1105"));
			} else {
				stockInOrder.setOrderCode(generateOrderNo(tenantId)); // 设置订单编号
				stockInOrderService.saveStockInOrder(stockInOrder, tenantId, userId, branchCode);
				if (stockInOrder.getOrderId() != null) {
					extraInfo.put("status", 1);
					extraInfo.put("orderId", stockInOrder.getOrderId());
					extraInfo.put("message", MessageHelper.getMessage("wi1104"));
				} else {
					extraInfo.put("status", 0);
					extraInfo.put("message", MessageHelper.getMessage("wi1103"));
				}
			}
		} catch (Exception e) {
			log.error("创建入库订单异常", e);
			extraInfo.put("status", 0);
			extraInfo.put("message", MessageHelper.getMessage("wi1103"));
		}
		entity.setExtraInfo(extraInfo);
		return entity;
	}

	/**
	 *
	 * 上清架单查询列表信息
	 *
	 * @param request
	 * @param clientNo 客户编号
	 * @param orderNo 订单编号
	 * @param salesName 业务员
	 * @param orderDate 订单日期
	 * @return
	 */
	@RequestMapping(value = "stockinorder/order/querydetail", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInOrder> findStockInOrderDetail(@RequestBody StaticExchangeEntity<StockInOrder> entity, String customerName,
			String orderCode, String salesName, String orderDate) {
		if (log.isInfoEnabled()) {
			log.info("customerName: " + customerName + ";orderCode:" + orderCode + ";orderDate:" + orderDate + ";salesName" + salesName);
		}
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();
		// 保存返回的结果
		List<StockInOrder> stockOrderDetail = new ArrayList<StockInOrder>();

		orderCode = (String) simpleCriteria.get("orderCode");

		customerName = (String) simpleCriteria.get("customerName");

		salesName = (String) simpleCriteria.get("salesName");

		orderDate = (String) simpleCriteria.get("orderDate");

		StockInOrder stockInorder = new StockInOrder();
		stockInorder.setOrderCode(orderCode);
		stockInorder.setCustomerName(customerName);
		stockInorder.setSales(salesName);
		stockInorder.setOrderDate(DateUtil.parseISODate(orderDate));
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		stockOrderDetail = stockInOrderService.findStockInOrderDetail(tenantId, customerName, orderCode, salesName, orderDate);
		entity.setMain(stockOrderDetail);
		return entity;
	}

	/**
	 *
	 * TODO.(这个方法暂时放在这个Controller)根据订单id查询货物id
	 *
	 * @param entity 动态实体对象
	 * @param request HttpServletRequest对象
	 * @return 订单数据
	 */
	@SuppressWarnings({ "rawtypes" })
	@RequestMapping(value = "stockinorder/goods/find", method = RequestMethod.POST)
	public StaticExchangeEntity findGoodsByOrderId(@RequestBody DynamicExchangeEntity entity) {
		StaticExchangeEntity returnEntity = new StaticExchangeEntity();
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<OrderGoods> orderGoodsList = stockInOrderService.findGoodsByOrderId(tenantId, entity);
		if (!orderGoodsList.contains(null) && orderGoodsList.size() > 0) {
			returnEntity.setMain(orderGoodsList);
		}
		return returnEntity;
	}

	/**
	 *
	 * 库位分配页面查询订单（wms一期的功能）
	 *
	 * @param entity 动态实体对象
	 * @param request HttpServletRequest对象
	 * @return 订单数据
	 */
	@RequestMapping(value = "stockinorder/byallocation/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findOrderByAllocation(@RequestBody DynamicExchangeEntity entity) {
		DynamicExchangeEntity returnEntity = new DynamicExchangeEntity();
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		returnEntity.setMain(stockInOrderService.findOrderByAllocation(userSession.getTenantId(), entity));
		return returnEntity;
	}

	/**
	 * 
	 * 查询入库订单信息（wms一期的功能）
	 *
	 * @param condition 静态实体对象
	 * @return 订单数据
	 */
	@RequestMapping(value = "stockinorder/findstockinorder", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInOrder> findStockInOrders(@RequestBody StaticExchangeEntity<StockInOrder> condition) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 用于填充出库订单的查询参数
		StockInOrder queryStockInOrder = new StockInOrder();
		queryStockInOrder.setTenantId(tenantId);

		// 验证数据
		Map<String, Object> criteriaMap = condition.getSimpleCriteria();
		condition.setMain(stockInOrderService.find(tenantId, branchCode, criteriaMap));
		return condition;
	}

	/**
	 * 入库订单查询模块 -->明细操作功能 （根据订单编号查询该订单的明细数据 ） @author arvin.yang
	 *
	 * @author arvin.yang
	 * @return
	 */
	@RequestMapping(value = "stockinorder/detail/byorderid/find", method = RequestMethod.POST)
	public StaticExchangeEntity<StockInOrderGoods> findStockInOrderDetailByOrderId(@RequestBody StaticExchangeEntity<StockInOrderGoods> condition) {
		Map<String, Object> map = condition.getSimpleCriteria();
		String orderId = String.valueOf(map.get("orderId"));
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		StaticExchangeEntity<StockInOrderGoods> datas = new StaticExchangeEntity<StockInOrderGoods>();
		List<StockInOrderGoods> stockInOrderGoodsList = stockInOrderGoodsService.findStockInOrderDetailByOrderId(tenantId, orderId);
		datas.setMain(stockInOrderGoodsList);
		return datas;
	}

	/**
	 *
	 * 生成入库订单号
	 *
	 * @param tenantId
	 * @return
	 */
	private String generateOrderNo(Integer tenantId) {
		DynamicEntity entity = new DynamicEntity();
		entity.setValue("systemDate", new Date());
		String boCode = "in_stockinorder", fieldCode = "ordercode";
		return sequenceRuleService.generateSeqRuleNumber(tenantId, boCode, fieldCode, entity);
	}

	/**
	 *
	 * 入库订单列表查询
	 *
	 * @param entities
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/stockinorder/findstockinorderslist", method = RequestMethod.POST)
	public DynamicExchangeEntity findStockInOrdersList(@RequestBody DynamicExchangeEntity condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();

		Map<String, Object> params = new HashMap<String, Object>();
		if (simpleCriteria != null) {
			// 时间条件
			List<String> orderDate = (List<String>) simpleCriteria.get("orderDate");// 查询时间
			if (orderDate != null && orderDate.size() > 0) {
				String start = orderDate.get(0);
				if (StringUtils.isNotEmpty(start)) {
					params.put("startTime", DateUtil.parseISODate(start));// 时间 下界
				}
				if (orderDate.size() > 1) {
					String end = orderDate.get(1);
					if (StringUtils.isNotEmpty(end)) {
						params.put("endTime", DateUtil.parseISODate(end));// 时间上界
					}
				}
			}
			// 多个订单号
			if (simpleCriteria.get("orderCode") != null) {
				String orderCodesStr = (String) simpleCriteria.get("orderCode");
				orderCodesStr = orderCodesStr.replace("\t", "");
				String[] orderCodes = orderCodesStr.split("\n");
				params.put("orderCodes", Arrays.asList(orderCodes));
			}
			Integer customerId = (Integer) simpleCriteria.get("customerId");
			params.put("tenantId", tenantId);
			params.put("customerId", customerId);
			params.put("branchCode", branchCode);
			params.put("state", simpleCriteria.get("state"));

		}
		condition.setMain(stockInOrderService.findStockInOrdersList(params));
		return condition;
	}

	/**
	 * 入库订单打印功能 查询该订单数据信息
	 *
	 * @param request http请求对象
	 * @param customerId 货主id
	 * @param orderId 入库订单id
	 * @return
	 */
	@SuppressWarnings("rawtypes")
	@RequestMapping(value = "/stockinorder/print/data/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findPrintStockInOrderData(HttpServletRequest request, String orderIds) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		List orderIdList = new ArrayList();
		if (orderIds != null) {
			String[] orderIdArray = orderIds.split(",");
			orderIdList = Arrays.asList(orderIdArray);
		}

		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		entity.setMain(stockInOrderService.findPrintStockInOrderData(tenantId, branchCode, orderIdList));
		return entity;
	}
}

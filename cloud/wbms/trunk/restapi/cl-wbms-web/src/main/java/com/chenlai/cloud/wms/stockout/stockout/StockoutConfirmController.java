/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.stockout;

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

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.wms.stockout.order.entity.StockOutOrder.OutOrderState;
import com.chenlai.cloud.wms.stockout.stockout.service.IStockoutConfirmService;

/**
 *
 * 下架确认controller
 *
 * @author abin.ge
 */
@RestController
@RequestMapping("/stockoutconfirm")
public class StockoutConfirmController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IStockoutConfirmService stockoutConfirmService;

	/**
	 * 下架确认清单查询
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findstockoutlist", method = RequestMethod.POST)
	public DynamicExchangeEntity findStockOutConfirmList(@RequestBody DynamicEntity entity) {
		Map<String, Object> simpleCriteria = entity.getValue("simpleCriteria");
		Map<String, Object> params = new HashMap<String, Object>(); // 用于存放查询的map
		if (simpleCriteria != null) {
			Object orderCodeObj = simpleCriteria.get("pickListCode");
			String[] orderCodeArray = null;
			if (orderCodeObj != null) {
				orderCodeArray = orderCodeObj.toString().split("\n");
				params.put("pickListCodes", orderCodeArray); // 订单号
			}

			// 获取订单时间并判断订单时间
			@SuppressWarnings("unchecked")
			List<String> etd = (List<String>) simpleCriteria.get("orderDate");
			if (etd != null && etd.size() > 0) {
				String start = etd.get(0);
				if (StringUtils.isNotEmpty(start)) {
					params.put("startTime", DateUtil.parseISODate(start));
				}
				if (etd.size() > 1) {
					String end = etd.get(1);
					if (StringUtils.isNotEmpty(end)) {
						params.put("endTime", DateUtil.parseISODate(end));
					}
				}
				// 获取委托客户
				// @@check 重复执行代码：simpleCriteria.get...() , 需提取到变量 - Tony
				if (simpleCriteria.get("customerId") != null) {
					params.put("customerId", simpleCriteria.get("customerId"));
				}
				// 获取收获客户 receiverName
				String receiverName = (String) simpleCriteria.get("receiverId");
				if (receiverName != null) {
					params.put("receiverId", receiverName);
				}
				// 获取送货地址
				String sendAddress = (String) simpleCriteria.get("sendAddress");
				if (sendAddress != null) {
					params.put("sendAddress", sendAddress);
				}
			}
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();
			String branchCode = userSession.getBranchCode();
			params.put("tenantId", tenantId); // 租户id
			params.put("branchCode", branchCode); // 网点编号
			params.put("state", OutOrderState.IN_PICK.getValue());// 出库单状态(1：已分配)
		}

		return stockoutConfirmService.findStockOutConfirmList(params);
	}

	/**
	 * 根据出库订单ID查询拣货清单库位分布、pda扫描拣货清单库位分布
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findstockoutdetail", method = RequestMethod.POST)
	public DynamicExchangeEntity findConfirmDetail(@RequestBody DynamicExchangeEntity entity) {

		UserSession userSession = UserSessionContext.getSessionContext();
		Map<String, Object> map = entity.getSimpleCriteria();
		// 根据出库订单ID查询对应商品信息接口调用
		Integer pickListId = (Integer) map.get("pickListId");

		List<IDynamicEntity> goodsWarehouseList = new ArrayList<IDynamicEntity>();
		try {
			goodsWarehouseList = stockoutConfirmService.findStockOutConfirmDetail(pickListId, userSession);
		} catch (SQLException e) {
			entity.setErrorCode("q0001");
			entity.setErrorMessage(MessageHelper.getMessage("q0001"));
			log.error("查询库位树异常", e);
		}
		DynamicExchangeEntity result = new DynamicExchangeEntity();
		result.setMain(goodsWarehouseList);
		return result;
	}

	/**
	 * 下架商品信息对比确认数据提交
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/savestockoutconfirmgoods", method = RequestMethod.POST)
	public DynamicExchangeEntity savestockoutconfirmgoods(@RequestBody DynamicExchangeEntity entity) {
		Map<String, Object> map = entity.getSimpleCriteria();
		// 需要从库位详情里面删除的商品列表
		@SuppressWarnings("unchecked")
		List<Map<String, Object>> deleteStockGoodsList = (List<Map<String, Object>>) map.get("stockGoodsDetail");
		// 获取参数拣货单ID
		Integer pickListId = (Integer) map.get("pickListId");
		Integer state = OutOrderState.CONFIRM.getValue();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		stockoutConfirmService.deleteStockDetailByPickListGoods(deleteStockGoodsList, tenantId, branchCode, pickListId, state);
		return entity;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.topeerorder;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.tms.stowage.topeerorderdetail.IToPeerOrderDetailService;
import com.chenlai.cloud.tms.stowage.topeerorderdetail.ToPeerOrderDetail;

/**
 * 转同行运单信息控制类
 * 
 * @author summer.wu
 */
@RestController
public class TopeerorderController {

	@Autowired
	private IToPeerOrderService toPeerOrderService;

	@Autowired
	private IUserService userService;

	@Autowired
	private IToPeerOrderDetailService toPeerOrderDetailService;

	private static Logger log = LoggerFactory.getLogger(TopeerorderController.class);

	/**
	 * 验证运单编号是否在转同行运单明细表里已经存在
	 * 
	 * @param waybillno
	 * @return Boolean
	 */
	@RequestMapping(value = "/topeerorder/findwaybillno", method = RequestMethod.POST)
	public Boolean findwaybillno(String waybillno, HttpServletRequest request) {
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();

		// 验证运单编号
		Boolean result = toPeerOrderDetailService.confirmWayBillNo(tenantId, waybillno);

		if (log.isInfoEnabled()) {
			log.info("验证运单编号:【" + waybillno + "】 的运单是否还未转出:" + result);
		}
		return result;
	}

	/**
	 * 保存转同行运单信息
	 *
	 * @param condition
	 * @param request
	 * @return condition
	 */
	@RequestMapping(value = "/topeerorder/savetopeerorder", method = RequestMethod.POST)
	public StaticExchangeEntity<ToPeerOrder> saveToPeerOrder(@RequestBody StaticExchangeEntity<ToPeerOrder> condition, HttpServletRequest request) {
		Map<String, Object> result = new HashMap<String, Object>();

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		String innerCode = sessionUser.getInnerCode();
		int userId = sessionUser.getUserId();
		List<ToPeerOrder> insertRows = ChangedEntitySplitter.getInsertedEntity(condition.getMain());
		if (insertRows == null) {
			insertRows = ChangedEntitySplitter.getUpdatedEntity(condition.getMain());
		}
		// 验证库存是否足够，运单是否存在，或者已经转出
		result = toPeerOrderService.confirmStockAndWayBillNo(insertRows, innerCode, tenantId, branchCode);
		Boolean key = (Boolean) result.get("result");
		if (!key) {
			condition.setErrorCode("保存失败");
			condition.setErrorMessage(result.get("message").toString());
			condition.setMain(null);
			return condition;
		}

		// 保存转同行运单和转同行运单明细
		toPeerOrderService.saveToPeerOrderAndDetail(insertRows, branchCode, tenantId, userId);

		condition.setExtraInfo(result);
		return condition;
	}

	/**
	 * 查询转同行运单信息
	 *
	 * @param condition
	 * @return StaticExchangeEntity<ToPeerOrder>
	 */
	@RequestMapping(value = "/topeerorder/querytopeerorder", method = RequestMethod.POST)
	public StaticExchangeEntity<ToPeerOrder> queryToPeerOrder(@RequestBody StaticExchangeEntity<ToPeerOrder> condition, HttpServletRequest request) {
		StaticExchangeEntity<ToPeerOrder> toPeerOrderResult = new StaticExchangeEntity<ToPeerOrder>();

		Map<String, Object> simpleCriteriaMap = condition.getSimpleCriteria();
		List<ToPeerOrder> toPeerOrders = null;

		if (log.isInfoEnabled()) {
			log.info("转同行查询");
		}

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		String innerCode = sessionUser.getInnerCode();
		int tenantId = sessionUser.getTenantId();

		// 查询转同行运单
		toPeerOrders = toPeerOrderService.findToPeerOrder(simpleCriteriaMap, innerCode, tenantId);
		toPeerOrderResult.setMain(toPeerOrders);

		return toPeerOrderResult;
	}

	/**
	 * 查询转同行运单详细信息
	 *
	 * @param topeerorderno
	 * @return StaticExchangeEntity<ToPeerOrderDetail>
	 */
	@RequestMapping(value = "/topeerorder/gettopeerorderdetail", method = RequestMethod.POST)
	public StaticExchangeEntity<ToPeerOrderDetail> queryToPeerOrderDetail(String topeerorderno, HttpServletRequest request) {
		StaticExchangeEntity<ToPeerOrderDetail> toPeerOrderResult = new StaticExchangeEntity<ToPeerOrderDetail>();

		if (log.isInfoEnabled()) {
			log.info("转同行明细查询");
		}

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		ToPeerOrderDetail toPeerOrderDetail = new ToPeerOrderDetail();
		toPeerOrderDetail.setTenantId(sessionUser.getTenantId());
		toPeerOrderDetail.setToPeerOrderNo(topeerorderno);

		// 查询转同行运单详细信息
		List<ToPeerOrderDetail> toPeerOrderDetails = toPeerOrderDetailService.findToPeerOrderDetail(toPeerOrderDetail);
		toPeerOrderResult.setMain(toPeerOrderDetails);

		return toPeerOrderResult;
	}

	/**
	 * 修改转同行运单信息
	 *
	 * @param condition
	 * @param request
	 * @return condition
	 */
	@RequestMapping(value = "/topeerorder/updatetopeerorder", method = RequestMethod.POST)
	public StaticExchangeEntity<ToPeerOrder> updateToPeerOrder(@RequestBody StaticExchangeEntity<ToPeerOrder> condition, HttpServletRequest request) {
		Map<String, Object> result = new HashMap<String, Object>();
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		String innerCode = sessionUser.getInnerCode();
		int userId = sessionUser.getUserId();
		List<ToPeerOrder> updateRows = ChangedEntitySplitter.getInsertedEntity(condition.getMain());
		if (updateRows == null) {
			updateRows = ChangedEntitySplitter.getUpdatedEntity(condition.getMain());
		}
		// 保存转同行运单和转同行运单明细
		result = toPeerOrderService.updateToPeerOrderDetail(updateRows, branchCode, innerCode, tenantId, userId);
		condition.setExtraInfo(result);
		return condition;
	}

	/**
	 * 删除转同行运单信息
	 *
	 * @param condition
	 * @param request
	 * @return condition
	 */
	@RequestMapping(value = "/topeerorder/deletetopeerorder", method = RequestMethod.POST)
	public Map<String, Object> deleteToPeerOrder(String topeerorderno, HttpServletRequest request) {
		Map<String, Object> result = new HashMap<String, Object>();
		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		int tenantId = sessionUser.getTenantId();
		toPeerOrderService.deleteToPeerOrderAndDetail(topeerorderno, tenantId);
		result.put("result", "success");
		return result;
	}

}

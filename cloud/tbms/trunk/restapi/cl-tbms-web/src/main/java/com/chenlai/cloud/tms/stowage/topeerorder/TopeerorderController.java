/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.topeerorder;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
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
	public Boolean findwaybillno(String waybillno) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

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
	public StaticExchangeEntity<ToPeerOrder> saveToPeerOrder(@RequestBody StaticExchangeEntity<ToPeerOrder> condition) {
		Map<String, Object> result = new HashMap<String, Object>();

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		String innerCode = userSession.getInnerCode();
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
	public StaticExchangeEntity<ToPeerOrder> queryToPeerOrder(@RequestBody StaticExchangeEntity<ToPeerOrder> condition) {
		StaticExchangeEntity<ToPeerOrder> toPeerOrderResult = new StaticExchangeEntity<ToPeerOrder>();

		Map<String, Object> simpleCriteriaMap = condition.getSimpleCriteria();
		List<ToPeerOrder> toPeerOrders = null;

		if (log.isInfoEnabled()) {
			log.info("转同行查询");
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();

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
	public StaticExchangeEntity<ToPeerOrderDetail> queryToPeerOrderDetail(String topeerorderno) {
		StaticExchangeEntity<ToPeerOrderDetail> toPeerOrderResult = new StaticExchangeEntity<ToPeerOrderDetail>();

		if (log.isInfoEnabled()) {
			log.info("转同行明细查询");
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		ToPeerOrderDetail toPeerOrderDetail = new ToPeerOrderDetail();
		toPeerOrderDetail.setTenantId(tenantId);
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
	public StaticExchangeEntity<ToPeerOrder> updateToPeerOrder(@RequestBody StaticExchangeEntity<ToPeerOrder> condition) {
		Map<String, Object> result = new HashMap<String, Object>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		String innerCode = userSession.getInnerCode();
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
	public Map<String, Object> deleteToPeerOrder(String topeerorderno) {
		Map<String, Object> result = new HashMap<String, Object>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		toPeerOrderService.deleteToPeerOrderAndDetail(topeerorderno, tenantId);
		result.put("result", "success");
		return result;
	}

}

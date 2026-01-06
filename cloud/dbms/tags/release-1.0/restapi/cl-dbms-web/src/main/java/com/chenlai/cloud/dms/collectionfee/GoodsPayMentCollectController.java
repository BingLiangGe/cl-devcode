/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.dms.collectionfee;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.accountsheet.entity.BranchPaymentStatistics;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 货款管理控制器
 *
 * @author Vincent.deng
 */
@SuppressWarnings("unchecked")
@RestController
@RequestMapping(value = "/collectionfee")
public class GoodsPayMentCollectController {

	private static Logger logger = LoggerFactory.getLogger(GoodsPayMentCollectController.class);

	private static final Object CUSTOMER_NAME = "C";

	@Autowired
	private IGoodsPayMentCollectService goodsPayMentCollectService;

	@Autowired
	private IOrderService orderService;

	@Autowired
	private IBranchService branchService;

	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("d0000"), MessageHelper.getMessage("d0001"));
		return success;
	}

	/**
	 * 派车收款登记---运单及货物信息查询
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/findOrderdetails", method = RequestMethod.POST)
	public DynamicExchangeEntity findWayBillDetails(@RequestBody DynamicExchangeEntity entity) {

		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String orderNo = null;
		if (simpleCriteria != null) {
			orderNo = (String) simpleCriteria.get("orderNo");
		}
		// 从会话中获取租户信息
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		List<IDynamicEntity> wayBillDetailentity = goodsPayMentCollectService.findOrderDetail(orderNo, tenantId);
		// add by gavinzhou 修复bug：2585
		if (wayBillDetailentity != null && !wayBillDetailentity.isEmpty()) {
			Map<String, Object> itemMap = wayBillDetailentity.get(0);
			Integer state = (Integer) itemMap.get("collectState");
			Integer collectState = GoodsPaymentCollect.CollectState.NOT_REGIST.getValue();
			if (!collectState.equals(state)) {
				// 订单未登记
				entity.setErrorCode("f00001");
				entity.setErrorMessage(MessageHelper.getMessage("f00001", new String[] { orderNo }));
				return entity;
			}
		}
		reEntity.setMain(wayBillDetailentity);
		return reEntity;
	}

	/**
	 * 收款信息保存(更新状态)
	 *
	 * @param entity - Delivery实体对象
	 * @param request - HttpServletRequest
	 * @return main
	 * @throws Exception
	 */
	@RequestMapping(value = "/sendpiecesfeeupdate", method = RequestMethod.POST)
	public DynamicExchangeEntity saveSendPiecesFee(@RequestBody DynamicExchangeEntity entity) throws Exception {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();
		String branchCode = userSession.getBranchCode();

		Date currTime = new Date();
		// 记录登记订单编号 hardy.cui 2015-10-10
		List<String> orderNos = new ArrayList<String>();
		List<Map<String, Object>> paramslist = new ArrayList<Map<String, Object>>();
		if (entity.getMain() != null) {
			List<DynamicEntity> sendPiecesFeeList = (List<DynamicEntity>) entity.getMain();
			for (Map<String, Object> sendpiecesfee : sendPiecesFeeList) {
				Map<String, Object> params = new HashMap<String, Object>();
				String rs = (String) sendpiecesfee.get("rs");

				if (rs.indexOf("i") != -1) {
					String orderNo = "";
					if (sendpiecesfee.get("orderNo") != null) {
						orderNo = (String) sendpiecesfee.get("orderNo");
						params.put("orderNo", orderNo);
					}
					Object payMethod = sendpiecesfee.get("payMethod");
					if (payMethod != null) {
						int paymethod = Integer.valueOf(payMethod.toString());
						params.put("payMethod", paymethod);
					}
					if (sendpiecesfee.get("collectDate") != null) {
						params.put("collectDate", DateUtil.parseISODate((String) sendpiecesfee.get("collectDate")));
					}
					Object collector = sendpiecesfee.get("collector");
					if (collector != null) {
						int collectorId = Integer.valueOf(collector.toString());
						params.put("collector", collectorId);
					}

					Object paymentGoods = sendpiecesfee.get("paymentGoods");
					if (paymentGoods != null) {
						Double collectAmount = NumberUtils.toDouble(paymentGoods.toString());
						params.put("payAmount", collectAmount);
					}
					// 2015-9-30 hardy.cui 派件员数据获取
					Object dispatcherObj = sendpiecesfee.get("dispatcher");
					if (dispatcherObj != null) {
						params.put("dispatcher", dispatcherObj);
					}
					// 当货款派件网点与订单派件网点不一致 记录订单号并且改为当前操作网点 hardy.cui 2015-10-10
					String dispatchBranch = "";
					Object dispatchBranchObj = sendpiecesfee.get("dispatchBranch");
					if (dispatchBranchObj != null) {
						dispatchBranch = dispatchBranchObj.toString();
					}
					Order order = orderService.findOrderByOrderNo(tenantId, orderNo);
					// (订单派件网点或者货款登记派件网点)和当前操作网点不同时(将订单表、货款表、账单表派件网点改为当前网点)
					if (!StringUtils.isNotBlank(dispatchBranch) || !branchCode.equals(dispatchBranch)
							|| !branchCode.equals(order.getDispatchBranch())) {
						// 派件网点修改
						params.put("dispatchBranch", branchCode);
						// 账单表插入时操作网点
						params.put("branchCode", branchCode);
						// 需要修改为当前网点的订单
						orderNos.add(orderNo);
					} else {
						params.put("dispatchBranch", dispatchBranch);
						params.put("branchCode", dispatchBranch);
					}
					// 当用户进行收款登记时 收款状态改为已收 collectstate: 0-未登记；1-派件已收；2-网点已返；3-中心已收；
					params.put("collectState", 1);

					// 得到登录用户的信息
					params.put("tenantId", tenantId);
					params.put("payTarget", userSession.getIsSettlementCenter());// 获取当前网点的财务中心
					params.put("updateTime", currTime);
					params.put("updateUser", userId);

					paramslist.add(params);
				}
			}
		}
		if (orderNos.size() > 0) {
			orderService.updateDispatchBranch(tenantId, branchCode, orderNos);
		}
		boolean save = goodsPayMentCollectService.updateGoodsPayment(paramslist);
		if (save) {
			Map<String, Object> success = getSuccessMap();
			success.put("result", "success");
			entity.setExtraInfo(success);
		}
		return entity;
	}

	/**
	 * 
	 * 网点货款统计查询
	 * 
	 * @param signRateStatistics
	 * @return List<SignRateStatistics>
	 */

	@RequestMapping(value = "/branchpaymentstatistics/query", method = RequestMethod.POST)
	public StaticExchangeEntity<BranchPaymentStatistics> branchPaymentStatisticsQuery(
			@RequestBody StaticExchangeEntity<BranchPaymentStatistics> entity) {

		if (logger.isInfoEnabled()) {
			logger.info("网点货款统计");
		}

		if (entity == null || MapUtils.isEmpty(entity.getSimpleCriteria())) {
			throw new CLException("d01002");
		}

		Map<String, Object> criteria = entity.getSimpleCriteria();
		String queryType = (String) criteria.get("queryType");
		String dispatchBranch = (String) criteria.get("dispatchBranch");
		@SuppressWarnings("unchecked")
		List<String> orderTimes = (List<String>) criteria.get("orderTime");

		if (logger.isInfoEnabled()) {
			logger.info("网点货款统计参数: dispatchBranch = " + dispatchBranch + " orderTime = " + orderTimes + "quertyType =" + queryType);
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String innerCode = userSession.getInnerCode();
		List<String> branchCodes = null;

		BranchPaymentStatistics branchPaymentStatistics = new BranchPaymentStatistics();
		branchPaymentStatistics.setTenantId(tenantId);
		branchPaymentStatistics.setDispatchBranch(dispatchBranch);

		// 处理日期查询参数
		if (orderTimes != null && orderTimes.size() > 1) {
			branchPaymentStatistics.setStartTime(DateUtil.parseISODate(orderTimes.get(0)));
			branchPaymentStatistics.setEndTime(DateUtil.parseISODate(orderTimes.get(1)));
		}
		branchCodes = branchService.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
		branchPaymentStatistics.setBranchCodes(branchCodes);
		if (CUSTOMER_NAME.equals(queryType)) {
			branchPaymentStatistics.setQueryType("CUSTOMER");
		} else {
			branchPaymentStatistics.setQueryType("DATE");
		}
		List<BranchPaymentStatistics> listBranchPaymentStatistics = goodsPayMentCollectService.findBranchPaymentStatistics(branchPaymentStatistics);
		entity.setMain(listBranchPaymentStatistics);
		return entity;
	}
}

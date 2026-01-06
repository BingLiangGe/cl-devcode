/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.goodsarrive;

import java.util.ArrayList;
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

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.tms.arrive.vehiclearrive.IVehicleArriveService;
import com.chenlai.cloud.tms.arrive.vehiclearrive.VehicleArriveDetail;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.waybill.IWayBillService;

/**
 * 货物到达控制器
 * 
 * @author Henry.liu
 */

@RestController
@RequestMapping("/goodsarrive")
public class GoodsArriveController {

	private static Logger log = LoggerFactory.getLogger(GoodsArriveController.class);

	@Autowired
	private IGoodsArriveService goodsArriveService;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IWayBillService wayBillService;

	@Autowired
	private IVehicleArriveService vehicleArriveService;

	/**
	 * 
	 * 查询到货明细
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsArriveDetail> query(@RequestBody StaticExchangeEntity<GoodsArriveDetail> entities, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("查询到货明细信息");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		GoodsArriveDetail goodsArriveDetail = new GoodsArriveDetail();
		Map<String, Object> criteria = entities.getSimpleCriteria();

		String stowageNos = (String) criteria.get("stowageNo");
		String vehicleNo = (String) criteria.get("vehicleNo");
		String confirmState = (String) criteria.get("confirmState");
		@SuppressWarnings("unchecked")
		List<String> timeList = (List<String>) criteria.get("timeQuery");
		String timeQueryType = (String) criteria.get("timeQueryType");

		if (log.isInfoEnabled()) {
			log.info("查询到货明细信息参数: stowageNos = " + stowageNos + " vehicleNo = " + vehicleNo + " confirmState = " + confirmState + " timeList = "
					+ timeList + " timeQueryType = " + timeQueryType);
		}

		goodsArriveDetail.setTenantId(sessionUser.getTenantId());
		goodsArriveDetail.setBranchCode(sessionUser.getBranchCode());

		if (StringUtils.isNotBlank(stowageNos)) {
			String stowageNosArr[] = stowageNos.split("\n");
			List<String> conditionStowageNos = new ArrayList<String>();
			for (String stowageNo : stowageNosArr) {
				if (!conditionStowageNos.contains(stowageNo)) {
					conditionStowageNos.add(stowageNo);
				}
			}
			goodsArriveDetail.setStowageNos(conditionStowageNos);
		} else {
			goodsArriveDetail.setVehicleNo(vehicleNo);
			goodsArriveDetail.setTimeType(timeQueryType);
			if (StringUtils.isNotBlank(confirmState)) {
				goodsArriveDetail.setConfirmState(Integer.valueOf(confirmState));
			}
			if (timeList != null && timeList.size() > 1) {
				goodsArriveDetail.setEtdStart(DateUtil.parseISODate(timeList.get(0)));
				goodsArriveDetail.setEtdEnd(DateUtil.parseISODate(timeList.get(1)));
			}
		}

		List<GoodsArriveDetail> goodsArriveDetails = goodsArriveService.findGoodsArriveDetail(goodsArriveDetail);
		entities.setMain(goodsArriveDetails);
		return entities;
	}

	/**
	 * 到货明细确认
	 *
	 * @param entities
	 * @param request
	 */
	@RequestMapping(value = "/confirm", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsArriveDetail> confirmGoodsDetail(@RequestBody StaticExchangeEntity<GoodsArriveDetail> entities,
			HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("到货明细确认");
		}

		if (entities == null || entities.getMain() == null || entities.getMain().size() == 0) {
			throw new CLException("t0002");// 参数错误
		}

		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		goodsArriveService.confirmGoodsArrive(entities.getMain(), sessionUser);
		entities.setExtraInfo(getSuccessMap());
		return entities;
	}

	/**
	 * 到货确认,查询追加明细
	 *
	 * @param entities
	 * @param request
	 */
	@RequestMapping(value = "/findappend", method = RequestMethod.POST)
	public DynamicExchangeEntity findAppendWayBill(@RequestBody DynamicExchangeEntity condition, HttpServletRequest request) throws Exception {

		if (log.isInfoEnabled()) {
			log.info("到货确认,查询追加明细");
		}

		if (condition == null || condition.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		SessionUser user = RedisCacheUtils.getUser(request);
		String wayBillNo = (String) condition.getSimpleCriteria().get("wayBillNo");
		return wayBillService.findWayBill(user.getTenantId(), wayBillNo, "wb_waybill", "wb_waybillgoods", "wb_waybillfee");
	}

	/**
	 * 查找配载信息
	 *
	 * @param entities
	 * @param request
	 */
	@RequestMapping(value = "/findstowage", method = RequestMethod.POST)
	public StaticExchangeEntity<VehicleArriveDetail> findStowage(@RequestBody StaticExchangeEntity<VehicleArriveDetail> entities,
			HttpServletRequest request) throws Exception {

		if (log.isInfoEnabled()) {
			log.info("到货确认,查找配载信息");
		}

		if (entities == null || entities.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		// 从会话中获取租户信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		String wayBillNo = (String) entities.getSimpleCriteria().get("wayBillNo");
		String stowageNo = (String) entities.getSimpleCriteria().get("stowageNo");
		Integer tenantId = sessionUser.getTenantId();

		VehicleArriveDetail vehicleArriveDetail = new VehicleArriveDetail();
		vehicleArriveDetail.setTenantId(sessionUser.getTenantId());
		vehicleArriveDetail.setBranchCode(sessionUser.getBranchCode());
		vehicleArriveDetail.setStowageNo(stowageNo);
		vehicleArriveDetail.setArrivalState(1);
		List<VehicleArriveDetail> vehicleArriveDetails = vehicleArriveService.findVehicleArriveDetail(vehicleArriveDetail);
		if (vehicleArriveDetails == null || vehicleArriveDetails.size() == 0) {
			throw new CLException("t3009");// 该配载单未作到车确认或不存在!
		}

		// 判断该配载单的发车网点是否存在该单号
		String depatureBranch = vehicleArriveDetails.get(0).getDepatureBranch();
		List<Stock> stocks = stockService.findStockByWayBillNoBranchCode(tenantId, wayBillNo, depatureBranch);
		if (stocks == null || stocks.size() == 0) {
			throw new CLException("t3010");// 该运单在发车网点不存在!
		}
		entities.setMain(vehicleArriveDetails);
		return entities;
	}

	private static Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}

}

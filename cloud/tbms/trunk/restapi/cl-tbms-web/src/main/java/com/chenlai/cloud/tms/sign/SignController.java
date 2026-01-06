/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.sign;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.tms.stock.IStockService;
import com.chenlai.cloud.tms.stock.Stock;
import com.chenlai.cloud.tms.waybill.IWayBillGoodsService;
import com.chenlai.cloud.tms.waybill.WayBillGoods;

/**
 * 货物签收业务
 *
 * @author jerry.chen
 */
@RestController
@RequestMapping("/sign")
public class SignController {

	@Autowired
	private ISignService signService;

	@Autowired
	private IStockService stockService;

	@Autowired
	private IWayBillGoodsService wayBillGoodsService;

	private static final String IGNORE_CURSTOCK = "Y";

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 查询签收信息
	 *
	 * @param condition - 动态库存实体
	 * @param request - HttpServletRequest请求对象
	 * @return Sign静态实体类
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Sign> query(@RequestBody StaticExchangeEntity<Sign> condition) {

		if (log.isInfoEnabled()) {
			log.info("查询签收信息");
		}

		if (condition == null || MapUtils.isEmpty(condition.getSimpleCriteria())) {
			throw new CLException("t0002");// 参数错误
		}

		String wayBillNo = (String) condition.getSimpleCriteria().get("wayBillNo");
		Sign sign = new Sign();
		UserSession userSession = UserSessionContext.getSessionContext();
		sign.setTenantId(userSession.getTenantId());
		if (StringUtils.isNotBlank(wayBillNo)) {
			sign.setWayBillNo(wayBillNo);
		}

		List<Sign> signs = signService.findSign(sign);
		condition.setMain(signs);
		return condition;
	}

	/**
	 * 保存签收信息
	 *
	 * @param entity - 签收实体类
	 * @param request - HttpServletRequest请求对象
	 * @return StaticExchangeEntity<Sign>静态实体类
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<Sign> save(@RequestBody StaticExchangeEntity<Sign> entity) {

		if (log.isInfoEnabled()) {
			log.info("保存签收信息");
		}

		if (entity == null || entity.getMain() == null) {
			throw new CLException("t0002");// 参数错误
		}

		Sign sign = entity.getMain().get(0);

		if (StringUtils.isBlank(sign.getWayBillNo())) {
			throw new CLException("t3012");// 运单号码为空
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		sign.setCreateTime(new Date());
		sign.setTenantId(userSession.getTenantId());
		sign.setCreator(userSession.getUserId());
		sign.setBranchCode(userSession.getBranchCode());

		signService.saveSign(sign);
		entity.setExtraInfo(getSuccess());
		return entity;
	}

	/**
	 * 查询库存信息
	 *
	 * @param condition - 查询条件
	 * @param request - HttpServletRequest请求对象
	 * @return Stock静态实体类
	 */
	@RequestMapping(value = "/getstock", method = RequestMethod.POST)
	public StaticExchangeEntity<Stock> getStock(@RequestBody StaticExchangeEntity<Stock> condition) {

		if (log.isInfoEnabled()) {
			log.info("查询库存信息");
		}

		if (condition == null || condition.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		Map<String, Object> criteria = condition.getSimpleCriteria();

		String senderBranch = (String) criteria.get("senderBranch");
		String senderCustomer = (String) criteria.get("senderCustomer");
		String senderTel = (String) criteria.get("senderTel");
		String receiverCustomer = (String) criteria.get("receiverCustomer");
		String receiverTel = (String) criteria.get("receiverTel");
		String wayBillState = (String) criteria.get("wayBillState");
		String wayBillNos = (String) criteria.get("wayBillNos");
		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) criteria.get("etd");

		if (log.isInfoEnabled()) {
			log.info("库存查询参数: senderBranch = " + senderBranch + " senderCustomer = " + senderCustomer + " senderTel = " + senderTel
					+ " receiverCustomer = " + receiverCustomer + " receiverTel = " + receiverTel + "wayBillState =" + wayBillState);
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Stock stock = new Stock();
		stock.setTenantId(userSession.getTenantId());
		stock.setBranchCode(userSession.getBranchCode());
		stock.setIgnoreCurStock(IGNORE_CURSTOCK);// 库存为0的记录也查出来

		// 如果有单号，根据单号查询，如果没有单号，根据其他条件查，两者都有，单据优先
		if (StringUtils.isNotBlank(wayBillNos)) {
			String wayBillNosArr[] = wayBillNos.split("\n");
			List<String> conditionWaybillNos = new ArrayList<String>();
			for (String waybillno : wayBillNosArr) {
				if (conditionWaybillNos.contains(waybillno)) {
					continue;
				}
				conditionWaybillNos.add(waybillno);
			}
			stock.setWayBillNos(conditionWaybillNos);
		} else {
			stock.setSenderBranch(senderBranch);
			stock.setSenderCustomer(senderCustomer);
			stock.setSenderTel(senderTel);
			stock.setReceiverCustomer(receiverCustomer);
			stock.setReceiverTel(receiverTel);
			stock.setWayBillState(wayBillState == null ? null : Integer.valueOf(wayBillState));
			if (etds != null && etds.size() > 1) {
				stock.setEtdStart(DateUtil.parseISODate(etds.get(0)));
				stock.setEtdEnd(DateUtil.parseISODate(etds.get(1)));
			}
			stock.setTimeType("2");
		}

		// 表示查询自提库存数据
		stock.setQueryType("1");

		List<Stock> stocks = stockService.findStockByEntity(stock);
		condition.setMain(stocks);
		return condition;
	}

	/**
	 * 查询运单明细
	 *
	 * @param condition - 查询条件集
	 * @param request - HttpServletRequest
	 * @return DynamicExchangeEntity动态实体类
	 */
	@RequestMapping(value = "/getwaybillgoods", method = RequestMethod.POST)
	public DynamicExchangeEntity getWayBillGoods(@RequestBody DynamicExchangeEntity condition) {

		if (condition == null || condition.getSimpleCriteria() == null) {
			throw new CLException("t0002");// 参数错误
		}

		String wayBillNo = (String) condition.getSimpleCriteria().get("wayBillNo");

		UserSession userSession = UserSessionContext.getSessionContext();
		WayBillGoods waybillgoods = new WayBillGoods();
		waybillgoods.setTenantId(userSession.getTenantId());
		waybillgoods.setWayBillNo(wayBillNo);

		List<WayBillGoods> wayBillGoodsList = wayBillGoodsService.findByWaybillno(waybillgoods);
		condition.setMain(wayBillGoodsList);
		return condition;
	}

	/**
	 * 封装成功后返回信息
	 *
	 * @return java.util.Map
	 */
	private static Map<String, Object> getSuccess() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.collectionfee;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;

/**
 * 代收货款控制器
 *
 * @author Vincent.deng
 */
@RestController
@RequestMapping(value = "/goodspaymentaccount")
public class GoodsPayMentAccountController {

	@Autowired
	private IGoodsPayMentAccountService goodsPaymentService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 代收货款-付款保存
	 */
	@RequestMapping(value = "/updatereceive", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsPaymentAccount> updateReceive(@RequestBody StaticExchangeEntity<GoodsPaymentAccount> entities,
			HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("代收货款-收款保存");
		}

		if (entities == null || entities.getMain() == null || entities.getMain().size() == 0) {
			throw new CLException("t0002");// 参数错误
		}

		SessionUser user = RedisCacheUtils.getUser(request);
		List<GoodsPaymentAccount> accounts = entities.getMain();
		Date curTime = new Date();
		for (GoodsPaymentAccount acc : accounts) {
			acc.setTargetCollectTime(curTime);
			acc.setTargetCollector(user.getUserId());
			acc.setTenantId(user.getTenantId());
			acc.setBranchCode(user.getBranchCode());
		}
		goodsPaymentService.updateReceive(accounts);
		entities.setExtraInfo(getSuccessMap());
		return entities;
	}

	/**
	 * 代收货款-付款保存
	 */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsPaymentAccount> update(@RequestBody StaticExchangeEntity<GoodsPaymentAccount> entities,
			HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("代收货款-付款保存");
		}

		if (entities == null || entities.getMain() == null || entities.getMain().size() == 0 || entities.getExtraInfo() == null) {
			throw new CLException("t0002");// 参数错误
		}

		String payTarget = (String) entities.getExtraInfo().get("payTarget");

		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		List<GoodsPaymentAccount> accounts = entities.getMain();
		Date curTime = new Date();
		for (GoodsPaymentAccount acc : accounts) {
			acc.setPayer(sessionUser.getUserId());
			acc.setPayTime(curTime);
			acc.setTargetCollectState(1);// 待收款
			if ("2".equals(payTarget)) {// 如果是付款给网点，需要重新赋值
				acc.setPayTarget(acc.getPayTargetCustomer());
			}
		}

		goodsPaymentService.update(accounts);
		entities.setExtraInfo(getSuccessMap());
		return entities;
	}

	/**
	 * 代收货款-收款查询
	 */
	@RequestMapping(value = "/findreceive", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsPaymentAccount> findAccountReceive(@RequestBody StaticExchangeEntity<GoodsPaymentAccount> condition,
			HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("代收货款-收款查询");
		}

		if (condition == null || MapUtils.isEmpty(condition.getSimpleCriteria())) {
			throw new CLException("t0002");// 参数错误
		}

		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		String wayBillNos = (String) condition.getSimpleCriteria().get("wayBillNos");
		String senderBranch = (String) condition.getSimpleCriteria().get("senderBranch");
		String receiverBranch = (String) condition.getSimpleCriteria().get("receiverBranch");
		Integer collectState = (Integer) condition.getSimpleCriteria().get("collectState");
		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) condition.getSimpleCriteria().get("etd");

		GoodsPaymentAccount account = new GoodsPaymentAccount();

		account.setTenantId(sessionUser.getTenantId());
		account.setPayTarget(sessionUser.getBranchCode());
		account.setQueryType("2");

		if (StringUtils.isNotBlank(wayBillNos)) {
			String wayBillNosArr[] = wayBillNos.split("\n");
			List<String> conditionWayBillNos = new ArrayList<String>();
			for (String wayBillNo : wayBillNosArr) {
				if (!conditionWayBillNos.contains(wayBillNo)) {
					conditionWayBillNos.add(wayBillNo);
				}
			}
			account.setWaybillNos(conditionWayBillNos);
		} else {
			// 处理日期查询参数
			if (etds != null && etds.size() > 1) {
				account.setEtdStart(DateUtil.parseISODate(etds.get(0)));
				account.setEtdEnd(DateUtil.parseISODate(etds.get(1)));
			}
			account.setSenderBranch(senderBranch);
			account.setReceiverBranch(receiverBranch);
			if (collectState == 1) {
				account.setTargetCollectState(collectState);
			}
		}
		StaticExchangeEntity<GoodsPaymentAccount> entity = new StaticExchangeEntity<GoodsPaymentAccount>();

		List<GoodsPaymentAccount> accounts = goodsPaymentService.find(account);

		for (GoodsPaymentAccount acc : accounts) {
			acc.setBranchCode(acc.getPayTarget());
			acc.setPayTarget("");
		}
		entity.setMain(accounts);
		return entity;
	}

	/**
	 * 代收货款-付款查询
	 */
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsPaymentAccount> findAccount(@RequestBody StaticExchangeEntity<GoodsPaymentAccount> condition,
			HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("代收货款-付款查询");
		}

		if (condition == null || MapUtils.isEmpty(condition.getSimpleCriteria())) {
			throw new CLException("t0002");// 参数错误
		}

		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		String wayBillNos = (String) condition.getSimpleCriteria().get("wayBillNos");
		String senderCustomer = (String) condition.getSimpleCriteria().get("senderCustomer");
		String senderBranch = (String) condition.getSimpleCriteria().get("senderBranch");
		String receiverBranch = (String) condition.getSimpleCriteria().get("receiverBranch");
		Integer collectState = (Integer) condition.getSimpleCriteria().get("collectState");
		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) condition.getSimpleCriteria().get("etd");

		GoodsPaymentAccount account = new GoodsPaymentAccount();
		account.setTenantId(sessionUser.getTenantId());
		account.setBranchCode(sessionUser.getBranchCode());
		account.setQueryType("1");

		if (StringUtils.isNotBlank(wayBillNos)) {
			String wayBillNosArr[] = wayBillNos.split("\n");
			List<String> conditionWayBillNos = new ArrayList<String>();
			for (String wayBillNo : wayBillNosArr) {
				if (!conditionWayBillNos.contains(wayBillNo)) {
					conditionWayBillNos.add(wayBillNo);
				}
			}
			account.setWaybillNos(conditionWayBillNos);
		} else {
			// 处理日期查询参数
			if (etds != null && etds.size() > 1) {
				account.setEtdStart(DateUtil.parseISODate(etds.get(0)));
				account.setEtdEnd(DateUtil.parseISODate(etds.get(1)));
			}
			account.setSenderCustomer(senderCustomer);
			account.setSenderBranch(senderBranch);
			account.setReceiverBranch(receiverBranch);
			if (collectState == 0) {
				account.setTargetCollectState(collectState);
			}
		}

		StaticExchangeEntity<GoodsPaymentAccount> entity = new StaticExchangeEntity<GoodsPaymentAccount>();
		List<GoodsPaymentAccount> accounts = goodsPaymentService.find(account);
		entity.setMain(accounts);
		return entity;
	}

	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}
}

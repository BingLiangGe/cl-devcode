/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.collectionfee;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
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

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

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
	 * 代收货款-收款保存
	 *
	 * @param entities - GoodsPaymentAccount静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return GoodsPaymentAccount静态实体对象
	 */
	@RequestMapping(value = "/updatereceive", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsPaymentAccount> updateReceive(@RequestBody StaticExchangeEntity<GoodsPaymentAccount> entities) {

		if (log.isInfoEnabled()) {
			log.info("代收货款-收款保存");
		}

		if (entities == null || entities.getMain() == null || entities.getMain().size() == 0) {
			throw new CLException("t0002");// 参数错误
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		int userId = userSession.getUserId();

		List<GoodsPaymentAccount> accounts = entities.getMain();
		Date curTime = new Date();
		// 状态不是待收款状态就不给保存
		for (Iterator<GoodsPaymentAccount> accountsItera = accounts.iterator(); accountsItera.hasNext();) {
			if (accountsItera.next().getTargetCollectState() != 1) {
				accountsItera.remove();
			}
		}
		for (GoodsPaymentAccount acc : accounts) {
			acc.setTargetCollectTime(curTime);
			acc.setTargetCollector(userId);
			acc.setTenantId(tenantId);
			acc.setBranchCode(branchCode);
			acc.setNewVersion(acc.getVersion() + 1);
			acc.setRouteBranchStr("-");// 路由状态，“-”表示收款
		}
		goodsPaymentService.updateReceive(accounts);
		entities.setExtraInfo(getSuccessMap());
		return entities;
	}

	/**
	 * 代收货款-付款保存
	 *
	 * @param entities - GoodsPaymentAccount静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return GoodsPaymentAccount静态实体对象
	 */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsPaymentAccount> update(@RequestBody StaticExchangeEntity<GoodsPaymentAccount> entities) {

		if (log.isInfoEnabled()) {
			log.info("代收货款-付款保存");
		}

		if (entities == null || entities.getMain() == null || entities.getMain().size() == 0 || entities.getExtraInfo() == null) {
			throw new CLException("t0002");// 参数错误
		}

		String payTarget = (String) entities.getExtraInfo().get("payTarget");

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer userId = userSession.getUserId();
		List<GoodsPaymentAccount> accounts = entities.getMain();
		Date curTime = new Date();
		// 状态不是待付款状态就不给保存
		for (Iterator<GoodsPaymentAccount> accountsItera = accounts.iterator(); accountsItera.hasNext();) {
			if (accountsItera.next().getTargetCollectState() != 0) {
				accountsItera.remove();
			}
		}
		for (GoodsPaymentAccount acc : accounts) {
			acc.setPayer(userId);
			acc.setPayTime(curTime);
			acc.setNewVersion(acc.getVersion() + 1);
			acc.setTargetCollectState(1);// 待收款
			if ("0".equals(payTarget)) {// 如果是付款给客户，需要重新赋值
				acc.setPayTarget(acc.getPayTargetCustomer());
			}
			acc.setRouteBranchStr(">" + acc.getPayTarget());// 付款：">路由节点" 表示付款给了下个网点
		}

		goodsPaymentService.update(accounts);
		entities.setExtraInfo(getSuccessMap());
		return entities;
	}

	/**
	 * 代收货款-收款查询
	 *
	 * @param condition - GoodsPaymentAccount静态查询实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return GoodsPaymentAccount静态查询实体对象
	 */
	@RequestMapping(value = "/findreceive", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsPaymentAccount> findAccountReceive(@RequestBody StaticExchangeEntity<GoodsPaymentAccount> condition) {

		if (log.isInfoEnabled()) {
			log.info("代收货款-收款查询");
		}

		if (condition == null || MapUtils.isEmpty(condition.getSimpleCriteria())) {
			throw new CLException("t0002");// 参数错误
		}
		Map<String, Object> criteria = condition.getSimpleCriteria();

		String wayBillNos = (String) criteria.get("wayBillNos");
		String senderBranch = (String) criteria.get("senderBranch");
		String receiverBranch = (String) criteria.get("receiverBranch");
		Integer collectState = null;
		Boolean flag = (Boolean) criteria.get("collectState");
		if (flag != null && flag) {
			collectState = 2;
		} else {
			collectState = 1;
		}
		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) criteria.get("etd");

		GoodsPaymentAccount account = new GoodsPaymentAccount();

		UserSession userSession = UserSessionContext.getSessionContext();
		account.setTenantId(userSession.getTenantId());
		account.setPayTarget(userSession.getBranchCode());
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
	 *
	 * @param condition - GoodsPaymentAccount静态实体对象
	 * @param request - HttpServletRequest请求对象
	 * @return GoodsPaymentAccount静态实体对象
	 */
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsPaymentAccount> findAccount(@RequestBody StaticExchangeEntity<GoodsPaymentAccount> condition) {

		if (log.isInfoEnabled()) {
			log.info("代收货款-付款查询");
		}

		if (condition == null || MapUtils.isEmpty(condition.getSimpleCriteria())) {
			throw new CLException("t0002");// 参数错误
		}

		Map<String, Object> criteria = condition.getSimpleCriteria();
		String wayBillNos = (String) criteria.get("wayBillNos");
		String senderCustomer = (String) criteria.get("senderCustomer");
		String senderBranch = (String) criteria.get("senderBranch");
		String receiverBranch = (String) criteria.get("receiverBranch");

		Integer collectState = null;
		Object collectStateObj = criteria.get("collectState");
		if (collectStateObj == null) {
			collectState = 0;
		} else {
			collectState = (Integer) criteria.get("collectState");
		}

		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) criteria.get("etd");

		GoodsPaymentAccount account = new GoodsPaymentAccount();
		UserSession userSession = UserSessionContext.getSessionContext();
		account.setTenantId(userSession.getTenantId());
		account.setBranchCode(userSession.getBranchCode());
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

	@RequestMapping(value = "/findpaymentaccoutrout", method = RequestMethod.POST)
	public List<GoodsPaymentAccount> findRout(String waybillNo) {
		if (waybillNo == null) {
			return null;
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<GoodsPaymentAccount> results = goodsPaymentService.findAccountByWaybillNo(tenantId, waybillNo);
		return results;
	}

	/**
	 * 返回成功后的提示信息
	 *
	 * @return java.util.Map
	 */
	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}
}

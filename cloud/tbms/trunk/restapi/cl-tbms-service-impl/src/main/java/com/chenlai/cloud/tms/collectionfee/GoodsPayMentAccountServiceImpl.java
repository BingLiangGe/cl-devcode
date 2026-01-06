/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.collectionfee;

import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 代收货款台帐实现类
 * 
 * @author Jerry.Chen
 */
@Service("goodsPayMentAccountService")
public class GoodsPayMentAccountServiceImpl implements IGoodsPayMentAccountService {

	@Autowired
	private IGoodsPayMentAccountDao goodsPayMentAccountDao;

	@Autowired
	private IGoodsPayMentCollectDao goodsPayMentCollectDao;

	@Autowired
	private IGoodsPayMentCollectService collectService;

	@Autowired
	private IBranchService branchService;

	private static final String weifu = ": 未付";// 货款状态

	private static final String yifu = ": 已付";// 货款状态

	@Override
	public List<GoodsPaymentAccount> findCollectAccount(GoodsPaymentAccount account) {
		return goodsPayMentAccountDao.findCollectAccount(account);
	}

	@Override
	public void add(GoodsPaymentAccount account) {
		goodsPayMentAccountDao.add(account);
	}

	@Override
	public void update(List<GoodsPaymentAccount> accounts) {
		for (GoodsPaymentAccount acc : accounts) {
			if (StringUtils.isBlank(acc.getPayTarget())) {
				continue;
			}

			goodsPayMentAccountDao.update(acc);
			goodsPayMentAccountDao.updateRoute(acc.getTenantId(), acc.getWaybillNo(), acc.getRouteBranchStr());

			// 更新运单货款状态
			UserSession userSession = UserSessionContext.getSessionContext();
			String waybillNo = acc.getWaybillNo();
			Integer tenantId = acc.getTenantId();
			String branchCode = userSession.getBranchCode();// 当前网点为付款网点
			String state = yifu; // 付款网点已付
			this.updateWaybillPaymentState(waybillNo, tenantId, branchCode, state);
		}
	}

	@Override
	public List<GoodsPaymentAccount> find(GoodsPaymentAccount account) {

		List<GoodsPaymentAccount> accounts = this.findCollectAccount(account);

		if (accounts != null && accounts.size() > 0) {
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,
			// 只有当key的内存地址相等时才认为是重复,所以这里用new String(wayBillNo)作为key
			if (account.getWaybillNos() != null && account.getWaybillNos().size() > 0) {

				IdentityHashMap<String, GoodsPaymentAccount> accountMap = new IdentityHashMap<String, GoodsPaymentAccount>();
				for (GoodsPaymentAccount acc : accounts) {
					accountMap.put(new String(acc.getWaybillNo()), acc);
				}

				// 清空库存List，重新排序后再依次放入
				accounts.clear();

				Iterator<String> iterator = null;
				for (String wayBillNo : account.getWaybillNos()) {
					iterator = accountMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (wayBillNo.equals(key)) {
							accounts.add(accountMap.get(key));
						}
					}
				}
			}
		}

		return accounts;
	}

	@Override
	public void updateReceive(List<GoodsPaymentAccount> accounts) {
		for (GoodsPaymentAccount account : accounts) {

			// 新增本次网点代付款记录
			account.setTargetCollectState(0);// 待付款
			account.setPayTime(null);
			goodsPayMentAccountDao.add(account);

			// 更新上网点收款状态
			account.setBranchCode(account.getPreBranchCode());
			account.setTargetCollectState(2);// 已收款
			goodsPayMentAccountDao.updateReceive(account);

			// 更新路由状态
			goodsPayMentAccountDao.updateRoute(account.getTenantId(), account.getWaybillNo(), account.getRouteBranchStr());

			// 更新运单货款状态
			UserSession userSession = UserSessionContext.getSessionContext();
			String waybillNo = account.getWaybillNo();
			Integer tenantId = account.getTenantId();
			String branchCode = userSession.getBranchCode();
			String state = weifu;// 收款网点未付
			this.updateWaybillPaymentState(waybillNo, tenantId, branchCode, state);
		}
	}

	@Override
	public List<GoodsPaymentAccount> findAccountByWaybillNo(Integer tenantId, String waybillNo) {
		return goodsPayMentAccountDao.findAccountByWaybillNo(tenantId, waybillNo);
	}

	private void updateWaybillPaymentState(String waybillNo, Integer tenantId, String branchCode, String state) {
		String branchName = (branchService.findByCode(tenantId, branchCode.toString())).getBranchName();
		String paymentStateStr = branchName + state;
		// 更新运单货款状态
		goodsPayMentCollectDao.updateWaybillPaymentstate(waybillNo.toString(), tenantId, paymentStateStr);
	}

	@Override
	public void updatePayAmount(Integer tenantId, String waybillNo, Double payAmount) {
		goodsPayMentAccountDao.updatePayAmount(tenantId, waybillNo, payAmount);
	}

}

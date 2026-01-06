/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.collectionfee.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.chenlai.cloud.dms.accountsheet.entity.BranchPaymentStatistics;
import com.chenlai.cloud.dms.collectionfee.CollectStatistics;
import com.chenlai.cloud.dms.collectionfee.GoodsPaymentCollect;
import com.chenlai.cloud.dms.collectionfee.IGoodsPayMentCollectService;
import com.chenlai.cloud.dms.collectionfee.dao.IGoodsPayMentCollectDao;
import com.chenlai.cloud.dms.collectionfee.entity.CustomerGoodsPaymentCollect;
import com.chenlai.cloud.dms.common.DMSConstant;
import com.chenlai.cloud.dms.signbill.entity.SignBill;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 代收货款的实现类
 * 
 * @author Vincent.deng
 */
@Service("goodsPayMentCollectService")
public class GoodsPayMentCollectServiceImpl implements IGoodsPayMentCollectService {

	@Autowired
	private IGoodsPayMentCollectDao goodsPayMentCollectDao;

	@Autowired
	private IBranchService branchService;

	@Override
	public List<IDynamicEntity> findSendGoodsPayId(String orderNo, Integer tenantId) {

		return goodsPayMentCollectDao.findSendGoodsPayId(orderNo, tenantId);
	}

	@Override
	public List<IDynamicEntity> findOrderDetail(String orderNo, Integer tenantId) {
		return goodsPayMentCollectDao.findOrderDetail(orderNo, tenantId);
	}

	@Override
	public boolean updateGoodsPayment(List<Map<String, Object>> paramslist) {

		boolean updateOk = false;
		int u = 0;
		for (Map<String, Object> params : paramslist) {
			goodsPayMentCollectDao.updateGoodsPayment(params);
			goodsPayMentCollectDao.saveGoodspaymentaccount(params);
			u++;
		}
		if (paramslist.size() == u) {
			updateOk = true;
		}
		return updateOk;
	}

	@Override
	public GoodsPaymentCollect queryByOrderNo(String orderNo, Integer tenantId) {
		return goodsPayMentCollectDao.queryByOrderNo(orderNo, tenantId);
	}

	@Override
	public void updateCollectAmount(GoodsPaymentCollect model) {
		goodsPayMentCollectDao.updateCollectAmount(model);
	}

	@Override
	public void deleteCollectAmount(GoodsPaymentCollect model) {
		goodsPayMentCollectDao.deleteCollectAmount(model);
	}

	@Override
	public void updateGoodspaymentcollect(Integer tenantId, String orderNo, String dispachBranch) {
		if (!StringUtils.isEmpty(orderNo) && tenantId != null) {
			goodsPayMentCollectDao.updateGoodspaymentcollect(tenantId, orderNo, dispachBranch);
		}
	}

	@Override
	public void updateSignStatus(Integer tenantId, String orderNo, Integer signStatus) {
		goodsPayMentCollectDao.updateSignStatus(tenantId, orderNo, signStatus);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<IDynamicEntity> getGoodsPaymentStatistics(Map<String, Object> param) {
		List<IDynamicEntity> resultList = null;
		// ArrayList<String> orderNos = null;
		List<GoodsPaymentCollect> collectList = null;
		Map<String, CollectStatistics> statisticsMap = null;
		CollectStatistics resultData = null;
		try {
			// orderNos = (ArrayList<String>) param.get("orderNos");
			// 非编号查询处理
			// if (orderNos == null || orderNos.size() < 1) {
			List<String> branchCodeList = getBranchCodeList(param);
			param.put("branchCodeList", branchCodeList);
			// }
			collectList = goodsPayMentCollectDao.findCenterPayment(param);
			// 初始化合计数据
			statisticsMap = new HashMap<String, CollectStatistics>();
			resultList = new ArrayList<IDynamicEntity>();

			// 数据处理
			String dispatchBranch = null;
			Integer paymentMethod = null;
			String orderNo = null;
			Double amount = null;
			for (GoodsPaymentCollect collect : collectList) {
				dispatchBranch = collect.getDispatchBranch();
				if (dispatchBranch == null) {
					dispatchBranch = "";
				}
				paymentMethod = collect.getPayMethod();
				orderNo = collect.getOrderNo();
				amount = collect.getCollectAmount();

				// 支付方式不正确，非现金和pos机
				boolean isErrorPayment = paymentMethod != null && paymentMethod.equals(DMSConstant.PAYMENT_CASH)
						&& paymentMethod.equals(DMSConstant.PAYMENT_POS);
				if (isErrorPayment) {
					continue;
				}
				resultData = statisticsMap.get(dispatchBranch);
				if (resultData == null) {
					resultData = new CollectStatistics();
					resultData.setDispatchBranch(dispatchBranch);
					resultData.setAllCount(0);
					statisticsMap.put(dispatchBranch, resultData);
					resultList.add(resultData);
				}
				// 现金
				if (paymentMethod.equals(DMSConstant.PAYMENT_CASH)) {
					resultData.addCashAmount(orderNo, amount);
				} else if (paymentMethod.equals(DMSConstant.PAYMENT_POS)) { // pos机
					resultData.addPosAmount(orderNo, amount);
				}
			}
			return resultList;
		} finally {
			resultList = null;
			// orderNos = null;
			collectList = null;
			statisticsMap = null;
			resultData = null;
		}
	}

	/**
	 * 
	 * 获取网点编号数据
	 *
	 * @param param
	 * @return
	 */
	private List<String> getBranchCodeList(Map<String, Object> param) {
		List<String> branchCodeList = new ArrayList<String>();
		String dispatchBranch = (String) param.get("dispatchBranch");
		if (dispatchBranch != null) {
			branchCodeList.add(dispatchBranch);
			return branchCodeList;
		}
		String branchCode = (String) param.get("branchCode");
		Integer tenantId = (Integer) param.get("tenantId");
		if (org.apache.commons.lang.StringUtils.isNotBlank(branchCode) && tenantId != null) {
			// 查找本网点及下属网点
			List<Branch> Tbranch = branchService.findBranchAndSubBranch(branchCode, tenantId);
			for (Branch branch : Tbranch) {
				branchCodeList.add(branch.getBranchCode());
			}
		}
		return branchCodeList;
	}

	@Override
	public void insertPayMentCollectByOrders(List<CustomerGoodsPaymentCollect> goodspayments) {
		goodsPayMentCollectDao.insertPayMentCollectByOrders(goodspayments);
	}

	@Override
	public void updateDispatcher(Integer tenantId, String orderNo, String dispatcher) {
		goodsPayMentCollectDao.updateDispatcher(tenantId, orderNo, dispatcher);

	}

	@Override
	public void batchUpdateSignStatus(Integer tenantId, List<SignBill> signBillList, Integer signStatus) {
		goodsPayMentCollectDao.batchUpdateSignStatus(tenantId, signBillList, signStatus);
	}

	@Override
	public List<BranchPaymentStatistics> findBranchPaymentStatistics(BranchPaymentStatistics branchPaymentStatistics) {
		return goodsPayMentCollectDao.findBranchPaymentStatistics(branchPaymentStatistics);
	}

	@Override
	public void insertPayMentCollect(IDynamicEntity entity) {
		goodsPayMentCollectDao.insertPayMentCollect(entity);
	}
}

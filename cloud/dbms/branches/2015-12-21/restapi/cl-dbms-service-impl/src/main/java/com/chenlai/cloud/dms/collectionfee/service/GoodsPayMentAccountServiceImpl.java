/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.collectionfee.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.advancepay.AdvanceRecord;
import com.chenlai.cloud.advancepay.IAdvanceAccountService;
import com.chenlai.cloud.advancepay.IAdvanceRecordService;
import com.chenlai.cloud.dms.collectionfee.GoodsPaymentStatistics;
import com.chenlai.cloud.dms.collectionfee.IGoodsPayMentAccountService;
import com.chenlai.cloud.dms.collectionfee.dao.IGoodsPayMentAccountDao;
import com.chenlai.cloud.dms.common.DMSConstant;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.paas.user.User;

/**
 * 代收货款台帐实现类
 * 
 * @author Jerry.Chen
 */
@Service("goodsPayMentAccountService")
public class GoodsPayMentAccountServiceImpl implements IGoodsPayMentAccountService {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IGoodsPayMentAccountDao goodsPayMentAccountDao;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IAdvanceRecordService advanceRecordService;

	@Autowired
	private IAdvanceAccountService advanceAccountService;

	@Autowired
	private IUserService userService;

	@Override
	public List<IDynamicEntity> findPayment(Map<String, Object> param) {

		@SuppressWarnings("unchecked")
		ArrayList<String> orderNos = (ArrayList<String>) param.get("orderNos");
		List<String> branchCodeList = new ArrayList<String>();
		String dispatchBranch = (String) param.get("dispatchBranch");
		if (orderNos.size() < 1 && dispatchBranch != null) {
			branchCodeList.add(dispatchBranch);
		} else {
			String branchCode = (String) param.get("branchCode");
			Object tenantid = param.get("tenantId");
			int tenantId = (int) tenantid;
			List<Branch> Tbranch = branchService.findBranchAndSubBranch(branchCode, tenantId);
			for (Branch branch : Tbranch) {
				branchCodeList.add(branch.getBranchCode());
			}
		}
		param.put("branchCodeList", branchCodeList);
		return goodsPayMentAccountDao.findPayment(param);
	}

	@Override
	public boolean savepayment(List<Map<String, Object>> paramslist) {

		boolean saveOk = false;
		int u = 0;
		for (Map<String, Object> map : paramslist) {

			// 把当前记录 的货款状态 改为 “网点已返”
			goodsPayMentAccountDao.updateGoodspaymentaccount(map);

			// 为中心插入一条记录 操作网点设为 中心
			goodsPayMentAccountDao.insertGoodspaymentaccount(map);

			// 更新货款登记表 的货款状态
			goodsPayMentAccountDao.updateGgoodspaymentcollect(map);

			u++;
		}
		if (paramslist.size() == u) {
			saveOk = true;
		}
		return saveOk;
	}

	@Override
	public List<IDynamicEntity> findPaymentByNo(Map<String, Object> params) {

		return goodsPayMentAccountDao.findPaymentByNo(params);
	}

	@Override
	public boolean updateCenterReceive(List<Map<String, Object>> paramslist) {
		List<AdvanceRecord> advanceRecordList = new ArrayList<AdvanceRecord>();
		boolean updateIsok = false;
		int u = 0;
		for (Map<String, Object> map : paramslist) {
			goodsPayMentAccountDao.updateGoodspaymentaccount(map);
			goodsPayMentAccountDao.updateGgoodspaymentcollect(map);
			u++;
			Integer tenantId = (Integer) map.get("tenantId");
			// 中心收款，在派件网点的预付款账户中增加相应代收货款额
			AdvanceRecord advanceRecord = new AdvanceRecord();
			advanceRecord.setTenantId(tenantId);
			advanceRecord.setBookDate((Date) map.get("collectDate")); // 产生日期
			advanceRecord.setSendDate(null); // 寄件日期
			advanceRecord.setWayBillNo(null); // 运单号
			advanceRecord.setCenter((String) map.get("center")); // 财务中心
			advanceRecord.setBranchCode((String) map.get("dispatchBranch")); // 网点(派件网点)
			advanceRecord.setAccountType(1); // 账户类型 '0:常用费用,1:代收货款'
			advanceRecord.setAmount((Double) map.get("paymentGoods")); // 发生金额
			User user = null;
			String updateUser = String.valueOf(map.get("updateUser"));
			if (StringUtils.isNotBlank(updateUser)) {
				user = userService.findByUserCode(tenantId, updateUser);
			}
			if (user != null) {
				advanceRecord.setOperator(user.getUserId()); // 操作人
			}
			advanceRecord.setPayDate(new Date()); // 交款日期#充值、提现的实际日期
			advanceRecord.setAdvancepayType(1); // 预付款类型：1:货款预付款；2：结算预付款
			advanceRecord.setDataFrom(DMSConstant.DATA_FROM_SYSTEM); // 来源#可选值：1-系统；2-用户
			advanceRecord.setFeeCode(DMSConstant.ADVANCE_FEE_CODE);// Jerry提出这个值默认为100
			log.debug("advanceRecord.getAmount()==" + advanceRecord.getAmount());
			advanceRecordList.add(advanceRecord);
		}

		// 扣减货款操作
		if (!advanceRecordList.isEmpty()) {
			advanceRecordService.saveAdvanceRecords(advanceRecordList);
		}
		if (paramslist.size() == u) {
			updateIsok = true;
		}
		return updateIsok;
	}

	@Override
	public List<IDynamicEntity> findAllPayment(Map<String, Object> param) {
		List<IDynamicEntity> resultList = null;
		// ArrayList<String> orderNos = null;
		List<IDynamicEntity> payMentAccountList = null;
		Map<String, GoodsPaymentStatistics> statisticsMap = null;
		GoodsPaymentStatistics resultData = null;
		try {
			// orderNos = (ArrayList<String>) param.get("orderNos");
			// 非编号查询处理
			// if (orderNos == null || orderNos.size() < 1) {
			List<String> branchCodeList = getBranchCodeList(param);
			param.put("branchCodeList", branchCodeList);
			// }
			payMentAccountList = goodsPayMentAccountDao.findAllPayment(param);
			// 初始化合计数据
			statisticsMap = new HashMap<String, GoodsPaymentStatistics>();
			resultList = new ArrayList<IDynamicEntity>();
			// 数据处理
			String dispatchBranch = null;
			Integer payMethod = null;
			String orderNo = null;
			Double amount = null;
			Integer collectState = null;
			for (Map<String, Object> dynamicEntity : payMentAccountList) {
				dispatchBranch = (String) dynamicEntity.get("dispatchBranch");
				orderNo = (String) dynamicEntity.get("orderNo");
				payMethod = (Integer) dynamicEntity.get("payMethod");
				collectState = (Integer) dynamicEntity.get("collectState");
				amount = (Double) dynamicEntity.get("collectAmount");
				if (dispatchBranch == null) {
					dispatchBranch = "";
				}
				// 支付方式不正确，非现金和pos机
				boolean isErrorPayment = payMethod != null && payMethod.equals(DMSConstant.PAYMENT_CASH) && payMethod.equals(DMSConstant.PAYMENT_POS);
				if (isErrorPayment) {
					continue;
				}
				resultData = statisticsMap.get(dispatchBranch);
				if (resultData == null) {
					resultData = new GoodsPaymentStatistics();
					// 设置网点
					resultData.setDispatchBranch(dispatchBranch);
					// 添加至map
					statisticsMap.put(dispatchBranch, resultData);
					// 添加至结果集
					resultList.add(resultData);
				}
				// 填充数据
				resultData.push(orderNo, collectState, payMethod, amount);
			}
			return resultList;
		} finally {
			resultList = null;
			// orderNos = null;
			payMentAccountList = null;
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
}

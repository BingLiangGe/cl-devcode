/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.payorder.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.contant.PayContants;
import com.chenlai.cloud.pay.payorder.dao.IPayOrderDao;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;
import com.chenlai.cloud.pay.sys.service.INotifyService;

/**
 * 支付订单Service
 * 
 * @author swing.luo
 */
@Service("payOrderService")
public class PayOrderServiceImpl implements IPayOrderService {

	@Autowired
	private INotifyService notifyService;

	@Autowired
	private IPayOrderDao payOrderDao;

	@Override
	public void savePayOrder(PayOrder payOrder) {
		payOrderDao.add(payOrder);
		// 同时保存支付通知
		notifyService.saveNotify(payOrder.getPayNo(), PayContants.NotifyType.PAY);
	}

	@Override
	public PayOrder queryByPayNo(String payNo) {
		return payOrderDao.queryByPayNo(payNo);
	}

	@Override
	public void updatePayResult(PayOrder payOrder) {
		payOrderDao.updatePayResult(payOrder);
	}

	@Override
	public void updatePaymethod(String payNo, String paymentMethod) {
		payOrderDao.updatePaymethod(payNo, paymentMethod);
	}

	@Override
	public PayOrder queryByBusinessNo(String productCode, String businessNo) {
		return payOrderDao.queryByBusinessNo(productCode, businessNo);
	}

	@Override
	public int closeByTimeout(String closeStatus, Date closeTime, String waitStatus, Date timeout) {
		return payOrderDao.closeByTimeout(closeStatus, closeTime, waitStatus, timeout);
	}

	@Override
	public List<PayOrder> getSuccessByPayNos(String[] payNos) {
		return payOrderDao.getSuccessByPayNos(payNos);
	}

}

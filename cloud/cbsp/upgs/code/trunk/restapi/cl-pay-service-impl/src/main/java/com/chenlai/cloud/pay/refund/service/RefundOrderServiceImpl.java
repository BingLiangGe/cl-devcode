/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.refund.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.contant.PayContants;
import com.chenlai.cloud.pay.refund.dao.IRefundOrderDao;
import com.chenlai.cloud.pay.refund.entity.RefundOrder;
import com.chenlai.cloud.pay.sys.service.INotifyService;

/**
 * 退款订单Service实现类
 * 
 * @author swing.luo
 */
@Service("refundOrderService")
public class RefundOrderServiceImpl implements IRefundOrderService {

	@Autowired
	private IRefundOrderDao refundOrderDao;

	@Autowired
	private INotifyService notifyService;

	@Override
	public void saveOrder(RefundOrder refundOrder) {
		refundOrderDao.add(refundOrder);
		// 同时保存支付通知
		notifyService.saveNotify(refundOrder.getRefundNo(), PayContants.NotifyType.REFUND);
	}

	@Override
	public RefundOrder queryByRefundNo(String refundNo) {
		return refundOrderDao.queryByRefundNo(refundNo);
	}

	@Override
	public RefundOrder queryByBusinessNo(String productCode, String businessNo) {
		return refundOrderDao.queryByBusinessNo(productCode, businessNo);
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.refund.service;

import com.chenlai.cloud.pay.refund.entity.RefundOrder;

/**
 * 退款订单Service
 * 
 * @author swing.luo
 */
public interface IRefundOrderService {

	/**
	 * 
	 * 保存订单信息
	 *
	 * @param refundOrder
	 */
	public void saveOrder(RefundOrder refundOrder);

	/**
	 * 
	 * 退款退款单号查询退款订单信息
	 *
	 * @param refundNo
	 * @return
	 */
	public RefundOrder queryByRefundNo(String refundNo);

	/**
	 * 
	 * 根据业务编号查询退款订单信息
	 *
	 * @param productCode 产品编号
	 * @param businessNo 业务编号
	 * @return
	 */
	public RefundOrder queryByBusinessNo(String productCode, String businessNo);
}

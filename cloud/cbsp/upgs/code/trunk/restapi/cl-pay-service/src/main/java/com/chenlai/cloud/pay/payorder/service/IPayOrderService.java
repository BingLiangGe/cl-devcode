/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.payorder.service;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.pay.payorder.entity.PayOrder;

/**
 * 支付订单Service
 * 
 * @author swing.luo
 * @param <PayInfo>
 */
public interface IPayOrderService {

	/**
	 * 
	 * 保存支付订单
	 *
	 * @param payOrder
	 */
	public void savePayOrder(PayOrder payOrder);

	/**
	 * 
	 * 根据支付订单号查询
	 *
	 * @param payNo
	 * @return PayOrder
	 */
	public PayOrder queryByPayNo(String payNo);

	/**
	 * 
	 * 更新支付方式
	 *
	 * @param payNo 支付订单号
	 * @param paymentMethod 支付方式 取值：PayContants.PaymentMethod
	 */
	public void updatePaymethod(String payNo, String paymentMethod);

	/**
	 * 
	 * 更新支付结果
	 *
	 * @param payOrder
	 */
	public void updatePayResult(PayOrder payOrder);

	/**
	 * 
	 * 根据业务编号查询订单信息
	 *
	 * @param productCode 产品编号
	 * @param businessNo 业务编号
	 * @return
	 */
	public PayOrder queryByBusinessNo(String productCode, String businessNo);

	/**
	 * 
	 * 关闭超过指定时间还未支付订单<br>
	 * 创建时间大于指定小时则表示关闭，默认24小时
	 *
	 * @param closeStatus 关闭状态 TRADE_CLOSE
	 * @param closeTime 当前时间，用于记录何时关闭
	 * @param waitStatus 超时条件，未支付状态 ：WAIT_PAY
	 * @param timeout 超时条件，小于此时间的订单表示需要关闭
	 * @return 返回关闭订单条数
	 */
	public int closeByTimeout(String closeStatus, Date closeTime, String waitStatus, Date timeout);

	/**
	 * 
	 * 根据一组支付订单号查询
	 *
	 * @param payNos 一组支付订单号
	 * @return 返回其中支付成功的订单信息
	 */
	public List<PayOrder> getSuccessByPayNos(String[] payNos);
}

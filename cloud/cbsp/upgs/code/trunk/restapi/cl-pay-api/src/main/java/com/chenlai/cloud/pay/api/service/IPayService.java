/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api.service;

import com.chenlai.cloud.pay.api.param.PayParam;
import com.chenlai.cloud.pay.api.param.RefundParam;
import com.chenlai.cloud.pay.api.result.PayListResult;
import com.chenlai.cloud.pay.api.result.PayResult;
import com.chenlai.cloud.pay.api.result.RefundListResult;
import com.chenlai.cloud.pay.api.result.RefundResult;

/**
 * 支付对外开放服务业务接口<br>
 * 提供创建支付、退款、查询、消息验证等功能
 * 
 * @author swing.luo
 */
public interface IPayService {

	/**
	 * 创建支付订单
	 *
	 * @return
	 */
	public PayResult createPay(PayParam param);

	/**
	 * 批量查询支付结果，只返回支付成功的订单数据
	 * 
	 * @param payNos 支付订单号，不能超过100条
	 * @param productCode 产品编号
	 * @param sign 签名
	 * @return PayListResult
	 */
	public PayListResult queryPayResult(String productCode, String sign, String[] payNos);

	/**
	 * 创建退款订单
	 *
	 * @return
	 */
	public RefundResult createRefund(RefundParam param);

	/**
	 * 批量查询退款订单结果，只返回退款成功的订单数据
	 * 
	 * 
	 * @param productCode 产品编号
	 * @param sign 签名
	 * @param payNos 支付订单号，不能超过100条
	 * @return PayListResult
	 */
	public RefundListResult queryRefundResult(String productCode, String sign, String[] refundNos);

	/**
	 * 
	 * 验证通知id是否有效
	 *
	 * @param notifyId
	 * @return true=有效,flase=无效
	 */
	public boolean verifyNotify(String notifyId);

}
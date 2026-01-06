/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.utils;

import java.util.HashMap;
import java.util.Map;

import com.chenlai.cloud.paas.common.util.DateUtils;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;

/**
 * 支付工具类
 * 
 * @author swing.luo
 */
public class PayUtils {

	/**
	 *
	 * 将通知所需要的参数提取出来，返回一个Map对象
	 *
	 * @param notifyId 通知Id
	 * @param payOrder 订单对象
	 * @return
	 */
	public static Map<String, String> getNotifyMap(PayOrder payOrder) {
		Map<String, String> paramMap = new HashMap<String, String>();
		paramMap.put("payNo", payOrder.getPayNo());
		paramMap.put("productCode", payOrder.getProductCode());
		paramMap.put("tenantId", String.valueOf(payOrder.getTenantId()));
		paramMap.put("tradeStatus", payOrder.getTradeStatus());
		paramMap.put("businessNo", payOrder.getBusinessNo());
		paramMap.put("subject", payOrder.getSubject());
		paramMap.put("body", payOrder.getBody());
		paramMap.put("totalFee", String.valueOf(payOrder.getTotalFee()));
		paramMap.put("extraParm", payOrder.getExtraParm());
		paramMap.put("paymentMethod", payOrder.getPaymentMethod());
		paramMap.put("paymentTime", DateUtils.dateToStr(payOrder.getPaymentTime()));
		return paramMap;
	}
}

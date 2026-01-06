/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api.helper;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.chenlai.cloud.pay.api.entity.PayInfo;
import com.chenlai.cloud.pay.api.param.PayParam;
import com.chenlai.cloud.pay.api.param.RefundParam;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;
import com.chenlai.cloud.pay.refund.entity.RefundOrder;

/**
 * 实体对象帮助类
 * 
 * @author swing.luo
 */
public class BeanHelper {

	/**
	 * 
	 * 将支付参数转换为payOrder对象
	 *
	 */
	public static PayOrder convertToPayOrder(PayParam param) {
		PayOrder payOrder = new PayOrder();
		Integer tenantId = StringUtils.isNotBlank(param.getTenantId()) ? Integer.valueOf(param.getTenantId()) : null;
		payOrder.setProductCode(param.getProductCode());
		payOrder.setTenantId(tenantId);
		payOrder.setBusinessNo(param.getBusinessNo());
		payOrder.setSubject(param.getSubject());
		payOrder.setBody(param.getBody());
		payOrder.setTotalFee(NumberUtils.createBigDecimal(param.getTotalFee()));
		payOrder.setExtraParm(param.getExtraParm());
		payOrder.setNotifyUrl(param.getNotifyUrl());
		payOrder.setReturnUrl(param.getReturnUrl());
		return payOrder;
	}

	/**
	 * 
	 * 将payOrder对象转换为PayInfo
	 *
	 */
	public static PayInfo convertToPayInfo(PayOrder payOrder) {
		PayInfo payInfo = new PayInfo();
		payInfo.setProductCode(payOrder.getProductCode());
		payInfo.setTenantId(payOrder.getTenantId());
		payInfo.setBusinessNo(payOrder.getBusinessNo());
		payInfo.setSubject(payOrder.getSubject());
		payInfo.setBody(payOrder.getBody());
		payInfo.setTotalFee(payOrder.getTotalFee().toString());
		payInfo.setExtraParm(payOrder.getExtraParm());
		payInfo.setPaymentMethod(payOrder.getPaymentMethod());
		payInfo.setPaymentTime(payOrder.getPaymentTime());
		return payInfo;
	}

	/**
	 * 
	 * 将支付参数转换为payOrder对象
	 *
	 */
	public static RefundOrder convertToRefundOrder(RefundParam param) {
		RefundOrder refundOrder = new RefundOrder();
		refundOrder.setProductCode(param.getProductCode());
		refundOrder.setBusinessNo(param.getBusinessNo());
		refundOrder.setPayNo(param.getPayNo());
		refundOrder.setRefundFee(NumberUtils.createBigDecimal(param.getRefundFee()));
		refundOrder.setRefundReason(param.getRefundReason());
		refundOrder.setExtraParm(param.getExtraParm());
		refundOrder.setNotifyUrl(param.getNotifyUrl());
		return refundOrder;
	}
}

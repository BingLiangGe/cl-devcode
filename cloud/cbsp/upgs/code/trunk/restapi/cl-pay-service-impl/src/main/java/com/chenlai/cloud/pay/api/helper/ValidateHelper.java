/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api.helper;

import java.util.Date;
import java.util.Map;

import com.chenlai.cloud.paas.common.contant.PayContants;
import com.chenlai.cloud.paas.common.exception.PAYException;
import com.chenlai.cloud.paas.common.helper.SignHelper;
import com.chenlai.cloud.paas.common.util.DateUtils;
import com.chenlai.cloud.paas.common.util.ParamValid;
import com.chenlai.cloud.pay.api.param.PayParam;
import com.chenlai.cloud.pay.api.param.RefundParam;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;
import com.chenlai.cloud.pay.refund.entity.RefundOrder;

/**
 * 验证工具类
 * 
 * @author swing.luo
 */
public class ValidateHelper {

	/**
	 * 
	 * 订单的参数效验
	 *
	 * @param param
	 */
	public static void validatePayParam(PayParam param) {
		// 参数为空验证
		ParamValid.validNull(param.getSign(), "SIGN_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getProductCode(), "PRODUCT_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getBusinessNo(), "BUSINESSNO_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getSubject(), "SUBJECT_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getTotalFee(), "TOTALFEE_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getNotifyUrl(), "NOTIFYURL_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getReturnUrl(), "RETURNURL_MUST_NOT_BE_NULL");
		// 参数长度验证
		ParamValid.validMaxLen(param.getProductCode(), 20, "PRODUCT_LENGTH_ERROR");
		ParamValid.validMaxLen(param.getTenantId(), 11, "TENANTID_LENGTH_ERROR");
		ParamValid.validMaxLen(param.getBusinessNo(), 32, "BUSINESSNO_LENGTH_ERROR");
		ParamValid.validMaxLen(param.getSubject(), 265, "SUBJECT_LENGTH_ERROR");
		ParamValid.validMaxLen(param.getBody(), 1000, "BODY_LENGTH_ERROR");
		ParamValid.validMaxLen(param.getExtraParm(), 5000, "EXTRAPARM_LENGTH_ERROR");
		ParamValid.validMaxLen(param.getNotifyUrl(), 200, "NOTIFYURL_LENGTH_ERROR");
		ParamValid.validMaxLen(param.getReturnUrl(), 200, "RETURNURL_LENGTH_ERROR");
		// 格式验证
		ParamValid.validNumber(param.getTenantId(), "TENANTID_ILLEGAL");
		ParamValid.validFee(param.getTotalFee(), "TOTALFEE_ILLEGAL");
		ParamValid.validURL(param.getNotifyUrl(), "NOTIFYURL_ILLEGAL");
		ParamValid.validURL(param.getReturnUrl(), "RETURNURL_ILLEGAL");
	}

	/**
	 * 
	 * 订单的参数效验
	 *
	 * @param param
	 */
	public static void validateRefundParam(RefundParam param) {
		// 参数为空验证
		ParamValid.validNull(param.getSign(), "SIGN_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getProductCode(), "PRODUCT_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getBusinessNo(), "BUSINESSNO_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getPayNo(), "PAYNO_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getRefundFee(), "REFUNDFEE_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getRefundReason(), "REFUNDREASON_MUST_NOT_BE_NULL");
		ParamValid.validNull(param.getNotifyUrl(), "NOTIFYURL_MUST_NOT_BE_NULL");
		// 参数长度验证
		ParamValid.validMaxLen(param.getProductCode(), 20, "PRODUCT_LENGTH_ERROR");
		ParamValid.validMaxLen(param.getBusinessNo(), 32, "BUSINESSNO_LENGTH_ERROR");
		ParamValid.validMaxLen(param.getExtraParm(), 5000, "EXTRAPARM_LENGTH_ERROR");
		ParamValid.validMaxLen(param.getNotifyUrl(), 200, "NOTIFYURL_LENGTH_ERROR");
		ParamValid.validMaxLen(param.getRefundReason(), 50, "REFUNDREASON_LENGTH_ERROR");
		// 格式验证
		ParamValid.validFee(param.getRefundFee(), "REFUNDFEE_ILLEGAL");
		ParamValid.validURL(param.getNotifyUrl(), "NOTIFYURL_ILLEGAL");
		// 退款理由只能为中文数字字母组成，不能带空格和其它字符
		ParamValid.validRegex(param.getRefundReason(), "^([a-zA-Z0-9\u4e00-\u9fa5])+$", "REFUNDREASON_ILLEGAL");
	}

	/**
	 * 
	 * 订单的业务验证，如果产品编号+业务订单号已经存在，则需要进行验证<br>
	 * 1.创建时间间隔不能低于三秒<br>
	 * 2.订单状态如果已经支付或关闭不能再进行支付<br>
	 * 3.新订单信息与原订单信息不一致不能再进行支付<br>
	 *
	 * @param payOrder
	 * @param param
	 */
	public static void validatePayBusi(PayOrder payOrder, PayParam param) {
		// 判断产品编号+业务编号的订单的创建时间，与新创建的订单相隔不能低于三秒
		Date now = DateUtils.getNow(), createTime = payOrder.getCreateTime();
		String tradeStatus = payOrder.getTradeStatus();
		if (DateUtils.getSecondBetween(createTime, now) < 3) {
			throw new PAYException("CREATE_ORDER_FREQUENCY");
		}
		// 判断产品编号+业务编号的订单是否已经支付成功，已经支付则不能再进行支付
		if (PayContants.TradeStatus.TRADE_SUCCESS.equals(tradeStatus)) {
			throw new PAYException("PAYORDER_HAS_TRADE_SUCCESS");
		}
		// 判断产品编号+业务编号的订单是否已经关闭，已经关闭则不能再进行支付
		if (PayContants.TradeStatus.TRADE_CLOSE.equals(tradeStatus)) {
			throw new PAYException("TRADE_NOT_ALLOWED_PAY");
		}
		// 判断交易信息是否发生了变化
		ParamValid.validNotEquals(payOrder.getTotalFee().toString(), param.getTotalFee(), "TRADE_TOTALFEE_NOT_MATCH");
		ParamValid.validNotEquals(payOrder.getSubject(), param.getSubject(), "TRADE_SUBJECT_NOT_MATCH");
		ParamValid.validNotEquals(payOrder.getBody(), param.getBody(), "TRADE_INFO_NOT_MATCH");
		ParamValid.validNotEquals(payOrder.getExtraParm(), param.getExtraParm(), "TRADE_INFO_NOT_MATCH");
		ParamValid.validNotEquals(payOrder.getNotifyUrl(), param.getNotifyUrl(), "TRADE_INFO_NOT_MATCH");
		ParamValid.validNotEquals(payOrder.getReturnUrl(), param.getReturnUrl(), "TRADE_INFO_NOT_MATCH");
		// 租户id验证
		String orderTenantId = payOrder.getTenantId() == null ? null : String.valueOf(payOrder.getTenantId());
		ParamValid.validNotEquals(orderTenantId, param.getTenantId(), "TRADE_INFO_NOT_MATCH");
	}

	/**
	 * 
	 * 订单的业务验证，如果产品编号+业务订单号已经存在，则需要进行验证<br>
	 * 1.创建时间间隔不能低于三秒<br>
	 * 2.订单状态如果已经支付或关闭不能再进行支付<br>
	 * 3.新订单信息与原订单信息不一致不能再进行支付<br>
	 *
	 * @param payOrder
	 * @param param
	 */
	public static void validateRefundBusi(RefundOrder refundOrder, RefundParam param) {
		// 判断产品编号+业务编号的订单的创建时间，与新创建的订单相隔不能低于三秒
		Date now = DateUtils.getNow(), createTime = refundOrder.getCreateTime();
		if (DateUtils.getSecondBetween(createTime, now) < 3) {
			throw new PAYException("CREATE_ORDER_FREQUENCY");
		}
		String refundStatus = refundOrder.getRefundStatus();
		// 订单是否已经支付成功，已经支付则不能再进行支付
		if (PayContants.RefundStatus.REFUND_SUCCESS.equals(refundStatus)) {
			throw new PAYException("REFUND_HAS_TRADE_SUCCESS");
		}
		// 订单是否已经关闭，已经关闭则不能再进行支付
		if (PayContants.RefundStatus.REFUND_CLOSE.equals(refundStatus)) {
			throw new PAYException("TRADE_TIMEOUT_OR_CLOSED");
		}
		// 判断交易信息是否发生了变化
		ParamValid.validNotEquals(refundOrder.getProductCode(), param.getProductCode(), "REFUND_INFO_NOT_MATCH");
		ParamValid.validNotEquals(refundOrder.getBusinessNo(), param.getBusinessNo(), "REFUND_INFO_NOT_MATCH");
		ParamValid.validNotEquals(refundOrder.getPayNo(), param.getPayNo(), "REFUND_INFO_NOT_MATCH");
		ParamValid.validNotEquals(refundOrder.getRefundFee().toString(), param.getRefundFee(), "REFUND_INFO_NOT_MATCH");
		ParamValid.validNotEquals(refundOrder.getRefundReason(), param.getRefundReason(), "REFUND_INFO_NOT_MATCH");
		ParamValid.validNotEquals(refundOrder.getExtraParm(), param.getExtraParm(), "REFUND_INFO_NOT_MATCH");
		ParamValid.validNotEquals(refundOrder.getNotifyUrl(), param.getNotifyUrl(), "REFUND_INFO_NOT_MATCH");
	}

	/**
	 * 
	 * 验证签名是否一致
	 *
	 * @param paramMap 生成签名的参数
	 * @param productKey 产品密钥
	 * @param sign 对比的签名
	 */
	public static void virefySign(Map<String, String> paramMap, String productKey, String sign) {
		if (!SignHelper.verifySign(paramMap, productKey, sign)) {
			throw new PAYException("SIGN_ILLEGAL");
		}
	}

}

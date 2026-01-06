/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.helper.alipay;

import java.util.HashMap;
import java.util.Map;

import com.chenlai.cloud.paas.common.util.DateUtils;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;
import com.chenlai.cloud.pay.refund.entity.RefundOrder;

/**
 * 
 * 支付宝工具类
 * 
 * @author Swing.Luo
 */
public class AlipayHelper {

	// 及时到账服务
	private final static String PAY_SERVICE = "create_direct_pay_by_user";

	// 退款服务
	private final static String REFUND_SERVICE = "refund_fastpay_by_platform_pwd";

	// 支付类型
	private final static String PAYMENT_TYPE = "1";

	private final static String SHOW_URL = "";

	private final static String ANTI_PHISHING_KEY = "";

	private final static String EXTER_INVOKE_IP = "";

	/**
	 * 
	 * 构建请求参数
	 *
	 * @param pay
	 * @return
	 */
	public static Map<String, String> buildParamMap(PayOrder payOrder, String notifyUrl, String returnUrl) {
		Map<String, String> paramMap = new HashMap<String, String>();
		paramMap.put("service", PAY_SERVICE);
		paramMap.put("partner", AlipayConfig.partner);
		paramMap.put("seller_email", AlipayConfig.seller_email);
		paramMap.put("_input_charset", AlipayConfig.input_charset);
		paramMap.put("payment_type", PAYMENT_TYPE);
		paramMap.put("notify_url", notifyUrl);
		paramMap.put("return_url", returnUrl);
		paramMap.put("out_trade_no", payOrder.getPayNo());
		paramMap.put("subject", payOrder.getSubject());
		paramMap.put("total_fee", String.valueOf(payOrder.getTotalFee()));
		paramMap.put("body", payOrder.getBody());
		paramMap.put("show_url", SHOW_URL);
		paramMap.put("anti_phishing_key", ANTI_PHISHING_KEY);
		paramMap.put("exter_invoke_ip", EXTER_INVOKE_IP);
		return buildRequestPara(paramMap);
	}

	/**
	 * 
	 * 构建请求参数
	 *
	 * @param pay
	 * @return
	 */
	public static Map<String, String> buildParamMap(RefundOrder refundOrder, String detailData, String notifyUrl) {
		Map<String, String> paramMap = new HashMap<String, String>();
		paramMap.put("service", REFUND_SERVICE);
		paramMap.put("partner", AlipayConfig.partner);
		paramMap.put("seller_email", AlipayConfig.seller_email);
		paramMap.put("_input_charset", AlipayConfig.input_charset);
		paramMap.put("notify_url", notifyUrl);
		paramMap.put("refund_date", DateUtils.dateToStr(refundOrder.getRefundTime()));
		paramMap.put("batch_num", "1");
		paramMap.put("batch_no", refundOrder.getTradeNo());
		paramMap.put("detail_data", detailData);
		return buildRequestPara(paramMap);
	}

	/**
	 * 生成要请求给支付宝的参数数组
	 * 
	 * @param sParaTemp 请求前的参数数组
	 * @return 要请求的参数数组
	 */
	private static Map<String, String> buildRequestPara(Map<String, String> sParaTemp) {
		// 除去数组中的空值和签名参数
		Map<String, String> sPara = AlipayCore.paraFilter(sParaTemp);
		// 生成签名结果
		String mysign = buildRequestMysign(sPara);
		// 签名结果与签名方式加入请求提交参数组中
		sPara.put("sign", mysign);
		sPara.put("sign_type", AlipayConfig.sign_type);
		return sPara;
	}

	/**
	 * 生成签名结果
	 * 
	 * @param sPara 要签名的数组
	 * @return 签名结果字符串
	 */
	public static String buildRequestMysign(Map<String, String> sPara) {
		String prestr = AlipayCore.createLinkString(sPara); // 把数组所有元素，按照“参数=参数值”的模式用“&”字符拼接成字符串
		String mysign = "";
		if (AlipayConfig.sign_type.equals("MD5")) {
			mysign = MD5.sign(prestr, AlipayConfig.key, AlipayConfig.input_charset);
		}
		return mysign;
	}

}

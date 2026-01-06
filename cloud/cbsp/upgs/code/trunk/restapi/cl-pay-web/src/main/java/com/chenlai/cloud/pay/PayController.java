/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.chenlai.cloud.helper.alipay.AlipayConfig;
import com.chenlai.cloud.helper.alipay.AlipayHelper;
import com.chenlai.cloud.paas.common.contant.PayContants;
import com.chenlai.cloud.paas.common.exception.PAYException;
import com.chenlai.cloud.paas.common.helper.ParameterHelper;
import com.chenlai.cloud.paas.common.helper.SignHelper;
import com.chenlai.cloud.paas.common.util.ParamValid;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;
import com.chenlai.cloud.pay.payorder.service.IPayOrderService;
import com.chenlai.cloud.pay.sys.service.IProductService;

/**
 * 支付页面
 * 
 * @author swing.luo
 */
@Controller
public class PayController extends AbstractController {

	/**
	 * 支付URL
	 */
	private static String ALIPAY_URL = AlipayConfig.ALIPAY_GATEWAY_NEW + "_input_charset=" + AlipayConfig.input_charset;

	/**
	 * 提交支付请求
	 */
	private static String SUBMIT_PAY = "submit/pay.do";

	@Autowired
	private IPayOrderService payOrderService;

	@Autowired
	private IProductService productService;

	@Value("#{properties['alipay.notifyurl']}")
	private String ALIPAY_NOTIFY_URL;

	@Value("#{properties['alipay.returnurl']}")
	private String ALIPAY_RETURN_URL;

	/***
	 * 
	 * 进入支付页面，选择支付方式<br>
	 * 目前只有支付宝，所以会直接提交支付其请求。
	 * 
	 * @param model
	 * @param payNo
	 * @return
	 */
	@RequestMapping("/pay")
	public String pay(Model model, String payNo, String sign, HttpServletRequest request) {
		PayOrder payOrder = null;
		Map<String, String> paramMap = null;
		String tradeStatus = null;
		String productCode = null;
		try {
			ParamValid.validNull(payNo, "PAYNO_MUST_NOT_BE_NULL");
			// 查询订单
			payOrder = payOrderService.queryByPayNo(payNo);
			// 订单不存在
			if (payOrder == null) {
				throw new PAYException("PAY_ORDER_NOT_EXIST");
			}
			tradeStatus = payOrder.getTradeStatus();
			productCode = payOrder.getProductCode();
			// 查询产品
			String productKey = productService.getProductKey(productCode);
			ParamValid.validNull(productKey, "PRODUCT_NOT_FOUND");
			// 签名验证
			Map<String, String> requsetParam = ParameterHelper.getRequestParam(request);
			if (!SignHelper.verifySign(requsetParam, productKey, sign)) {
				throw new PAYException("SIGN_ILLEGAL");
			}
			// 判断产品编号+业务编号的订单是否已经支付成功，已经支付则不能再进行支付
			if (PayContants.TradeStatus.TRADE_SUCCESS.equals(tradeStatus)) {
				throw new PAYException("PAYORDER_HAS_TRADE_SUCCESS");
			}
			// 判断产品编号+业务编号的订单是否已经关闭，已经关闭则不能再进行支付
			if (PayContants.TradeStatus.TRADE_CLOSE.equals(tradeStatus)) {
				throw new PAYException("TRADE_NOT_ALLOWED_PAY");
			}

			// 构建支付参数
			paramMap = new HashMap<String, String>();
			paramMap.put("payNo", payNo);
			/********** 预留业务，如果支付方式为空，则进入选择支付方式页面。已有支付方式则直接提交支付请求页面 ***************/
			// 支付方式是否为空
			if (StringUtils.isBlank(payOrder.getPaymentMethod())) {
				// 后续开发
				// return "selectPayMethodPage";
			}
			// 支付方式：目前只有支付宝
			paramMap.put("paymentMethod", PayContants.PaymentMethod.ALIPAY);
			/********** end ***************/
			// 页面数据 必须有fields，submitUrl属性
			model.addAttribute(ATTR_FIELDS, paramMap);
			model.addAttribute(ATTR_SUBMIT_URL, SUBMIT_PAY); // 直接提交支付
			return DISPATCHE_VIEW;
		} finally {
			payOrder = null;
			paramMap = null;
			tradeStatus = null;
			productCode = null;
		}
	}

	/**
	 * 
	 * 提交支付请求
	 *
	 * @param model
	 * @param payNo 支付订单号
	 * @param paymentMethod 支付方式
	 * @return
	 */
	@RequestMapping(value = "/submit/pay", method = RequestMethod.POST)
	public String toPay(Model model, String payNo, String paymentMethod) {
		PayOrder payOrder = null;
		try {
			ParamValid.validNull(payNo, "PAYNO_MUST_NOT_BE_NULL");
			ParamValid.validNull(paymentMethod, "PAYMENTMETHOD_ILLEGAL");
			// 查询订单
			payOrder = payOrderService.queryByPayNo(payNo);
			if (payOrder == null) {
				throw new PAYException("PAY_ORDER_NOT_EXIST");
			}
			// 支付方式为空则修改支付方式
			if (StringUtils.isBlank(payOrder.getPaymentMethod())) {
				// 修改支付方式
				payOrderService.updatePaymethod(payNo, paymentMethod);
			}
			// 支付宝 目前只有支付宝
			if (PayContants.PaymentMethod.ALIPAY.equals(paymentMethod)) {
				return toAliPay(payOrder, model);
			} else {
				throw new PAYException("PAYMENT_METHOD_ILLEGAL");
			}
		} finally {
			payOrder = null;
		}
	}

	/**
	 * 
	 * 支付宝支付请求处理
	 *
	 * @param payOrder
	 * @param model
	 * @return
	 */
	private String toAliPay(PayOrder payOrder, Model model) {
		Map<String, String> paramMap = null;
		try {
			// 构建支付包所需参数
			paramMap = AlipayHelper.buildParamMap(payOrder, ALIPAY_NOTIFY_URL, ALIPAY_RETURN_URL);
			// 页面数据 必须有fields，submitUrl属性
			model.addAttribute(ATTR_FIELDS, paramMap);
			model.addAttribute(ATTR_SUBMIT_URL, ALIPAY_URL);
			return DISPATCHE_VIEW;
		} finally {
			payOrder = null;
			paramMap = null;
		}
	}

}

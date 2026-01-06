/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.chenlai.cloud.paas.common.util.DateUtils;
import com.chenlai.cloud.paas.common.util.NoUtils;
import com.chenlai.cloud.paas.common.util.ParamValid;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;
import com.chenlai.cloud.pay.payorder.service.IPayOrderService;
import com.chenlai.cloud.pay.refund.entity.RefundOrder;
import com.chenlai.cloud.pay.refund.service.IRefundOrderService;
import com.chenlai.cloud.pay.sys.service.IProductService;

/**
 * 支付页面
 * 
 * @author swing.luo
 */
@Controller
public class RefundController extends AbstractController {

	private Logger logger = LoggerFactory.getLogger(RefundController.class);

	/**
	 * 支付URL
	 */
	private static String ALIPAY_URL = AlipayConfig.ALIPAY_GATEWAY_NEW + "_input_charset=" + AlipayConfig.input_charset;

	/**
	 * 提交退款请求
	 */
	private static String SUBMIT_REFUND = "submit/refund.do";

	@Autowired
	private IRefundOrderService refundOrderService;

	@Autowired
	private IProductService productService;

	@Autowired
	private IPayOrderService payOrderService;

	@Value("#{properties['alipay.notifyurl']}")
	private String ALIPAY_NOTIFY_URL;

	/***
	 * 
	 * 进入支付页面，选择支付方式<br>
	 * 目前只有支付宝，所以会直接提交支付其请求。
	 * 
	 * @param model
	 * @param payNo
	 * @return
	 */
	@RequestMapping("/refund")
	public String refund(Model model, String refundNo, String sign, HttpServletRequest request) {
		RefundOrder refundOrder = null;
		Map<String, String> paramMap = null;
		String productCode = null;
		String refundStatus = null;
		try {
			ParamValid.validNull(refundNo, "REFUNDNO_MUST_NOT_BE_NULL");
			// 查询订单
			refundOrder = refundOrderService.queryByRefundNo(refundNo);
			// 退款订单不存在
			if (refundOrder == null) {
				throw new PAYException("REFUND_ORDER_NOT_EXIST");
			}
			productCode = refundOrder.getProductCode();
			refundStatus = refundOrder.getRefundStatus();
			// 订单是否已经支付成功，已经支付则不能再进行支付
			if (PayContants.RefundStatus.REFUND_SUCCESS.equals(refundStatus)) {
				throw new PAYException("REFUND_HAS_TRADE_SUCCESS");
			}
			// 订单是否已经关闭，已经关闭则不能再进行支付
			if (PayContants.RefundStatus.REFUND_CLOSE.equals(refundStatus)) {
				throw new PAYException("TRADE_TIMEOUT_OR_CLOSED");
			}

			// 查询产品
			String productKey = productService.getProductKey(productCode);
			ParamValid.validNull(productKey, "PRODUCT_NOT_FOUND");
			// 签名验证
			Map<String, String> requsetParam = ParameterHelper.getRequestParam(request);
			if (!SignHelper.verifySign(requsetParam, productKey, sign)) {
				throw new PAYException("SIGN_ILLEGAL");
			}
			// 构建支付参数
			paramMap = new HashMap<String, String>();
			paramMap.put("refundNo", refundNo);
			/********** end ***************/
			// 页面数据 必须有fields，submitUrl属性
			model.addAttribute(ATTR_FIELDS, paramMap);
			model.addAttribute(ATTR_SUBMIT_URL, SUBMIT_REFUND); // 直接提交支付
			return DISPATCHE_VIEW;
		} finally {
			refundOrder = null;
			paramMap = null;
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
	@RequestMapping(value = "/submit/refund", method = RequestMethod.POST)
	public String toRefund(Model model, String refundNo) {
		RefundOrder refundOrder = null;
		String paymentMethod = null;
		try {
			ParamValid.validNull(refundNo, "REFUNDNO_MUST_NOT_BE_NULL");
			refundOrder = refundOrderService.queryByRefundNo(refundNo);
			// 判断原订单信息是否存在并且成功支付
			PayOrder payOrder = payOrderService.queryByPayNo(refundOrder.getPayNo());
			if (payOrder == null || !PayContants.TradeStatus.TRADE_SUCCESS.equals(payOrder.getTradeStatus())) {
				throw new PAYException("RETURN_PAYORDER_NOT_EXIST");
			}
			Date now = DateUtils.getNow();
			// 超过指定时间的订单不允许退款，默认30天
			if (DateUtils.getDayBetween(payOrder.getPaymentTime(), now) > 30) {
				throw new PAYException("PAYORDER_OVERDUE");
			}
			// 判断订单是否已经办理过退款
			if (PayContants.RefundStatus.REFUND_SUCCESS.equals(payOrder.getRefundStatus())) {
				throw new PAYException("PAYORDER_HAS_REFUND");
			}
			// 退款金额不能超过原支付金额
			if (refundOrder.getRefundFee().compareTo(payOrder.getTotalFee()) > 0) {
				throw new PAYException("REFUNDFEE_NOT_MORE_THAN_PAYFEE");
			}
			// 原订单的支付方式
			paymentMethod = payOrder.getPaymentMethod();
			// 支付宝 目前只有支付宝
			if (PayContants.PaymentMethod.ALIPAY.equals(paymentMethod)) {
				return toAliRefund(refundOrder, payOrder, model);
			} else {
				logger.error("退款订单的支付方式错误[paymentMethod={}]", paymentMethod);
				throw new PAYException("PAYMENT_METHOD_ILLEGAL");
			}
		} finally {
			refundOrder = null;
		}
	}

	/**
	 * 
	 * 支付宝退款请求处理
	 *
	 * @param payOrder
	 * @param model
	 * @return
	 */
	private String toAliRefund(RefundOrder refundOrder, PayOrder payOrder, Model model) {
		Map<String, String> paramMap = null;
		try {
			// 构建支付包所需参数
			paramMap = new HashMap<String, String>();
			String tradeNo = NoUtils.aliBatchNo();
			refundOrder.setRefundTime(DateUtils.getNow());
			refundOrder.setTradeNo(tradeNo);
			String detailData = payOrder.getOutTradeNo() + "^" + refundOrder.getRefundFee() + "^" + refundOrder.getRefundReason();
			paramMap = AlipayHelper.buildParamMap(refundOrder, detailData, ALIPAY_NOTIFY_URL);
			// 页面数据 必须有fields，submitUrl属性
			model.addAttribute(ATTR_FIELDS, paramMap);
			model.addAttribute(ATTR_SUBMIT_URL, ALIPAY_URL);
			return DISPATCHE_VIEW;
		} finally {
			refundOrder = null;
			paramMap = null;
		}
	}
}

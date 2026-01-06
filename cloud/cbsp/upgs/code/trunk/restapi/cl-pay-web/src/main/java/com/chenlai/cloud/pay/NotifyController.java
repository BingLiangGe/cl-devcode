/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay;

import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.chenlai.cloud.helper.alipay.AlipayCore;
import com.chenlai.cloud.helper.alipay.NotifyHelper;
import com.chenlai.cloud.paas.common.contant.PayContants;
import com.chenlai.cloud.paas.common.exception.PAYException;
import com.chenlai.cloud.paas.common.helper.SignHelper;
import com.chenlai.cloud.paas.common.util.DateUtils;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;
import com.chenlai.cloud.pay.payorder.service.IPayOrderService;
import com.chenlai.cloud.pay.queue.SendNotifyQueue;
import com.chenlai.cloud.pay.queue.UpdatePayQueue;
import com.chenlai.cloud.pay.sys.entity.Notify;
import com.chenlai.cloud.pay.sys.service.INotifyService;
import com.chenlai.cloud.pay.sys.service.IProductService;
import com.chenlai.cloud.utils.PayUtils;

/**
 * 接收第三方通知结果
 * 
 * @author Swing.luo
 */
@Controller
public class NotifyController extends AbstractController {

	private Logger logger = LoggerFactory.getLogger(NotifyController.class);

	@Autowired
	private IPayOrderService payOrderService;

	@Autowired
	private INotifyService notifyService;

	@Autowired
	private IProductService productService;

	/**
	 * 发送通知队列
	 */
	private SendNotifyQueue sendNotifyQueue = SendNotifyQueue.getInstance();

	/**
	 * 更新支付状态队列
	 */
	private UpdatePayQueue updatePayQueue = UpdatePayQueue.getInstance();

	/**
	 * 验证开关
	 */
	private static boolean isNotVerify = true;

	/**
	 * 
	 * 支付宝通知接口
	 *
	 * @param request
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/notify")
	public String notify(HttpServletRequest request) {
		Map<String, String> params = null;
		String tradeStatus = null;// 交易状态
		try {
			params = NotifyHelper.getRequestParams(request);
			logger.debug("notify url {}", AlipayCore.createLinkString(params));
			if (isNotVerify || NotifyHelper.verify(params)) {// 验证成功
				tradeStatus = params.get("trade_status");
				// 交易成功
				if (tradeStatus.equals("TRADE_FINISHED") || tradeStatus.equals("TRADE_SUCCESS")) {
					String payNo = params.get("out_trade_no");
					PayOrder payOrder = payOrderService.queryByPayNo(payNo);
					// 判断该笔订单是否已经做过处理
					if (payOrder != null) {
						// 更新支付结果
						updatePayResult(params, payOrder);
					}
					// 发送通知
					Notify notify = notifyService.queryByOrderNo(PayContants.NotifyType.PAY, payNo);
					if (notify != null) {
						sendNotify(notify);
					}
				}
			}
			return "success";
		} finally {
			params = null;
			tradeStatus = null;
		}
	}

	/**
	 * 
	 * 支付宝同步通知页面
	 *
	 * @param request
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	@RequestMapping("/return")
	public String returnUrl(Model model, HttpServletRequest request) {
		Map<String, String> params = null;
		String tradeStatus = null;// 交易状态
		PayOrder payOrder = null;
		Notify notify = null;
		try {
			params = NotifyHelper.getRequestParams(request);
			logger.debug("return url {}", AlipayCore.createLinkString(params));
			if (isNotVerify || NotifyHelper.verify(params)) {// 验证成功
				tradeStatus = params.get("trade_status");// 支付状态
				if (tradeStatus.equals("TRADE_SUCCESS") || tradeStatus.equals("TRADE_FINISHED")) {
					String payNo = params.get("out_trade_no");
					// 查询订单
					payOrder = payOrderService.queryByPayNo(payNo);
					// 发送通知
					notify = notifyService.queryByOrderNo(PayContants.NotifyType.PAY, payNo);
					// 支付订单不存在
					if (payOrder == null) {
						logger.error("PAY:支付订单【{}】不存在 ", payNo);
						throw new PAYException("PAY_ORDER_NOT_EXIST");
					}
					// 订单无通知记录
					if (notify == null) {
						logger.error("PAY:支付订单【{}】找不到通知记录，信息不完整.", payNo);
						throw new PAYException("NOT_FOUND_NOTIFY_RECORD");
					}
					// 更新支付结果
					updatePayResult(params, payOrder);
					// 发送通知请求
					sendNotify(notify);
					return returnToBus(model, notify, payOrder);
				} else {
					// 非法请求
					throw new PAYException("ILLEGAL_REQUEST");
				}
			} else {
				// 非法请求
				throw new PAYException("ILLEGAL_REQUEST");
			}
		} finally {
			payOrder = null;
			notify = null;
			params = null;
			tradeStatus = null;
		}
	}

	/**
	 * 
	 * 返回到业务系统页面
	 *
	 * @param model
	 * @param notify 通知
	 * @param payOrder
	 * @return
	 */
	public String returnToBus(Model model, Notify notify, PayOrder payOrder) {
		// 返回参数
		Map<String, String> paramMap = PayUtils.getNotifyMap(payOrder);
		paramMap.put("notifyId", notify.getNotifyId());
		paramMap.put("notifyType", notify.getNotifyType());
		// 获取产品密钥,生成签名
		String productKey = productService.getProductKey(payOrder.getProductCode());
		String mysign = SignHelper.buildMysign(paramMap, productKey);
		paramMap.put("sign", mysign);
		model.addAttribute("fields", paramMap);
		model.addAttribute("submitUrl", payOrder.getReturnUrl());
		return DISPATCHE_VIEW;
	}

	/**
	 * 
	 * 更新支付结果
	 *
	 * @param params
	 */
	private void updatePayResult(Map<String, String> params, PayOrder payOrder) {
		// 判断该笔订单是否已经做过处理，等待支付代表为做处理
		if (!PayContants.TradeStatus.TRADE_SUCCESS.equals(payOrder.getTradeStatus())) {
			String payerAcc = params.get("buyer_email");// 买家支付宝邮箱
			if (StringUtils.isBlank(payerAcc)) {
				payerAcc = params.get("buyer_id"); // 买家支付宝账户号
			}
			// 支付单号
			payOrder.setPayNo(params.get("out_trade_no"));
			// 付款时间
			String paramPaymentTime = params.get("gmt_payment");
			Date paymentTime = StringUtils.isNotBlank(paramPaymentTime) ? DateUtils.strToDate(paramPaymentTime) : DateUtils.getNow();
			// 付款时间
			payOrder.setPaymentTime(paymentTime);
			// 交易状态设置为成功
			payOrder.setTradeStatus(PayContants.TradeStatus.TRADE_SUCCESS);
			// 付款人账号
			payOrder.setPayerAcc(payerAcc);
			// 第三支付系统交易号
			payOrder.setOutTradeNo(params.get("trade_no"));
			// 添加到更新支付结果队列
			updatePayQueue.put(payOrder);
		}
	}

	/**
	 * 
	 * 添加发送通知
	 *
	 * @param payNo
	 */
	private void sendNotify(Notify notify) {
		// 如果订单通知对象已经执行过，则无需再发送通知
		if (notify.getNotifyNum().equals(0)) {
			// 发送通知请求
			sendNotifyQueue.put(notify);
		}
	}
}

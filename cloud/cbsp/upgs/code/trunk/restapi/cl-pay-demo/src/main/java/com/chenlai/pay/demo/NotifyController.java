/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.pay.demo;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.chenlai.cloud.pay.api.service.IPayService;
import com.chenlai.pay.core.ParameterHelper;
import com.chenlai.pay.core.SignHelper;

/**
 * 支付订单<br>
 * 修改日期：2015-10-26 <br>
 * 以下代码只是为了方便业务系统测试而提供的样例代码，业务可以根据自己网站的需要，按照技术文档编写,并非一定要使用该代码。 该代码仅供参考
 * 
 * @author swing.luo
 */
@Controller
public class NotifyController {

	private static String TRADE_SUCCESS = "TRADE_SUCCESS";

	private static String REFUND_SUCCESS = "REFUND_SUCCESS";

	@Value("#{configProperties['productKey']}")
	private String productKey;

	@Autowired
	private IPayService payService;

	/**
	 *
	 * 服务器异步通知 （用于支付，退款）<br>
	 * 以下代码 将支付和退款的通知一并处理，业务系统也可以根据自己设计分开处理。<br>
	 * 必须要返回 success ,使用@ResponseBody可以输出字符串，业务系统也可以自行处理
	 */
	@RequestMapping("/notify")
	@ResponseBody
	public String notify(Model model, HttpServletRequest request) {
		// 验证请求是否合法
		if (isValidRequest(request)) {
			// 通知类型
			String notifyType = request.getParameter("notifyType"); // 支付订单号
			if ("PAY".equals(notifyType)) {
				// 支付结果处理...
				String payNo = request.getParameter("payNo"); // 支付订单号
				String businessNo = request.getParameter("businessNo"); // 业务单号
				String tradeStatus = request.getParameter("tradeStatus"); // 支付状态
				// 判断状态 ,只有成功才会触发通知 ，tradeStatus如果不是"TRADE_SUCCESS" ，该请求属于非法请求
				if (TRADE_SUCCESS.equals(tradeStatus)) {
					// 处理的业务逻辑 ，需要过滤重复通知请求
					System.out.println("notify - 支付成功: payNo:" + payNo + " businessNo:" + businessNo);
				}
			} else if ("REFUND".equals(notifyType)) {
				// 退款业务处理....
				String refundNo = request.getParameter("refundNo"); // 退款订单号
				String businessNo = request.getParameter("businessNo"); // 业务单号
				String refundStatus = request.getParameter("refundStatus"); // 退款状态
				// 判断状态 ,只有成功才会触发通知 ，refundStatus如果不是"REFUND_SUCCESS" ，该请求属于非法请求
				if (REFUND_SUCCESS.equals(refundStatus)) {
					// 处理的业务逻辑 ，需要过滤重复通知请求
					System.out.println("notify - 退款成功: refundNo:" + refundNo + " businessNo:" + businessNo);
				}
			}
		} else {
			// 签名信息不正确，或许NotifyId失效
			// 业务处理...
			System.out.println("验证失败");
		}
		return "success";
	}

	/**
	 * 
	 * 同步通知调整页面 （用户支付）
	 *
	 * @param model
	 * @param request
	 * @return
	 */
	@RequestMapping("/return")
	public String returnUrl(Model model, HttpServletRequest request) {
		if (isValidRequest(request)) {
			// 获取参数
			String payNo = request.getParameter("payNo"); // 支付订单号
			String businessNo = request.getParameter("businessNo"); // 业务单号
			String tradeStatus = request.getParameter("tradeStatus"); // 业务单号
			// 判断状态 ,只有成功才会触发通知 ，tradeStatus如果不是"TRADE_SUCCESS" ，该请求属于非法请求
			if (TRADE_SUCCESS.equals(tradeStatus)) {
				// 下面为业务系统自己处理逻辑 ，需要过滤重复通知请求
				System.out.println("return - 支付成功: payNo:" + payNo + " businessNo:" + businessNo);
				model.addAttribute("payNo", payNo);
				model.addAttribute("businessNo", businessNo);
			} else {
				// 错误处理，各业务系统自行处理
				model.addAttribute("errorCode", "ILLEGAL_REQUEST");
				model.addAttribute("errorMessage", "非法请求");
				return "/error";
			}
		} else {
			// 签名信息不正确，或许NotifyId失效
			System.out.println("验证失败");
			model.addAttribute("errorCode", "ILLEGAL_REQUEST");
			model.addAttribute("errorMessage", "验证失败");
			return "/error";
		}
		return "/pay/return";
	}

	/**
	 * 
	 * 验证请求是否合法
	 *
	 * @param request
	 * @return
	 */
	public boolean isValidRequest(HttpServletRequest request) {
		// request中参数
		Map<String, String> paramMap = ParameterHelper.getRequestParam(request);
		String sign = paramMap.get("sign");
		String notifyId = paramMap.get("notifyId");
		// 签名验证
		if (!SignHelper.verifySign(paramMap, productKey, sign)) {
			return false;
		}
		// 验证通知id是否有效
		if (!payService.verifyNotify(notifyId)) {
			return false;
		}
		return true;
	}
}

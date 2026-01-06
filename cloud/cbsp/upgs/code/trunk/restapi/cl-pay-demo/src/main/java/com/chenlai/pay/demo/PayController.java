/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.pay.demo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.chenlai.cloud.pay.api.entity.PayInfo;
import com.chenlai.cloud.pay.api.param.PayParam;
import com.chenlai.cloud.pay.api.result.PayListResult;
import com.chenlai.cloud.pay.api.result.PayResult;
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
public class PayController {
	// 支付网关
	@Value("#{configProperties['cl.pay.url']}")
	private String CL_PAY_URL;

	@Value("#{configProperties['productCode']}")
	private String productCode;

	@Value("#{configProperties['productKey']}")
	private String productKey;

	@Value("#{configProperties['notifyUrl']}")
	private String notifyUrl;

	@Value("#{configProperties['returnUrl']}")
	private String returnUrl;

	@Autowired
	private IPayService payService;

	/**
	 * 
	 * 支付页面入口<br>
	 * 访问地址：http://项目地址/cl-pay-demo/pay.do
	 * 
	 */
	@RequestMapping("/pay")
	public String index(Model model) {
		model.addAttribute("productCode", productCode);
		model.addAttribute("notifyUrl", notifyUrl);
		model.addAttribute("returnUrl", returnUrl);
		return "/pay/index";
	}

	/**
	 * 
	 * 查询支付订单状态
	 *
	 * @param model
	 * @return
	 */
	@RequestMapping("/queryPayResult")
	public String queryPayResult(Model model) {
		String productCode = "DMS";
		String[] payNos = { "Z201510271114578899975536", "Z201510271142237301025703" };
		// 将参数封装到map中
		Map<String, String> param = new HashMap<String, String>();
		param.put("productCode", productCode);
		param.put("payNos", ParameterHelper.joinArray(payNos));
		String sign = SignHelper.buildMysign(param, productKey);
		// 只返回交易成功的数据
		PayListResult result = payService.queryPayResult(productCode, sign, payNos);
		if (result.isSuccess()) {
			// 业务处理。。。
			List<PayInfo> results = result.getResults();
			for (PayInfo payInfo : results) {
				System.out.println(payInfo.getProductCode());
			}
			model.addAttribute("payListResult", results);
			return "/pay/queryPayResult";
		} else {
			// 错误信息
			model.addAttribute("errorCode", result.getErrorCode());
			model.addAttribute("errorMessage", result.getErrorMessage());
			return "/error";
		}
	}

	/**
	 * 
	 * 提交支付请求
	 *
	 */
	@RequestMapping("/submitPay")
	public String submitPay(Model model, PayParam param) {
		// 创建支付订单
		try {
			// 生成支付订单签名
			String paySign = SignHelper.buildMysign(param.toMap(), productKey);
			param.setSign(paySign);
			// 创建支付订单 dubbo接口
			PayResult result = payService.createPay(param);
			if (result.isSuccess()) {
				String payNo = result.getPayNo();
				// 生成签名串
				Map<String, String> paramMap = new HashMap<String, String>();
				paramMap.put("payNo", payNo);
				String mysign = SignHelper.buildMysign(paramMap, productKey);
				// 转向支付页面参数
				model.addAttribute("payNo", payNo);
				model.addAttribute("sign", mysign);
				model.addAttribute("CL_PAY_URL", CL_PAY_URL);
			} else {
				// 错误信息
				model.addAttribute("errorCode", result.getErrorCode());
				model.addAttribute("errorMessage", result.getErrorMessage());
				return "/error";
			}
		} catch (Exception e) {
			// 异常处理...
			e.printStackTrace();
		}
		return "/pay/submitPay";
	}
}

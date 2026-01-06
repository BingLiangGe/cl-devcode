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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.pay.payorder.service.IPayOrderService;
import com.chenlai.cloud.pay.queue.SaveNotifyQueue;
import com.chenlai.cloud.pay.sys.entity.Notify;

/**
 * 测试类
 * 
 * @author swing.luo
 */
@RestController
public class TestController {

	protected Logger logger = LoggerFactory.getLogger(this.getClass());

	@Value("#{properties['alipay.notifyurl']}")
	private String ALIPAY_NOTIFY_URL;

	@Value("#{properties['alipay.returnurl']}")
	private String ALIPAY_RETURN_URL;

	@Autowired
	private IPayOrderService payOrderService;

	@RequestMapping("/test")
	public Map<String, Object> test(String payNo, HttpServletRequest request) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("test", "ok");
		resultMap.put("test1", "您好");
		resultMap.put("outNotify", ALIPAY_NOTIFY_URL);
		resultMap.put("outReuturn", ALIPAY_RETURN_URL);
		return resultMap;
	}

	private SaveNotifyQueue notifyQueue = SaveNotifyQueue.getInstance();

	@RequestMapping("/addNotify")
	public Map<String, Object> test(Notify notify) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		// payOrderService.add(payOrder);
		notify.setOrderNo("11111");
		notify.setCreateTime(new Date());
		// notify.setNotifyStatus(0);

		notifyQueue.put(notify);
		resultMap.put("size", notifyQueue.size());
		resultMap.put("test", "ok");
		resultMap.put("test1", "您好");
		resultMap.put("message", MessageHelper.getMessage("PY1000"));
		resultMap.put("notifyUrl", MessageHelper.getMessage("alipay.notifyurl"));
		resultMap.put("data", notify);
		return resultMap;
	}

}

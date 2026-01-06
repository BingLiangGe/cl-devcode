/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.api;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.push.IPushMessageService;
import com.chenlai.cloud.ems.util.FormVaild;
import com.chenlai.cloud.ems.util.ResultMapUtils;

/**
 * 消息已读认证
 * 
 * @auther piano.pi
 */
@RestController
public class PushController {

	private Logger log = LoggerFactory.getLogger(this.getClass()); 

	@Autowired
	private IPushMessageService pushMessageService;

	@RequestMapping(value = "/message/feedback")
	public Map<String, Object> feedback(String messageId) {
		// 参数验证
		if (log.isInfoEnabled()) {
			log.info("参数验证:" + messageId);
		}
		FormVaild.validNull(messageId, "10000");
		FormVaild.validInt(messageId, "10003");
		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
		if (log.isInfoEnabled()) {
			log.info("更新推送消息");
		}
		pushMessageService.markPushMessageIsRead(Integer.parseInt(messageId), 1);
		if (log.isInfoEnabled()) {
			log.info("更新推送消息成功并返回");
		}
		return jsonMap;
	}

}

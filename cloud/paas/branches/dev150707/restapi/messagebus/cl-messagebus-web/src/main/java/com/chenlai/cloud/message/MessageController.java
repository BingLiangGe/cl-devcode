/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.message;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;

/**
 * 消息推送控制器
 * 
 * @author Terry.Zhong
 */
@RestController
@RequestMapping(value = "/msg")
public class MessageController {

	/**
	 * 
	 * 查询消息列表
	 *
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity queryMessage(HttpServletRequest request) {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		entity.setErrorMessage("errorMessage");

		return entity;
	}
}

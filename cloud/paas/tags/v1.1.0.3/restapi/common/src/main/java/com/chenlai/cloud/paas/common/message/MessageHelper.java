/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.message;

import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

/**
 * 读取消息的Helper
 *
 * @author Tony.Tong
 */
@Service
public class MessageHelper {

	private static MessageSource messageSource;

	/**
	 * 设置messageSource
	 *
	 * @param messageSource messageSource
	 */
	public static final void setMessageSource(MessageSource messageSource) {
		MessageHelper.messageSource = messageSource;
	}

	/**
	 * 根据消息编码获取消息内容.
	 *
	 * @param code 消息编码
	 * @return 消息内容
	 */
	public static String getMessage(String code) {
		return getMessage(code, null);
	}

	/**
	 * 根据消息编码获取消息内容.
	 *
	 * @param code 消息编码
	 * @param args 消息参数
	 * @return 消息内容
	 */
	public static String getMessage(String code, Object[] args) {
		return getMessage(code, args, Locale.getDefault());
	}

	/**
	 * 根据消息编码获取消息内容.
	 *
	 * @param code 消息编码
	 * @param args 消息参数
	 * @param locale 本地化类
	 * @return 消息内容
	 */
	public static String getMessage(String code, Object[] args, Locale locale) {
		return messageSource.getMessage(code, args, locale);
	}

}

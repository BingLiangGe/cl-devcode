/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.common.exception;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import com.chenlai.cloud.paas.common.message.MessageHelper;

/**
 * 全局错误处理类。
 *
 * @author Tony.Tong
 */
@ControllerAdvice
@EnableWebMvc
public class GlobalExceptionController {
	private static Logger logger = LoggerFactory.getLogger(GlobalExceptionController.class);

	private static final String ERROR_CODE = "errorCode";

	private static final String ERROR_MESSAGE = "errorMessage";

	private static final String ERR500CODE = "SYSTEM_ERROR";

	private static final String ERR500MESSAGE = MessageHelper.getMessage(ERR500CODE);

	/**
	 * 错误页面
	 */
	private static final String ERRER_VIEW = "error";

	/**
	 * 对支付平台进行处理.
	 *
	 * @param ex PAYException
	 * @return
	 * @throws Exception
	 */
	@ExceptionHandler(value = PAYException.class)
	public String handleChenLaiError(PAYException ex, HttpServletRequest request) throws Exception {
		ex.printStackTrace();
		String errCode = ex.getCode();
		if (StringUtils.isBlank(errCode)) {
			errCode = ERR500CODE;
		}
		String errMsg = ex.getMessage();
		if (StringUtils.isBlank(errCode)) {
			errMsg = ERR500MESSAGE;
		}
		request.setAttribute(ERROR_CODE, errCode);
		request.setAttribute(ERROR_MESSAGE, errMsg);
		return ERRER_VIEW;
	}

	/**
	 * 缺省的错误处理器，所有特定错误无法处理的异常，均由此Handler处理.
	 *
	 * @param ex
	 * @return
	 * @throws Exception
	 */
	@ExceptionHandler(value = Exception.class)
	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	public String handleDefaultError(Exception ex, HttpServletRequest request) throws Exception {
		request.setAttribute(ERROR_CODE, ERR500CODE);
		request.setAttribute(ERROR_MESSAGE, ERR500MESSAGE);
		logger.error("error", ex);
		return ERRER_VIEW;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.common.exception;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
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

	private static final String ERR500CODE = "p0000";

	private static final String ERR500MESSAGE = MessageHelper.getMessage(ERR500CODE);

	/**
	 * 对ChenLaiException进行处理.
	 *
	 * @param ex ChenLaiException
	 * @return
	 * @throws Exception
	 */
	@ExceptionHandler(value = CLException.class)
	@ResponseBody
	public Map<String, String> handleChenLaiError(CLException ex) throws Exception {
		ex.printStackTrace();

		Map<String, String> result = new HashMap<String, String>();
		String errCode = ex.getCode();
		if (StringUtils.isBlank(errCode)) {
			errCode = ERR500CODE;
		}
		String errMsg = ex.getMessage();
		if (StringUtils.isBlank(errCode)) {
			errMsg = ERR500MESSAGE;
		}
		result.put(ERROR_CODE, errCode);
		result.put(ERROR_MESSAGE, errMsg);
		return result;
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
	@ResponseBody
	public Map<String, String> handleDefaultError(Exception ex) throws Exception {
		ex.printStackTrace();
		Map<String, String> result = new HashMap<String, String>();
		result.put(ERROR_CODE, ERR500CODE);
		result.put(ERROR_MESSAGE, ERR500MESSAGE);
		logger.error("error", ex);
		return result;
	}
}

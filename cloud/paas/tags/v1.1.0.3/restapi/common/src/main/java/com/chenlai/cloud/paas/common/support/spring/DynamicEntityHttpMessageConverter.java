/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.support.spring;

import java.io.IOException;

import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;

import com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;

/**
 * 对DynamicEntity进行双向转换的类。
 * 
 * @author Tony.Tong
 */
public class DynamicEntityHttpMessageConverter extends FastJsonHttpMessageConverter {

	@Override
	protected boolean supports(Class<?> clazz) {
		return DynamicExchangeEntity.class.isAssignableFrom(clazz);
	}

	@Override
	protected Object readInternal(Class<? extends Object> clazz, HttpInputMessage inputMessage) throws IOException, HttpMessageNotReadableException {
		return super.readInternal(DynamicExchangeEntity.class, inputMessage);
	}

	@Override
	protected void writeInternal(Object obj, HttpOutputMessage outputMessage) throws IOException, HttpMessageNotWritableException {
		super.writeInternal(obj, outputMessage);
	}

}

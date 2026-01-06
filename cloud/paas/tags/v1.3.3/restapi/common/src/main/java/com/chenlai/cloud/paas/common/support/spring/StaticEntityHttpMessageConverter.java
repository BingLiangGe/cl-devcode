/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.support.spring;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;

/**
 * 对静态实体类进行双向转换的类，静态实体类必须要继承于AbstractStaticEntity。
 * 
 * @author Tony.Tong
 */
public class StaticEntityHttpMessageConverter extends FastJsonHttpMessageConverter {
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Override
	protected boolean supports(Class<?> clazz) {
		return StaticExchangeEntity.class.isAssignableFrom(clazz);
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@Override
	protected Object readInternal(Class<? extends Object> clazz, HttpInputMessage inputMessage) throws IOException, HttpMessageNotReadableException {
		StaticExchangeEntity object = (StaticExchangeEntity) super.readInternal(clazz, inputMessage);
		List convertResult = object.getMain();
		List newConverResult = new ArrayList();
		if (convertResult != null && !convertResult.isEmpty()) {
			if (convertResult.get(0) instanceof JSONObject) {
				// 把JSONObject转成实际vo对象
				for (int i = 0; i < convertResult.size(); i++) {
					JSONObject jsonObject = (JSONObject) convertResult.get(i);
					String className = (String) jsonObject.get("$type");
					jsonObject.remove("$type");
					try {
						newConverResult.add(JSON.toJavaObject(jsonObject, Class.forName(className)));
					} catch (ClassNotFoundException e) {
						log.error("JSON转换异常", e);
					}
				}
				object.setMain(newConverResult);
				return object;
			}
		}
		return object;
	}

	@Override
	protected void writeInternal(Object obj, HttpOutputMessage outputMessage) throws IOException, HttpMessageNotWritableException {
		super.writeInternal(obj, outputMessage);
	}

}

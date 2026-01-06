/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.support.spring;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.support.spring.FastJsonHttpMessageConverter;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 对DynamicEntity进行双向转换的类。
 *
 * @author Tony.Tong
 */
public class DynamicEntityHttpMessageConverter extends FastJsonHttpMessageConverter {

	private final static String TYPE_NAME = "@type";

	@Override
	protected boolean supports(Class<?> clazz) {
		return DynamicExchangeEntity.class.isAssignableFrom(clazz);
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	protected Object readInternal(Class<? extends Object> clazz, HttpInputMessage inputMessage) throws IOException, HttpMessageNotReadableException {
		DynamicExchangeEntity exchgEntity = (DynamicExchangeEntity) super.readInternal(DynamicExchangeEntity.class, inputMessage);
		List main = this.convertToBean(exchgEntity.getMain());
		exchgEntity.setMain(main);
		return exchgEntity;
	}

	@Override
	protected void writeInternal(Object obj, HttpOutputMessage outputMessage) throws IOException, HttpMessageNotWritableException {
		super.writeInternal(obj, outputMessage);
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private List convertToBean(List items) {
		if (items == null || items.size() == 0) {
			return items;
		}

		Object firstItem = items.get(0);
		if (!(firstItem instanceof JSONObject)) {
			return items;
		}
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		for (Iterator<JSONObject> irItem = items.iterator(); irItem.hasNext();) {
			JSONObject item = irItem.next();
			DynamicEntity entity = new DynamicEntity();
			for (Iterator<String> irField = item.keySet().iterator(); irField.hasNext();) {
				String fieldName = irField.next();
				if (TYPE_NAME.equalsIgnoreCase(fieldName)) {
					continue;
				}
				Object value = item.get(fieldName);
				if (value instanceof List) {
					convertToBean((List) value);
				}
				entity.put(fieldName, value);
			}
			result.add(entity);
		}
		return result;
	}
}

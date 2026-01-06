/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

import java.util.ArrayList;
import java.util.List;

/**
 * 变更实体类的分离，由于DynamicExchangeEntity/StaticExchangeEntity中的变更数据里是包含了增删改的数据，
 * 此类则是用来对此数据进行分割。
 * 
 * @author tony.tong
 */
public final class ChangedEntitySplitter {
	/**
	 * 获取需要新增的实体对象集合.
	 *
	 * @param changedData 
	 *            变更数据，此值一般来自于DynamicExchangeEntity/StaticExchangeEntity的main属性
	 * @return 用户新增的实体
	 */
	@SuppressWarnings("unchecked")
	public final static <T> List<T> getInsertedEntity(
			List<? extends IChangeState> changedData) {
		if (changedData == null || changedData.size() == 0) {
			return null;
		}
		IChangeState row;
		List<T> result = new ArrayList<T>();
		for (int i = 0, len = changedData.size(); i < len; i++) {
			row = changedData.get(i);
			if (row.inserted()) {
				result.add((T) changedData.get(i));
			}
		}
		if (result.size() == 0) {
			return null;
		}
		return result;
	}

	/**
	 * 获取需要修改的实体对象集合.
	 *
	 * @param changedData 
	 *            变更数据，此值一般来自于DynamicExchangeEntity/StaticExchangeEntity的main属性
	 * @return 用户新增的实体
	 */
	@SuppressWarnings("unchecked")
	public final static <T> List<T> getUpdatedEntity(
			List<? extends IChangeState> changedData) {
		if (changedData == null || changedData.size() == 0) {
			return null;
		}
		IChangeState row;
		List<T> result = new ArrayList<T>();
		for (int i = 0, len = changedData.size(); i < len; i++) {
			row = changedData.get(i);
			if (row.updated()) {
				result.add((T) changedData.get(i));
			}
		}
		if (result.size() == 0) {
			return null;
		}
		return result;
	}

	/**
	 * 获取需要删除的实体对象集合.
	 *
	 * @param changedData 
	 *            变更数据，此值一般来自于DynamicExchangeEntity/StaticExchangeEntity的main属性
	 * @return 用户新增的实体
	 */
	@SuppressWarnings("unchecked")
	public final static <T> List<T> getDeletedEntity(
			List<? extends IChangeState> changedData) {
		if (changedData == null || changedData.size() == 0) {
			return null;
		}
		IChangeState row;
		List<T> result = new ArrayList<T>();
		for (int i = 0, len = changedData.size(); i < len; i++) {
			row = changedData.get(i);
			if (row.deleted()) {
				result.add((T) changedData.get(i));
			}
		}
		if (result.size() == 0) {
			return null;
		}
		return result;
	}

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * 动态实体类,所有的静态实体类也需继承此类，其中每个get/set属性均需调用getValue/setValue方法。
 * 
 * @author Tony.Tong
 */
public class DynamicEntity extends AbstractChangeState implements IDynamicEntity, Serializable {

	private static final long serialVersionUID = -2139409380339731912L;

	private static final String DATA_STATE = "rs";

	private Map<String, Object> record = new HashMap<String, Object>();

	/**
	 * DynamicEntity Constructor.
	 *
	 */
	public DynamicEntity() {
	}

	/**
	 * 从另外一个IDynamicEntity构造对象.
	 *
	 * @param entity
	 */
	public DynamicEntity(IDynamicEntity entity) {
		this.record = entity.getRecord();
	}

	/**
	 * 用于两个动态实体类之间的数据拷贝。
	 *
	 * @return 返回动态实体类的记录集
	 */
	public Map<String, Object> getRecord() {
		return this.record;
	}

	/**
	 * 取指定字段的值。
	 * 
	 * @param <T>
	 *
	 * @param fieldName 字段名
	 * @return 字段值
	 */
	@SuppressWarnings("unchecked")
	public <T> T getValue(String fieldName) {
		return (T) this.record.get(fieldName);
	}

	/**
	 * 设置字段的值。
	 * 
	 * @param <T>
	 *
	 * @param fieldName 字段名
	 * @param value 字段值
	 * @return 记录本身，可用于链式操作
	 */
	public <T> DynamicEntity setValue(String fieldName, T value) {
		this.record.put(fieldName, value);
		return this;
	}

	@Override
	public String getRs() {
		return (String) this.record.get(DATA_STATE);
	}

	@Override
	public void setRs(String rs) {
		this.record.put(DATA_STATE, rs);
	}

	@Override
	public int size() {
		return this.record.size();
	}

	@Override
	public boolean isEmpty() {
		return this.record.isEmpty();
	}

	@Override
	public boolean containsKey(Object key) {
		return this.record.containsKey(key);
	}

	@Override
	public boolean containsValue(Object value) {
		return this.record.containsValue(value);
	}

	@Override
	public Object get(Object key) {
		return this.record.get(key);
	}

	@Override
	public Object put(String key, Object value) {
		return this.record.put(key, value);
	}

	@Override
	public Object remove(Object key) {
		return this.record.remove(key);
	}

	@Override
	public void putAll(Map<? extends String, ? extends Object> m) {
		this.record.putAll(m);
	}

	@Override
	public void clear() {
		this.record.clear();
	}

	@Override
	public Set<String> keySet() {
		return this.record.keySet();
	}

	@Override
	public Collection<Object> values() {
		return this.record.values();
	}

	@Override
	public Set<java.util.Map.Entry<String, Object>> entrySet() {
		return this.record.entrySet();
	}

	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		return super.equals(obj);
	}

	@Override
	public String toString() {
		return this.record.toString();
	}

}

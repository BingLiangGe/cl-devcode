/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 输入输出参数,用来做自定义数据库操作更新操作
 * 
 * @auther piano.pi
 */
public class BizRecord {


	/**
	 * 数据集(key:JAVA对象属性 value:属性值)
	 */
	private Map<String, Object> localMap = new HashMap<String, Object>();

	private Boolean delete;

	private Integer version;

	public Object getValue(String fieldName) {
		return localMap.get(fieldName);
	}

	List<BizRecord> getDetailBO(String fieldName) {
		return (List<BizRecord>) localMap.get(fieldName);
	}

	Integer getIntValue(String fieldName) {
		return (Integer) localMap.get(fieldName);
	}

	String getStringValue(String fieldName) {
		return (String) localMap.get(fieldName);
	}

	BizRecord setValue(String fieldName, Object value) {
		localMap.put(fieldName, value);
		return this;
	}

	BizRecord setStringValue(String fieldName, String value) {
		localMap.put(fieldName, value);
		return this;
	}

	BizRecord setIntValue(String fieldName, Integer value) {
		localMap.put(fieldName, value);
		return this;
	}

	public Map<String, Object> getLocalMap() {
		return localMap;
	}

	public void setLocalMap(Map<String, Object> localMap) {
		this.localMap = localMap;
	}

	public Boolean getDelete() {
		return delete;
	}

	public void setDelete(Boolean delete) {
		this.delete = delete;
	}

	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

}

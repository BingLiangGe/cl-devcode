/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.bizcache;

import com.chenlai.cloud.ems.basicdata.BasicCacheBiz;

/**
 * TODO
 * 
 * @author swing.luo
 */
public class CacheRecord {

	private final static Integer DELETED_VALUE = 1;

	private boolean delete = false;

	private BasicCacheBiz localMap;

	/**
	 * 
	 * 是否删除
	 *
	 * @return
	 */
	public boolean isDelete() {
		return delete;
	}

	/**
	 * 
	 * 设置删除标识
	 *
	 * @param delete
	 */
	public void setDelete(boolean delete) {
		this.delete = delete;
	}

	/**
	 * 
	 * 获取当前资料的数据
	 *
	 * @return
	 */
	public BasicCacheBiz getLocalMap() {
		return localMap;
	}

	/**
	 * 
	 * 设置当前资料的数据
	 *
	 */
	public void setLocalMap(BasicCacheBiz localMap) {
		this.localMap = localMap;
		// 清空时间字段，对PDA无用
		this.localMap.setSynTime(null);
		this.localMap.setDeleteFlag(null);
		if (DELETED_VALUE.equals(localMap.getDeleteFlag())) {
			setDelete(true);
		}
	}

}

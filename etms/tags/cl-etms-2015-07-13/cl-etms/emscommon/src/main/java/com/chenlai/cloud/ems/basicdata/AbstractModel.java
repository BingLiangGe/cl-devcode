/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.basicdata;

import com.chenlai.cloud.ems.util.Pager;

/**
 *  基础的功能查询model
 * 
 * @auther swing.luo	
 */
public abstract class AbstractModel {

	/**
	 * 分页属性
	 */
	private Pager pager = new Pager();

	public Pager getPager() {
		return pager;
	}

	public void setPager(Pager pager) {
		this.pager = pager;
	}
}


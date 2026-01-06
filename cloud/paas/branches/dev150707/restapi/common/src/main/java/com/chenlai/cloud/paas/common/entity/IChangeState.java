/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

/**
 * 数据变更状态
 * 
 * @author Tony.Tong
 */
public interface IChangeState {
	/**
	 * 获取数据的变更状态.
	 *
	 * @return 数据变更标识符
	 */
	String getRs();

	/**
	 * 设置数据变更状态，该方法一般由Spring框架调用，开发人员不用管理。
	 * 
	 * @param rs 数据变更标识符
	 */
	void setRs(String rs);

	/**
	 * 标识此entity是否是新增的数据.
	 *
	 * @return true - 需要新增，false - 非新增
	 */
	boolean inserted();

	/**
	 * 标识此entity是否是修改的数据.
	 *
	 * @return true - 需要修改，false - 非修改
	 */
	boolean updated();

	/**
	 * 标识此entity是否是删除的数据.
	 *
	 * @return true - 需要删除，false - 非删除
	 */
	boolean deleted();

	/**
	 * 标识此entity是否是未修改过的数据
	 *
	 * @return true - 是原数据，false - 非原数据
	 */
	boolean sourced();
}

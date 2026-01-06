/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

/**
 * 数据记录变更状态的基类
 * 
 * @author Tony.Tong
 */
public abstract class AbstractChangeState implements IChangeState {

	@Override
	public boolean inserted() {
		String state = this.getRs();
		return state != null && state.startsWith("i");
	}

	@Override
	public boolean updated() {
		String state = this.getRs();
		return state != null && state.startsWith("u");
	}

	@Override
	public boolean deleted() {
		String state = this.getRs();
		return state != null && state.startsWith("d");
	}

	@Override
	public boolean sourced() {
		String state = this.getRs();
		return state != null && state.startsWith("s");
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

/**
 *  所有静态实体类的超类
 * 
 * @author Tony.Tong	
 */
public abstract class AbstractStaticEntity extends AbstractChangeState {
	
	private String rs;

	@Override
	public final String getRs() {
		return this.rs;
	}

	@Override
	public final void setRs(String rs) {
		this.rs = rs;
	}

}


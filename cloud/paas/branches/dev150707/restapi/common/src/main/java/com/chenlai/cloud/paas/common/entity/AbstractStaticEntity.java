/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

import java.io.Serializable;

/**
 * 所有静态实体类的超类
 * 
 * @author Tony.Tong
 */
public abstract class AbstractStaticEntity extends AbstractChangeState implements Serializable {

	private static final long serialVersionUID = 1949242965928471869L;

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

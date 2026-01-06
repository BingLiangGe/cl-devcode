/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.datasource;

import java.util.HashMap;

import javax.sql.DataSource;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

import com.chenlai.cloud.paas.common.service.CLServiceHolder;

/**
 * 获取数据源
 * 
 * @author Terry.Zhong
 */
public class DynamicDataSource extends AbstractRoutingDataSource implements ApplicationContextAware {

	private ApplicationContext applicationContext;

	public DynamicDataSource() {
		super();

		setTargetDataSources(new HashMap<Object, Object>());
	}

	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		this.applicationContext = applicationContext;
	}

	@Override
	protected DataSource determineTargetDataSource() {
		String name = CLServiceHolder.getServiceContext().getProductCode();
		return (DataSource) applicationContext.getBean(name);
	}

	@Override
	protected Object determineCurrentLookupKey() {
		return null;
	}
}
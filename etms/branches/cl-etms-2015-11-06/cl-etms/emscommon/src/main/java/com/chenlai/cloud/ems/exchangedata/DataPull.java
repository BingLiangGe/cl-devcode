/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.exchangedata;


/**
 *  读取远程服务器数据类
 * 
 * @auther Bill Xu	
 */
public class DataPull {

	private ITableData itableData;

	public DataPull(String strategyName) {
		super();
		this.itableData = DataPullHelper.strategy.get(strategyName);
	}
	
	public void updateDate(String tenantId){
		itableData.updateData(tenantId);
	}
	
}


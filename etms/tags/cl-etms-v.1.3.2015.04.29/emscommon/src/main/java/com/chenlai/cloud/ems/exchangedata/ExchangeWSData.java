/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.exchangedata;


/**
 * 通过WS读取K8/E3数据接口
 * 
 * @auther Bill Xu
 */
public abstract class ExchangeWSData extends ITableData {

	public abstract String requestWs(String url, String requestStr);
	
	
	
}


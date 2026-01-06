/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.exchangedata;

import java.util.HashMap;
import java.util.Map;

import com.chenlai.cloud.ems.exchangedata.impl.K8ExchangeWSDataImpl;

/**
 *  具体从外部读取数据帮助类
 * 
 * @auther Bill Xu	
 */
public class DataPullHelper {

	public final static String K8 = "k8";
	public static Map<String,ITableData> strategy = new HashMap<String,ITableData>();
	
	static{
		strategy.put(K8, new K8ExchangeWSDataImpl());
	}
}


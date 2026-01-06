/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.exchangedata;

import java.sql.Connection;
import java.util.Properties;

/**
 *  通过连接远程数据库读取K8/E3数据接口
 * 
 * @auther Bill Xu	
 */
public abstract class ExchangeDBData extends ITableData {

	public abstract Connection getConnection(Properties property);

	public abstract void releaseConnection(Connection conn);
}


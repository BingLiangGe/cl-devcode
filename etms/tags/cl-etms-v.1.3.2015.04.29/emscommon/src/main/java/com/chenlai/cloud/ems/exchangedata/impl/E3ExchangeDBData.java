/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.exchangedata.impl;

import java.sql.Connection;
import java.util.List;
import java.util.Properties;

import com.chenlai.cloud.ems.customer.Customer;
import com.chenlai.cloud.ems.dict.Dict;
import com.chenlai.cloud.ems.dict.DictItem;
import com.chenlai.cloud.ems.exchangedata.ExchangeDBData;
import com.chenlai.cloud.ems.site.Site;
import com.chenlai.cloud.ems.user.User;

/**
 *  读取E3数据库
 * 
 * @auther Bill．Xu
 */
public class E3ExchangeDBData extends ExchangeDBData {

	/* (non-Javadoc)
	 * @see com.chenlai.cloud.ems.exchangedata.ExchangeDBData#getConnection(java.util.Properties)
	 */
	@Override
	public Connection getConnection(Properties property) {
		return null;
	}

	/* (non-Javadoc)
	 * @see com.chenlai.cloud.ems.exchangedata.ExchangeDBData#releaseConnection(java.sql.Connection)
	 */
	@Override
	public void releaseConnection(Connection conn) {

	}

	/* (non-Javadoc)
	 * @see com.chenlai.cloud.ems.exchangedata.ITableData#getSiteData(java.lang.String)
	 */
	@Override
	public List<Site> getSiteData(String tenantId) {
		return null;
	}

	/* (non-Javadoc)
	 * @see com.chenlai.cloud.ems.exchangedata.ITableData#getUserData(java.lang.String)
	 */
	@Override
	public List<User> getUserData(String tenantId) {
		return null;
	}

	/* (non-Javadoc)
	 * @see com.chenlai.cloud.ems.exchangedata.ITableData#getCustomerData(java.lang.String)
	 */
	@Override
	public List<Customer> getCustomerData(String tenantId) {
		return null;
	}

	/* (non-Javadoc)
	 * @see com.chenlai.cloud.ems.exchangedata.ITableData#getDictData(java.lang.String)
	 */
	@Override
	public List<Dict> getDictData(String tenantId) {
		return null;
	}

	/* (non-Javadoc)
	 * @see com.chenlai.cloud.ems.exchangedata.ITableData#getDictItemData(java.lang.String)
	 */
	@Override
	public List<DictItem> getDictItemData(String tenantId) {
		return null;
	}

}


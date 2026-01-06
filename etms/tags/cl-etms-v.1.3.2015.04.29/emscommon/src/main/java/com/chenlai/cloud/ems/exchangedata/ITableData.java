/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.exchangedata;

import java.util.List;

import com.chenlai.cloud.ems.customer.Customer;
import com.chenlai.cloud.ems.dict.Dict;
import com.chenlai.cloud.ems.dict.DictItem;
import com.chenlai.cloud.ems.site.Site;
import com.chenlai.cloud.ems.user.User;

/**
 *  根据表名从K8/E3读取数据
 * 
 * @auther Bill Xu	
 */
public abstract class ITableData {
	
	public abstract List<Site> getSiteData(String tenantId);
	public abstract List<User> getUserData(String tenantId);
	public abstract List<Customer> getCustomerData(String tenantId);
	public abstract List<Dict> getDictData(String tenantId);
	public abstract List<DictItem> getDictItemData(String tenantId);
	
	public void updateData(String tenantId){
		this.getSiteData(tenantId);
		this.getDictData(tenantId);
		this.getDictItemData(tenantId);
		this.getUserData(tenantId);
		this.getCustomerData(tenantId);
	}
	

}


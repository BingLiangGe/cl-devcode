/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.customer;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 客户管理mapper
 * 
 * @auther infi.wang
 */
public interface ICustomerDao extends IMybatisDao {
	/**
	 * 
	 * 根据查询条件获取客户列表
	 *
	 * @param customer 查询条件
	 * @return 客户列表
	 */
	public List<Customer> getCustomersByWhere(Customer customer);

	/**
	 * 
	 * 根据租户ID查询客户.
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Customer> getCustomersByTenantId(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 根据codes批量删除数据
	 *
	 * @param codes
	 */
	public void deleteCustomerByCodes(@Param("codes") List<String> codes);

	/**
	 * 
	 * 添加或修改客户数据
	 *
	 * @param customers
	 */
	public void saveOrUpdateCustomer(@Param("customers") List<Customer> customers);

	/**
	 * 
	 * 查询表中是否有数据
	 *
	 * @return
	 */
	public Integer queryByCustomercode();

	/**
	 * 
	 * 获取最后同步时间
	 *
	 * @return
	 */
	public String getCustLastSynTime();

	/**
	 * 
	 * 获取更新的数据
	 *
	 * @param tenantId
	 * @param synTime 同步这个时间后的数据, 为空则查所有的
	 * @return 变更的记录
	 * @author swing.luo
	 */
	public List<Customer> getCustomerUpdateRecords(@Param("tenantId") Integer tenantId, @Param("synTime") Date synTime,
			@Param("siteCode") String siteCode);
}

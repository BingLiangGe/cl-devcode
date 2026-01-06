package com.chenlai.cloud.ems.client.jingguang.txtFile;

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;
import com.chenlai.cloud.ems.transitbill.TransitBill;

/**
 * 京广扫描DAO接口
 * 
 * @author lance.lin
 */
public interface ITransitBillBGDao extends IMybatisDao {

	/**
	 * 
	 * 扫描查询
	 * 
	 * @param <TransitBillBG>
	 *
	 * @param tenantId 租户ID
	 * @return
	 */
	public List<TransitBill> findTransitBill(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 根据租户删除扫描表信息
	 *
	 * @param tenantId 租户ID
	 */
	public void deleteTransitBill(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 批量增加扫描历史记录
	 *
	 * @param transitBills 扫描集合参数
	 */
	public void transitBillHistory(@Param("list") List<TransitBill> transitBills);
}

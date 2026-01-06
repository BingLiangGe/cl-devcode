package com.chenlai.cloud.ems.client.jingguang.txtFile;

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

import java.util.List;

import com.chenlai.cloud.ems.transitbill.TransitBill;

/**
 * 京广扫描表接口服务
 * 
 * @auther lance.lin
 */
public interface ITransitBillBGService {
	/**
	 * 
	 * 扫描查询
	 *
	 * @param tenantId 租户ID
	 * @return
	 */
	public List<TransitBill> findTransitBill(Integer tenantId);

	/**
	 * 
	 * 根据租户ID删除扫描信息
	 *
	 * @param tenantId 租户ID
	 */
	public void deleteTransitBill(Integer tenantId);

	/**
	 * 
	 * 批量增加扫描历史记录
	 *
	 * @param transitBills 扫描集合参数
	 */
	public void transitBillHistory(List<TransitBill> transitBills);
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.transitbill.service;

import java.util.List;

import com.chenlai.cloud.dtms.transitbill.entity.Transitbill;

/**
 * 到件、收件、发件扫描服务接口
 * 
 * @author gavinzhou
 */
public interface ITransitBillService {
	/**
	 * 
	 * 批量添加扫描记录
	 *
	 * @param transitbills
	 * @param tenantId 租户ID
	 */
	public void saveTransitBills(Integer tenantId, List<Transitbill> transitbills);

	/**
	 * 
	 * 查询所有记录
	 * 
	 * @param 租户ID
	 * @return
	 */
	public List<Transitbill> findTransitBills(Integer tenantId);

	/**
	 * 
	 * 根据ID批量删除扫描数据
	 *
	 * @param ids
	 */
	public void delTransitBillByIds(List<Integer> ids);

	/**
	 * 
	 * 往历史表中添加数据
	 *
	 * @param transitbills
	 */
	public void insertTransitBillHistory(List<Transitbill> transitbills);

	/**
	 * 
	 * 同步数据到dms并且更新本地dtms中的数据
	 *
	 */
	public void synDataAndUpLocalData(List<Transitbill> transitbills);

}

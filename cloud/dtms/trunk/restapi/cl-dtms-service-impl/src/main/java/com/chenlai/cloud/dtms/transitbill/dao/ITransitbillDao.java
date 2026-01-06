/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.transitbill.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dtms.IDtmsMarker;
import com.chenlai.cloud.dtms.transitbill.entity.Transitbill;

/**
 * 到件、收件、发件扫描数据访问层
 * 
 * @author gavinzhou
 */
public interface ITransitbillDao extends IDtmsMarker {
	/**
	 * 
	 * 批量保存扫描记录
	 *
	 * @param tenantId 租户ID
	 * @param transitbills 扫描记录
	 */
	public void saveTransitBills(@Param("tenantId") Integer tenantId, @Param("transitbills") List<Transitbill> transitbills);

	/**
	 * 
	 * 查询表中所有记录
	 * 
	 * @param tenantId 租户ID
	 * @return
	 */
	public List<Transitbill> findTransitBills(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 根据ID批量删除扫描数据
	 *
	 * @param ids
	 */
	public void delTransitBillByIds(@Param("ids") List<Integer> ids);

	/**
	 * 
	 * 往历史表中添加数据
	 *
	 * @param transitbills
	 */
	public void insertTransitBillHistory(@Param("transitbills") List<Transitbill> transitbills);
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.signbill.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dtms.IDtmsMarker;
import com.chenlai.cloud.dtms.signbill.entity.PdaSignBill;

/**
 * 
 * 签收扫面数据持久dao接口
 * 
 * @author arvin.yang
 *
 */
public interface ISignbillDao extends IDtmsMarker {
	/**
	 * 
	 * 批量保存扫描记录
	 *
	 * @param tenantId 租户ID
	 * @param Signbills 扫描记录
	 */
	public void saveSignBills(@Param("tenantId") Integer tenantId, @Param("signbills") List<PdaSignBill> signbills);

	/**
	 * 
	 * 查询所有签收扫描记录
	 *
	 * @param tenantId 租户ID
	 */
	public List<PdaSignBill> findSignbills(@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 根据ID批量删除数据
	 *
	 * @param signbillIds
	 */
	public void delSignbillByIds(@Param("signbillIds") List<Integer> signbillIds);

	/**
	 * 
	 * 往history表中插入数据
	 *
	 * @param signbills
	 */
	public void addSignbillHistory(@Param("signbills") List<PdaSignBill> signbills);
}

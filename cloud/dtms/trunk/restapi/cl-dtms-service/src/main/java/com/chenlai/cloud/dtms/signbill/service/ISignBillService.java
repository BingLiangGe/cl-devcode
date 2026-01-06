/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.signbill.service;

import java.util.List;

import com.chenlai.cloud.dtms.signbill.entity.PdaSignBill;

/**
 * 签收扫描数据上传服务接口
 * 
 * @author arvin.yang
 */
public interface ISignBillService {
	/**
	 * 
	 * 批量添加签收数据
	 *
	 * @param Signbills
	 * @param tenantId 租户ID
	 */
	public void saveSignBills(Integer tenantId, List<PdaSignBill> signbills);

	/**
	 * 
	 * 查询所有签收扫描记录
	 *
	 * @param tenantId 租户ID
	 */
	public List<PdaSignBill> findSignbills(Integer tenantId);

	/**
	 * 
	 * 同步数据到dbms库
	 *
	 * @param signbills
	 */
	public void synDataToDms(List<PdaSignBill> signbills);

}

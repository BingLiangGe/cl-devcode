/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.service;

import java.util.List;

import com.chenlai.cloud.tms.pdascan.TtPdaSignScan;
import com.chenlai.cloud.ttms.base.ITTMSBaseService;
import com.chenlai.cloud.ttms.express.entity.SignBill;

/**
 * 签收件扫码
 * 
 * @author swing.luo
 */
public interface ISignBillService extends ITTMSBaseService {

	/**
	 *
	 * 批量保存签收件数据
	 *
	 * @param bills
	 */
	public void saveSignBills(List<SignBill> bills);

	/**
	 * 查询签收订单
	 *
	 * @param status 导出状态 0：未导出，1：导出异常，2： 导出重复
	 * 
	 * @return List<SignBill>
	 * @author gavinzhou
	 */
	public List<SignBill> getSignBillByStatus(int tenantId, int status);

	/**
	 * 
	 * 查询重复签收记录
	 *
	 * @return List<SignBill>
	 */
	public List<SignBill> getRepeatSignBill(int tenantId, int status);

	/**
	 * 查询状态不是status的签收数据
	 * 
	 * @param tenantId 租户id
	 * @param status 状态
	 * @return
	 * @author gavinzhou
	 */
	public List<SignBill> getSignBillNotByStatus(int tenantId, int status);

	/**
	 * 更新签收状态
	 * 
	 * @param tenantId 租户id
	 * @param orderNo 单号
	 * @param status 状态
	 */
	public void updateSignBillStatus(int tenantId, String orderNo, int status);

	/**
	 * 根据id查询数据
	 * 
	 * @param ids
	 * @return
	 */
	public List<TtPdaSignScan> findByIds(int tenantId, List<Integer> ids);

	/**
	 * 批量更新状态
	 * 
	 * @param tenantId 租户id
	 * @param status 状态
	 * @param ids 被修改记录的唯一id集合
	 */
	public void updateSignBillStatusByIds(int tenantId, int status, List<Integer> ids);

	/**
	 * 查找签收扫描记录
	 *
	 * @param signBill 实体类
	 * @return List<SignBill>
	 */
	public List<SignBill> findSignBillScan(SignBill signBill);
}

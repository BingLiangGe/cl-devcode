/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.service;

import java.util.List;

import com.chenlai.cloud.tms.pdascan.TtPdaBillScan;
import com.chenlai.cloud.ttms.base.ITTMSBaseService;
import com.chenlai.cloud.ttms.express.entity.TransitBill;

/**
 * 扫描数据Service
 * 
 * @author swing.luo
 */
public interface ITransitBillService extends ITTMSBaseService {

	/**
	 * 
	 * 批量保存扫描数据
	 *
	 * @param transitBills
	 */
	public void saveTransitBills(List<TransitBill> transitBills);

	/**
	 * 查询扫描记录
	 *
	 * @param status 导入状态
	 * 
	 * @return List<TransitBill>
	 */
	public List<TransitBill> getTransitBillByStatus(int tenantId, int status);

	/**
	 * 查询扫描表重复记录
	 * 
	 * @param tenantId 租户id
	 * @return
	 * @author gavinzhou
	 */
	public List<TransitBill> getRepeatTransitBill(int tenantId, int status);

	/**
	 * 查询状态不是status的扫描记录数据
	 * 
	 * @param tenantId 租户id
	 * @param status 状态
	 * @return
	 * @author gavinzhou
	 */
	public List<TransitBill> getTransitBillNotByStatus(int tenantId, int status);

	/**
	 * 更新扫描表状态
	 * 
	 * @param tenantId 租户id
	 * @param orderNo 单号
	 * @param status 状态
	 * @author gavinzhou
	 */
	public void updateTransitBillStatus(int tenantId, String orderNo, int status);

	/**
	 * 根据id去查询数据
	 * 
	 * @param ids
	 * @return
	 * @author gavinzhou
	 */
	public List<TtPdaBillScan> findByIds(int tenantId, List<Integer> ids);

	/**
	 * 批量修改扫描记录状态
	 * 
	 * @param tenantId 租户id
	 * @param status 状态
	 * @param ids 被修改记录的唯一id集合
	 */
	public void updateTransitBillStatusByIds(int tenantId, int status, List<Integer> ids);

	/**
	 * 查找扫描记录
	 *
	 * @param bill 实体类
	 * @return List<TransitBill>
	 */
	public List<TransitBill> findBillScan(TransitBill bill);
}

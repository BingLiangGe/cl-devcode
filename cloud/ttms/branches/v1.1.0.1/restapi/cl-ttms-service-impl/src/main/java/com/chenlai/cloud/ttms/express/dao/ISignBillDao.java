/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.support.mybatis.IMybatisMarker;
import com.chenlai.cloud.tms.pdascan.TtPdaSignScan;
import com.chenlai.cloud.ttms.express.entity.SignBill;

/**
 * 签收件扫码Dao
 * 
 * @author swing.luo
 */
public interface ISignBillDao extends IMybatisMarker {

	/**
	 *
	 * 批量保存签收件数据
	 *
	 * @param bills
	 */
	public void saveSignBills(@Param("list") List<SignBill> bills);

	/**
	 * 查询签收订单
	 *
	 * @param status 导出状态 0：未导出，1：导出异常，2： 导出重复
	 * 
	 * @return List<SignBill>
	 * @author gavinzhou
	 */
	public List<SignBill> getSignBillByStatus(@Param("tenantId") int tenantId, @Param("status") int status);

	/**
	 * 查找签收扫描记录
	 *
	 * @param signBill 实体类
	 * @return List<SignBill>
	 */
	public List<SignBill> findSignBillScan(SignBill signBill);

	/**
	 * 查询状态不是status的签收订单
	 *
	 * @param status 导出状态 0：未导出，1：导出异常，2： 导出重复
	 * 
	 * @return List<SignBill>
	 * @author gavinzhou
	 */
	public List<SignBill> getSignBillNotByStatus(@Param("tenantId") int tenantId, @Param("status") int status);

	/**
	 * 
	 * 查询重复签收记录
	 *
	 * @return List<SignBill>
	 */
	public List<SignBill> getRepeatSignBill(@Param("tenantId") int tenantId, @Param("status") int status);

	/**
	 * 更新状态
	 * 
	 * @param tenantId 租户id
	 * @param orderNo 单号
	 * @param status 状态
	 */
	public void updateSignBillStatus(@Param("tenantId") int tenantId, @Param("orderNo") String orderNo, @Param("status") int status);

	/**
	 * 根据id获取签收记录集合
	 * 
	 * @param ids
	 * @return
	 */
	public List<TtPdaSignScan> getSignBillListByIds(Map<String, Object> params);

	/**
	 * 根据ids批量修改签收记录状态
	 * 
	 * @param params
	 */
	public void updateSignBillStatusByIds(Map<String, Object> params);
}

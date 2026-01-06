/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.support.mybatis.IMybatisMarker;
import com.chenlai.cloud.tms.pdascan.TtPdaBillScan;
import com.chenlai.cloud.ttms.express.entity.TransitBill;

/**
 * 扫描件Dao
 * 
 * @author swing.luo
 */
public interface ITransitBillDao extends IMybatisMarker {
	/**
	 * 
	 * 批量保存扫描数据
	 *
	 * @param transitBills
	 */
	public void saveTransitBills(@Param("list") List<TransitBill> transitBills);

	/**
	 * 查询扫描记录
	 *
	 * @param status 导入状态
	 * 
	 * @return List<TransitBill>
	 * @author gavinzhou
	 */
	public List<TransitBill> getTransitBillByStatus(@Param("tenantId") int tenantId, @Param("status") int status);

	/**
	 * 查找扫描记录
	 *
	 * @param bill 实体类
	 * @return List<TransitBill>
	 */
	public List<TransitBill> findBillScan(TransitBill bill);

	/**
	 * 查询重复记录
	 * 
	 * @param tenantId
	 * @return
	 * @author gavinzhou
	 */
	public List<TransitBill> getRepeatTransitBill(@Param("tenantId") int tenantId, @Param("status") int status);

	/**
	 * 更新扫描表
	 * 
	 * @param tenantId 租户id
	 * @param orderNo 单号
	 * @param status 状态
	 * @author gavinzhou
	 */
	public void updateTransitBillStatus(@Param("tenantId") int tenantId, @Param("orderNo") String orderNo, @Param("status") int status);

	/**
	 * 查询状态不是status的扫描记录
	 * 
	 * @param tenantId 租户id
	 * @param status 状态
	 * @return
	 * @author gavinzhou
	 */
	public List<TransitBill> getTransitBillNotByStatus(@Param("tenantId") int tenantId, @Param("status") int status);

	/**
	 * 根据id获取扫描表记录集合
	 * 
	 * @param ids
	 * @return
	 */
	public List<TtPdaBillScan> getTransitBillListByIds(Map<String, Object> params);

	/**
	 * 根据ids批量修改扫描记录状态
	 * 
	 * @param params
	 */
	public void updateTransitBillStatusByIds(Map<String, Object> params);
}

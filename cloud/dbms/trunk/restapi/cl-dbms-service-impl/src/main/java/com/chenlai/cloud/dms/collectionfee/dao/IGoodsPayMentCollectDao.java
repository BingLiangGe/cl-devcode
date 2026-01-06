/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.collectionfee.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.accountsheet.entity.BranchPaymentStatistics;
import com.chenlai.cloud.dms.collectionfee.GoodsPaymentCollect;
import com.chenlai.cloud.dms.collectionfee.entity.CustomerGoodsPaymentCollect;
import com.chenlai.cloud.dms.signbill.entity.SignBill;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 货款登记
 *
 * @author vincent.deng
 */
public interface IGoodsPayMentCollectDao extends IDbmsMarker {

	/**
	 * 派车收款登记---运单及货物信息查询
	 *
	 * @param
	 * @param
	 * @return List<IDynamicEntity>
	 */
	List<IDynamicEntity> findSendGoodsPayId(String orderNo, Integer tenantId);

	/**
	 * 派车收款登记---查找订单详情
	 *
	 * @param orderNo 订单编号
	 * @param tenantId 租户ID
	 * @return List<IDynamicEntity>
	 */
	List<IDynamicEntity> findOrderDetail(@Param(value = "orderNo") String orderNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 派车收款登记---更新货款状态
	 *
	 * @param params参数
	 * @param
	 * @return List<IDynamicEntity>
	 */
	void updateGoodsPayment(Map<String, Object> params);

	/**
	 * 派车收款登记---往台账表插入记录
	 *
	 * @param params参数
	 * @param
	 * @return List<IDynamicEntity>
	 */
	void saveGoodspaymentaccount(Map<String, Object> params);

	/**
	 * 
	 * 根据订单编号查询货款信息
	 *
	 * @param orderNo
	 * @param tenantId
	 * @author swing.luo
	 * @return
	 */
	GoodsPaymentCollect queryByOrderNo(@Param(value = "orderNo") String orderNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 
	 * 根据订单编号修改货款
	 *
	 * @param CustomerGoodsPaymentCollect 货款信息
	 * @return
	 */
	void updateCollectAmount(GoodsPaymentCollect model);

	/**
	 * 
	 * 根据订单编号删除货款
	 *
	 * @param CustomerGoodsPaymentCollect 货款信息
	 * @return
	 */
	public void deleteCollectAmount(GoodsPaymentCollect model);

	/**
	 * 更新派件网点
	 * 
	 * @param tenantId 租户
	 * @param dispachBranch 派件网点
	 */
	public void updateGoodspaymentcollect(@Param(value = "tenantId") Integer tenantId, @Param(value = "orderNo") String orderNo,
			@Param(value = "dispachBranch") String dispachBranch);

	/**
	 * 添加货款管理记录
	 * 
	 * @param tenantId 租户
	 * @param dispachBranch 派件网点
	 */
	void insertPayMentCollect(IDynamicEntity entity);

	/**
	 * 更新货款管理记录
	 * 
	 * @param tenantId 租户
	 * @param dispachBranch 派件网点
	 */
	void updatePayMentCollect(IDynamicEntity entity);

	/**
	 * 
	 * 修改对账表中签收状态
	 *
	 * @param tenantId 租户id
	 * @param orderNo 订单编号
	 * @param signStatus 签收状态
	 * @author infi.wang 2015-09-06
	 */
	public void updateSignStatus(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo, @Param("signStatus") Integer signStatus);

	/**
	 * 中心收款---查找
	 *
	 * @param param 参数
	 * @param
	 * @return List<GoodsPaymentCollect>
	 */
	public List<GoodsPaymentCollect> findCenterPayment(Map<String, Object> param);

	/**
	 * 保存订单表批量更新账单记录
	 *
	 * @param goodspaymentcollect
	 */
	public void insertPayMentCollectByOrders(@Param("goodspayments") List<CustomerGoodsPaymentCollect> goodspayments);

	/**
	 * 
	 * 更新派件员
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月18日-下午4:21:16
	 * @param tenantId 租户ID
	 * @param orderNo 订单号
	 * @param dispatcher 派件员
	 * @return void
	 * @exception
	 */
	public void updateDispatcher(@Param(value = "tenantId") Integer tenantId, @Param(value = "orderNo") String orderNo,
			@Param(value = "dispatcher") String dispatcher);

	/**
	 * 
	 * 批量更新货款数据状态
	 *
	 * @author infi.wang 2015-09-22
	 * @param tenantId 租户id
	 * @param signBillList 签收实体集合
	 * @param signStatus 签收状态
	 */
	public void batchUpdateSignStatus(@Param("tenantId") Integer tenantId, @Param("signBillList") List<SignBill> signBillList,
			@Param("signStatus") Integer signStatus);

	/**
	 * 
	 * 网点货款统计
	 *
	 * @param branchPaymentStatistics 实体对象参数
	 * @return
	 */
	public List<BranchPaymentStatistics> findBranchPaymentStatistics(BranchPaymentStatistics branchPaymentStatistics);
}

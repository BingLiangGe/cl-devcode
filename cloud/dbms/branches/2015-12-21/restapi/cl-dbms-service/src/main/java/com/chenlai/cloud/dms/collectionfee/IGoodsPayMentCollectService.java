/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.collectionfee;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.dms.accountsheet.entity.BranchPaymentStatistics;
import com.chenlai.cloud.dms.collectionfee.entity.CustomerGoodsPaymentCollect;
import com.chenlai.cloud.dms.signbill.entity.SignBill;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 *
 *
 * @author vincent.deng
 */
public interface IGoodsPayMentCollectService {

	/**
	 * 网点收款登记---查询此订单是否已做收款登记
	 *
	 * @param orderNo 订单编号
	 * @param tenantId 租户ID
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findSendGoodsPayId(String orderNo, Integer tenantId);

	/**
	 * 网点收款登记---查找订单详情
	 *
	 * @param orderNo 订单编号
	 * @param tenantId 租户ID
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrderDetail(String orderNo, Integer tenantId);

	/**
	 * 网点收款登记---更新收款状态
	 *
	 * @param paramslist 参数集合
	 * @return boolean
	 */
	public boolean updateGoodsPayment(List<Map<String, Object>> paramslist);

	/**
	 * 
	 * 根据订单编号查询货款信息
	 *
	 * @param orderNo
	 * @param tenantId
	 * @author swing.luo
	 * @return
	 */
	public GoodsPaymentCollect queryByOrderNo(String orderNo, Integer tenantId);

	/**
	 * 
	 * 根据订单编号修改货款
	 *
	 * @param CustomerGoodsPaymentCollect 货款信息
	 * @return
	 */
	public void updateCollectAmount(GoodsPaymentCollect model);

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
	public void updateGoodspaymentcollect(Integer tenantId, String OrderNo, String dispachBranch);

	/**
	 * 
	 * 修改对账表中签收状态
	 *
	 * @param tenantId 租户id
	 * @param orderNo 订单编号
	 * @param signStatus 签收状态
	 * @author infi.wang 2015-09-06
	 */
	public void updateSignStatus(Integer tenantId, String orderNo, Integer signStatus);

	/**
	 * 
	 * 查询中心收款统计信息
	 *
	 * @param param
	 * @return
	 */
	public List<IDynamicEntity> getGoodsPaymentStatistics(Map<String, Object> param);

	/**
	 * 导入订单时,批量更新账单记录
	 */
	public void insertPayMentCollectByOrders(List<CustomerGoodsPaymentCollect> goodspayments);

	/**
	 * 
	 * 更新派件员
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月18日-下午4:19:25
	 * @param tenantId 租户ID
	 * @param orderNo 订单编码
	 * @param dispatcher 派件员ID
	 * @return void
	 * @exception
	 */
	public void updateDispatcher(Integer tenantId, String orderNo, String dispatcher);

	/**
	 * 
	 * 批量更新货款数据状态
	 *
	 * @author infi.wang 2015-09-22
	 * @param tenantId 租户id
	 * @param signBillList 签收实体集合
	 * @param signStatus 签收状态
	 */
	public void batchUpdateSignStatus(Integer tenantId, List<SignBill> signBillList, Integer signStatus);

	/**
	 * 
	 * 网点货款统计
	 *
	 * @param branchPaymentStatistics 实体对象参数
	 * @return
	 */
	public List<BranchPaymentStatistics> findBranchPaymentStatistics(BranchPaymentStatistics branchPaymentStatistics);

	/**
	 * 添加货款管理记录
	 * 
	 * @param entity 货款对象
	 */
	public void insertPayMentCollect(IDynamicEntity entity);
}

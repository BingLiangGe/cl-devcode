/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.service;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.dms.order.entity.CustomerPaymentStatistics;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.entity.OrderCondition;
import com.chenlai.cloud.dms.order.entity.OrderStatistics;
import com.chenlai.cloud.dms.order.entity.SignRateStatistics;
import com.chenlai.cloud.dms.signbill.entity.SignBill;
import com.chenlai.cloud.dms.waybill.entity.Waybill;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 订单Service接口
 *
 * @author lance.lin
 */
public interface IOrderService {
	/**
	 * 
	 * 查询订单编号列表
	 *
	 * @param tenantId 租户id
	 * @param orderNos 指定的订单编号作为查询条件
	 * @param unsigned 未签收
	 * @author infi.wang
	 * @return 订单编号列表
	 */
	public List<String> findOrderNos(Integer tenantId, List<String> orderNos, String unsigned);

	/**
	 * 
	 * 查询回单编号列表
	 *
	 * @param tenantId 租户id
	 * @param backBillNos 指定的回单编号作为查询条件
	 * @author swing.luo
	 * @return 回单编号列表
	 */
	public List<String> findBackBillNos(Integer tenantId, List<String> backBillNos);

	/**
	 * 
	 * 获取未分拣订单
	 *
	 * @param tenantId
	 * @return
	 */
	public List<Order> findUnsortOrder(Integer tenantId);

	/**
	 * 
	 * 订单查询
	 *
	 * @param order 对象参数传入
	 * @return
	 */
	public List<Order> findOrder(Order order);

	/**
	 * 根据租户ID、订单编号更新订单状态
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 订单编号
	 * @param state订单状态
	 */
	public void updateByOrderNo(Integer tenantId, String orderNo, Integer state);

	/**
	 * 
	 * @param tenantId 租户id
	 * @param orderNo 订单编号
	 * @param branchCode 派件网点
	 * @param desCode 目的地编码
	 */
	public void updateByBranch(Integer tenantId, String orderNo, String branchCode, String desCode);

	/**
	 * 
	 * 更新订单分拣状态
	 *
	 * @param order
	 */
	public void updateSortStatus(Order order);

	/**
	 * 
	 * 保存订单
	 * 
	 * @param list
	 * @return boolean
	 */
	public boolean orderSave(List<? extends IDynamicEntity> list);

	/**
	 * 
	 * 查找订单
	 * 
	 * @param param 条件参数
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrder(Map<String, Object> param);

	/**
	 * 
	 * 根据条件查询分拣的订单列表
	 *
	 * @param condition
	 * @return
	 */
	public List<Order> findOrderList(OrderCondition condition);

	/**
	 * 
	 * 根据条件查询分拣的订单列表
	 *
	 * @param condition
	 * @return
	 */
	public List<Order> findSortList(OrderCondition condition);

	/**
	 * 
	 * 根据条件查询分拣的订单统计信息
	 *
	 * @return
	 */
	public OrderStatistics findSortStatistics(OrderCondition condition);

	/**
	 * 
	 * 批量修改订单分拣网点编号
	 *
	 * @param orderList
	 */
	public void updateSortBranch(List<Order> orderList, Integer sortOperator);

	/**
	 * 
	 * 重新分拣
	 *
	 * @param orderList
	 * @param sortOperator
	 * @return
	 */
	public void resortBranch(List<Order> orderList, Integer sortOperator);

	/**
	 * 
	 * 系统分拣订单编号
	 *
	 * @param order
	 */
	public void systemSortOrder(Order order);

	/**
	 * 
	 * 批量新增订单信息 (导入用)
	 *
	 * @param orders
	 */
	public void saveOrders(List<Order> orders);

	/**
	 * 根据租户ID、订单编号判断主键是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param orderCode 订单编号
	 */
	public boolean findOrderCount(Integer tenantId, String orderNo);

	/**
	 * 
	 * 修改订单结算信息 订单集合
	 * 
	 * @param orders
	 */
	public void updateOrderSettlementList(List<Order> orders);

	/**
	 * 
	 * 修改订单客户货款信息
	 *
	 * @param orders
	 */
	public void updatePaymentGoodsList(List<Order> orders);

	/**
	 * 根据租户ID、订单号查找订单详细
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 订单编号
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrderDetailById(Map<String, Object> param);

	/**
	 * 客户费用统计查询
	 *
	 * @param customerPaymentStatistics
	 * @return
	 */
	public List<CustomerPaymentStatistics> findCustomerPaymentStatistics(CustomerPaymentStatistics customerPaymentStatistics);

	/**
	 * 
	 * 查询订单明细公共接口
	 *
	 * @param tenantId 租户编号
	 * @param orderNos 指定的订单编号列表
	 * @param receiverCustomerId 收件客户
	 * @param orderStartTime 订单开始时间（查询条件）
	 * @param orderEndTime 订单结束时间（查询条件）
	 * @param senderCustomerId 寄件客户
	 * @param state 状态值
	 * @param states 状态数组（多个状态作为查询条件）
	 * @param createBranchCode 创建网点
	 * @param payMethod 支付方式
	 * @param signState 签收状态，SIGNED：已签收；UNSIGNED：未签收
	 * @param notPaymentGoods 表示没有货款，或者货款为空
	 * @author infi.wang 2015-08-26
	 * @return 订单数据列表
	 */
	public List<Order> findOrderDetailInfo(Integer tenantId, List<String> orderNos, Integer receiverCustomerId, Date orderStartTime,
			Date orderEndTime, Integer senderCustomerId, Integer state, List<Integer> states, String createBranchCode, Integer payMethod,
			String signState, String dispatchBranch, Boolean notPaymentGoods);

	/**
	 * 
	 * 批量更新订单状态
	 *
	 * @param tenantId 租户id
	 * @param state 订单状态
	 * @param signBillList 签收实体集合
	 * @author infi.wang 2015-09-01
	 */
	public void batchUpdateState(Integer tenantId, Integer state, List<SignBill> signBillList);

	/**
	 * 签收率统计
	 *
	 * @param signRateStatistics 签收率统计对象
	 * @return List<SignRateStatistics>
	 */
	public List<SignRateStatistics> findSignRateStatistics(SignRateStatistics signRateStatistics);

	/**
	 * 
	 * 根据订单号查询
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 订单号
	 * @return
	 */
	public Order findOrderByOrderNo(Integer tenantId, String orderNo);

	/**
	 * 查找保价金额 费率
	 *
	 * @param tenantId 租户ID
	 * @param settlementCenter 所属财务中心
	 * @param feename 保费名称
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> queryFee(Integer tenantId, String settlementCenter, String feeCode);

	/**
	 * 根据租户ID与运单号对TroubleCount进行减1
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 运单号
	 * @throws SQLException
	 */
	public void updateTroubleCountReduce(Integer tenantId, String orderNo) throws Exception;

	/**
	 * 根据租户ID与运单号对TroubleCount进行加1
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 运单号
	 * @throws SQLException
	 */
	public void updateTroubleCountAdd(Integer tenantId, String orderNo) throws Exception;

	/**
	 * 根据租户ID与运单号将troublecount更新为0
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 运单号
	 * @throws SQLException
	 */
	public void updateTroubleCountZero(Integer tenantId, String orderNo, Integer troubleCount);

	/**
	 * 根据订单号判断订单是否存在
	 *
	 * @param param 参数
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrderNo(Map<String, Object> param);

	/**
	 * 根据回单号判断回单号是否存在
	 *
	 * @param param 参数
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrderBackBillNo(Map<String, Object> param);

	/**
	 * 取消订单
	 *
	 * @param param 参数
	 * @return List<IDynamicEntity>
	 */
	public boolean updateOrder(IDynamicEntity map);

	/**
	 * 保存订单费用
	 *
	 * @param map 参数
	 * @return boolean
	 */
	public boolean saveOrderFee(List<Map<String, Object>> map);

	/**
	 * 
	 * 根据orderNo更新订单状态、签收人、派件网点
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年10月8日-上午9:49:46
	 * @param order 参数对象
	 * @return void
	 * @exception
	 */
	public void updateOrder(Order order);

	/**
	 * 取消订单同时删除货款登记表相应登记数据 hardy.cui 2015-9-30
	 * 
	 * @param tenantId 租户id
	 * @param orderNo 订单编号
	 * @return
	 */
	public boolean deleteGoodsPayMentCollect(Integer tenantId, String orderNo);

	/**
	 * 网点收款时同步修改订单派件网点编号 hardy.cui 2015-10-10
	 * 
	 * @param tenantId 租户id
	 * @param branchCode 当前网点编号
	 * @param orderNos 订单编号集合
	 */
	public void updateDispatchBranch(Integer tenantId, String branchCode, List<String> orderNos);

	/**
	 * 将订单对象转换成运单对象 steven.wang 2015.12.22
	 */
	public List<Waybill> transformOrderEntityToWayBillEntity(Integer tenantId, String creatorcode, String branchCode, String center,
			List<? extends IDynamicEntity> list);

}

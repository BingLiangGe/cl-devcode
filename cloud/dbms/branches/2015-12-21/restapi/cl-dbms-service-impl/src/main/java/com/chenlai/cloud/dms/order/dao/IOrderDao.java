/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.dao;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.expresstrack.entity.OrderState;
import com.chenlai.cloud.dms.order.entity.CustomerPaymentStatistics;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.entity.OrderCondition;
import com.chenlai.cloud.dms.order.entity.OrderStatistics;
import com.chenlai.cloud.dms.order.entity.SignRateStatistics;
import com.chenlai.cloud.dms.signbill.entity.SignBill;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 订单Dao
 *
 * @auther lance.lin
 */
public interface IOrderDao extends IDbmsMarker {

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
	public void updateByOrderNo(@Param(value = "tenantId") Integer tenantId, @Param(value = "orderNo") String orderNo,
			@Param(value = "state") Integer state);

	/**
	 * 
	 * 根据条件查询分拣的订单列表 保存订单信息(订单导入用)
	 * 
	 * @param condition
	 * @return
	 */
	public List<Order> findOrderList(OrderCondition condition);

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
	public List<String> findOrderNos(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos, @Param("unsigned") String unsigned);

	/**
	 * 
	 * 查询回单编号列表
	 *
	 * @param tenantId 租户id
	 * @param backBillNos 指定的回单编号作为查询条件
	 * @author swing.luo
	 * @return 回单编号列表
	 */
	public List<String> findBackBillNos(@Param("tenantId") Integer tenantId, @Param("backBillNos") List<String> backBillNos);

	/**
	 * 
	 * 根据订单编号查询分拣的订单列表
	 *
	 * @param condition
	 * @return
	 */
	public List<Order> findSortByOrderNos(@Param("tenantId") Integer tenantId, @Param("orderNos") String[] orderNos);

	/**
	 * 
	 * 获取未分拣
	 *
	 * @param tenantId
	 * @param sortStatus
	 * @return
	 */
	public List<Order> findUnsortOrder(@Param("tenantId") Integer tenantId, @Param("sortStatus") Integer sortStatus);

	/**
	 * 
	 * 更新订单分拣状态
	 *
	 * @param order
	 */
	public void updateSortStatus(Order order);

	/**
	 * 
	 *
	 * @param list 参数列表
	 */
	public void orderSave(IDynamicEntity entity);

	/**
	 * 
	 * 查找订单
	 * 
	 * @param param 参数列表
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrders(Map<String, Object> param);

	/**
	 * 
	 * 根据条件查询分拣的订单列表 保存订单信息(订单导入用)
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
	 * 新增订单信息(订单导入用)
	 *
	 * @param order
	 */
	public void insert(Order order);

	/**
	 * 批量新增新增订单信息(订单导入用)
	 *
	 * 
	 * @param Order
	 */
	public void saveOrders(@Param("orders") List<Order> orders);

	/**
	 * 根据租户ID、订单编号判断主键是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param orderCode 订单编号
	 */
	public Integer findOrderCount(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo);

	/**
	 * 
	 * 修改订单客户货款信息
	 *
	 * @param order
	 */
	public void updatePaymentGoods(Order order);

	/**
	 * 
	 * 修改分拣网点，运费结算，客户货款 此方法供Swing使用
	 *
	 * @param order
	 */
	public void updateOrderInfo(Order order);

	/**
	 * 根据租户ID、订单号查找订单详细
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 订单编号
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrderDetailById(Map<String, Object> param);

	/**
	 * 
	 * 更新订单
	 *
	 * @param list 参数列表
	 */
	public void orderUpdate(IDynamicEntity entity);

	/**
	 * 
	 * 修改订单客户运费结算信息
	 * 
	 * @param order
	 */
	public void updateOrderSettlement(Order order);

	/**
	 * 客户货款统计查询
	 *
	 * @param customerPaymentStatistics 客户货款统查询对象
	 * @return List<CustomerPaymentStatistics>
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
	 * @param states 状态数组（多个状态）
	 * @param createBranchCode 创建网点
	 * @param payMethod 支付方式
	 * @param notPaymentGoods 表示没有货款，货款为空
	 * @param signState 签收状态，SIGNED：已签收；UNSIGNED：未签收
	 * @author infi.wang 2015-08-26
	 * @return 订单数据列表
	 */
	public List<Order> findOrderDetailInfo(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos,
			@Param("receiverCustomerId") Integer receiverCustomerId, @Param("orderStartTime") Date orderStartTime,
			@Param("orderEndTime") Date orderEndTime, @Param("senderCustomerId") Integer senderCustomerId, @Param("state") Integer state,
			@Param("states") List<Integer> states, @Param("createBranchCode") String createBranchCode, @Param("payMethod") Integer payMethod,
			@Param("signState") String signStatem, @Param("dispatchBranch") String dispatchBranch, @Param("notPaymentGoods") Boolean notPaymentGoods);

	/**
	 * 
	 * 批量更新订单状态
	 *
	 * @param tenantId 租户id
	 * @param state 订单状态
	 * @param signBillList 签收实体集合
	 * @author infi.wang 2015-09-01
	 */
	public void batchUpdateState(@Param("tenantId") Integer tenantId, @Param("state") Integer state,
			@Param("signBillList") List<SignBill> signBillList);

	/**
	 * 
	 * @param tenantId 租户ID
	 * @param orderNo 订单编号
	 * @param branchCode 派件网点
	 * @param desCode
	 */
	public void updataByBranch(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo, @Param("branchCode") String branchCode,
			@Param("desCode") String desCode);

	/**
	 * 
	 * 根据订单号查询
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 订单号
	 * @return
	 */
	public List<Order> findOrderByOrderNo(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo);

	/**
	 * 签收率统计查询
	 *
	 * @param signRateStatistics 签收率统计查询对象
	 * @return List<SignRateStatistics>
	 */
	public List<SignRateStatistics> findSignRateStatistics(SignRateStatistics signRateStatistics);

	/**
	 * 费率 查询
	 *
	 * @param tenantId 租户ID
	 * @param settlementCenter 财务中心
	 * @param feename 保价名称
	 * @return List<SignRateStatistics>
	 */
	public List<IDynamicEntity> queryFee(@Param("tenantId") Integer tenantId, @Param("settlementCenter") String settlementCenter,
			@Param("feeCode") String feeCode);

	/**
	 * 根据租户ID与运单号对TroubleCount进行减1
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 订单号
	 * @throws SQLException
	 */
	public void updateTroubleCountReduce(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo) throws SQLException;

	/**
	 * 根据租户ID与运单号对TroubleCount进行加1
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 订单号
	 * @throws SQLException
	 */
	public void updateTroubleCountAdd(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo) throws SQLException;

	/**
	 * 根据租户ID与运单号将troublecount更新为0
	 *
	 * @param tenantId 租户ID
	 * @param orderNo 订单号
	 * @throws SQLException
	 */
	public void updateTroubleCountZero(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo,
			@Param("troubleCount") Integer troubleCount);

	/**
	 * 根据订单号判断订单是否存在
	 *
	 * @param param 参数
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrderNo(Map<String, Object> param);

	/**
	 * 根据订单号判断订单是否存在
	 *
	 * @param param 参数
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findOrderBackBillNo(Map<String, Object> param);

	/**
	 * 取消订单
	 *
	 * @param map
	 * @return List<IDynamicEntity>
	 */
	public void updateOrderstauts(IDynamicEntity map);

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
	 * 
	 * 查询网点货量,货款统计订单明细公共接口
	 *
	 * @param tenantId 租户编号
	 * @param orderNos 指定的订单编号列表
	 * @param receiverCustomerId 收件客户
	 * @param orderStartTime 订单开始时间（查询条件）
	 * @param orderEndTime 订单结束时间（查询条件）
	 * @param senderCustomerId 寄件客户
	 * @param state 状态值
	 * @param states 状态数组（多个状态）
	 * @param createBranchCode 创建网点
	 * @param payMethod 支付方式
	 * @param notPaymentGoods 表示没有货款，货款为空
	 * @param signState 签收状态，SIGNED：已签收；UNSIGNED：未签收
	 * @author infi.wang 2015-08-26
	 * @return 订单数据列表
	 */
	public List<Order> findBranchOrderDetailInfo(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos,
			@Param("receiverCustomerId") Integer receiverCustomerId, @Param("orderStartTime") Date orderStartTime,
			@Param("orderEndTime") Date orderEndTime, @Param("senderCustomerId") Integer senderCustomerId, @Param("state") Integer state,
			@Param("states") List<Integer> states, @Param("createBranchCode") String createBranchCode, @Param("payMethod") Integer payMethod,
			@Param("signState") String signStatem, @Param("dispatchBranch") String dispatchBranch, @Param("notPaymentGoods") Boolean notPaymentGoods);

	/**
	 * 取消订单同时删除货款登记表相应登记数据 2015-9-30 hardy.cui
	 * 
	 * @param tenantId 租户id
	 * @param orderNo 订单编号
	 * @return
	 */
	public boolean deleteGoodsPayMentCollect(@Param("tenantId") Integer tenantId, @Param("orderNo") String orderNo);

	/**
	 * 网点收款时同步修改订单派件网点编号 hardy.cui 2015-10-10
	 * 
	 * @param tenantId 租户id
	 * @param branchCode 当前网点编号
	 * @param orderNos 订单编号集合
	 */
	public void updateDispatchBranch(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode,
			@Param("orderNos") List<String> orderNos);

	/**
	 * 根据订单号查询订单信息 nice 2015-11-16
	 * 
	 * @param tenantId 租户id
	 * @param orderNos 订单编号集合
	 */
	public List<Order> findByOrderNos(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos);

	/**
	 * 根据订单号查询订单状态信息 nice 2015-11-16
	 * 
	 * @param tenantId 租户id
	 * @param orderNos 订单编号集合
	 */
	public List<OrderState> findStateOrderByOrderNos(@Param("tenantId") Integer tenantId, @Param("orderNos") List<String> orderNos);

}

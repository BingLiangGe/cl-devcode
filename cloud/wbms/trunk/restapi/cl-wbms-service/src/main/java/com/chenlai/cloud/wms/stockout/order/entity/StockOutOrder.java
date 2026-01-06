/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.order.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;

/**
 * 出货订单
 * 
 * @author swing.luo
 */
public class StockOutOrder extends AbstractStaticEntity {

	private Integer orderId;

	private Integer tenantId;

	private String orderCode;

	private String branchCode;

	private Integer customerId;

	private Integer receiverId;

	private String receiverName;

	private String receiveTime;

	private java.util.Date orderDate;

	private Integer operatorId;

	private java.util.Date operateTime;

	private String sendAddress;

	private String contactor;

	private String contactorPhone;

	private Integer totalQuantity;

	private Double totalVolume;

	private Integer state;

	private String remark;

	private List<OrderGoods> goods;

	private List<String> orderCodes;

	private Date startTime;

	private Date endTime;

	private String receiverText;

	private Integer[] multiStates;

	// 拣货单编号，多个以逗号分隔
	private String pickListCodes;

	/**
	 * 
	 * 货物拣货单号 拣货单编号，多个以逗号分隔
	 *
	 * @return
	 */
	public String getPickListCodes() {
		return pickListCodes;
	}

	/**
	 * 设置 货物拣货单号 拣货单编号，多个以逗号分隔
	 *
	 * @param pickListCodes
	 */
	public void setPickListCodes(String pickListCodes) {
		this.pickListCodes = pickListCodes;
	}

	/**
	 * 获取订单号集合
	 *
	 * @return orderCodes 订单号集合
	 */
	public List<String> getOrderCodes() {
		return orderCodes;
	}

	/**
	 * 设置订单号集合
	 * 
	 * @param orderCodes 订单号集合
	 */
	public void setOrderCodes(List<String> orderCodes) {
		this.orderCodes = orderCodes;
	}

	/**
	 * 获取订单时间上区间
	 *
	 * @return startTime 订单时间上区间
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置订单时间上区间
	 * 
	 * @param startTime 订单时间上区间
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取订单时间下区间
	 *
	 * @return endTime 订单时间下区间
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 设置订单时间下区间
	 * 
	 * @param endTime 订单时间下区间
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	/**
	 * 获取订单id
	 *
	 * @return orderId 订单id
	 */
	public Integer getOrderId() {
		return orderId;
	}

	/**
	 * 
	 * 获取订单商品明细
	 *
	 * @return 商品明细
	 */
	public List<OrderGoods> getGoods() {
		return goods;
	}

	/**
	 * 
	 * 设置商品明细
	 *
	 * @param goods
	 */
	public void setGoods(List<OrderGoods> goods) {
		this.goods = goods;
	}

	/**
	 * 设置订单id
	 *
	 * @param orderId 订单id
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取订单编号
	 *
	 * @return orderCode 订单编号
	 */
	public String getOrderCode() {
		return orderCode;
	}

	/**
	 * 设置订单编号
	 *
	 * @param orderCode 订单编号
	 */
	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	/**
	 * 获取所属仓库
	 *
	 * @return branchCode 所属仓库
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置所属仓库
	 *
	 * @param branchCode 所属仓库
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取客户id
	 *
	 * @return customerId 客户id
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置客户id
	 *
	 * @param customerId 客户id
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取收货客户id
	 *
	 * @return receiverId 收货客户id
	 */
	public Integer getReceiverId() {
		return receiverId;
	}

	/**
	 * 设置收货客户id
	 *
	 * @param receiverId 收货客户id
	 */
	public void setReceiverId(Integer receiverId) {
		this.receiverId = receiverId;
	}

	/**
	 * 获取收货客户名称
	 *
	 * @return receiverName 收货客户名称
	 */
	public String getReceiverName() {
		return receiverName;
	}

	/**
	 * 设置收货客户名称
	 *
	 * @param receiverName 收货客户名称
	 */
	public void setReceiverName(String receiverName) {
		this.receiverName = receiverName;
	}

	/**
	 * 获取订单日期
	 *
	 * @return orderDate 订单日期
	 */
	public java.util.Date getOrderDate() {
		return orderDate;
	}

	/**
	 * 设置订单日期
	 *
	 * @param orderDate 订单日期
	 */
	public void setOrderDate(java.util.Date orderDate) {
		this.orderDate = orderDate;
	}

	/**
	 * 获取操作员
	 *
	 * @return operator 操作员
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 设置操作员
	 *
	 * @param operator 操作员
	 */
	public void setOperatorId(Integer operatorId) {
		this.operatorId = operatorId;
	}

	/**
	 * 获取操作时间
	 *
	 * @return operateDate 操作时间
	 */
	public java.util.Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置操作时间
	 *
	 * @param operateDate 操作时间
	 */
	public void setOperateTime(java.util.Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 获取送货地址
	 *
	 * @return sendAddress 送货地址
	 */
	public String getSendAddress() {
		return sendAddress;
	}

	/**
	 * 设置送货地址
	 *
	 * @param sendAddress 送货地址
	 */
	public void setSendAddress(String sendAddress) {
		this.sendAddress = sendAddress;
	}

	/**
	 * 获取联系人
	 *
	 * @return contactor 联系人
	 */
	public String getContactor() {
		return contactor;
	}

	/**
	 * 设置联系人
	 *
	 * @param contactor 联系人
	 */
	public void setContactor(String contactor) {
		this.contactor = contactor;
	}

	/**
	 * 获取联系电话
	 *
	 * @return contactorPhone 联系电话
	 */
	public String getContactorPhone() {
		return contactorPhone;
	}

	/**
	 * 设置联系电话
	 *
	 * @param contactorPhone 联系电话
	 */
	public void setContactorPhone(String contactorPhone) {
		this.contactorPhone = contactorPhone;
	}

	/**
	 * 获取备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置备注
	 *
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 
	 * 获取 接收 客户名称
	 *
	 * @return
	 */
	public String getReceiverText() {
		return receiverText;
	}

	/**
	 * 
	 * 设置 接收客户名称
	 *
	 * @param receiverText
	 */
	public void setReceiverText(String receiverText) {
		this.receiverText = receiverText;
	}

	/**
	 * 获取总件数
	 *
	 * @return totalQuantity 总件数
	 */
	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	/**
	 * 设置总件数
	 * 
	 * @param totalQuantity 总件数
	 */
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 获取总体积
	 *
	 * @return totalVolume 总体积
	 */
	public Double getTotalVolume() {
		return totalVolume;
	}

	/**
	 * 设置总体积
	 * 
	 * @param totalVolume 总体积
	 */
	public void setTotalVolume(Double totalVolume) {
		this.totalVolume = totalVolume;
	}

	/**
	 * 获取 可选值：1-已拣货, 2-已确认, 3-已出库, 4-已发货
	 *
	 * @return state 可选值：1-已拣货, 2-已确认, 3-已出库, 4-已发货
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置 可选值：1-已拣货, 2-已确认, 3-已出库, 4-已发货
	 *
	 * @param state 可选值：1-已拣货, 2-已确认, 3-已出库, 4-已发货
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 
	 * 获取 状态集合 查询条件
	 *
	 * @return
	 */
	public Integer[] getMultiStates() {
		return multiStates;
	}

	/**
	 * 
	 * 设置 多个状态
	 *
	 * @param multiStates
	 */
	public void setMultiStates(Integer[] multiStates) {
		this.multiStates = multiStates;
	}

	/**
	 * 
	 * 商品状态枚举值
	 * 
	 * @author swing.luo
	 */
	public enum OutOrderState {

		/**
		 * 制单
		 */
		DOWN_BILL(1, "制单"),

		/**
		 * 确认
		 */
		CONFIRM(2, "确认"),

		/**
		 * 拣货中
		 */
		IN_PICK(3, "拣货中"),

		/**
		 * 已拣货
		 */
		PICK_FINISH(4, "已拣货"),

		/**
		 * 出库
		 */
		OUT_STOCK(5, "出库"),

		/**
		 * 已取消
		 */
		OUT_CANCELLED(6, "已取消");

		private int value;

		private String name;

		private OutOrderState(int value, String name) {
			this.value = value;
			this.name = name;
		}

		public int getValue() {
			return value;
		}

		public String getName() {
			return name;
		}
	}

	public String getReceiveTime() {
		return receiveTime;
	}

	public void setReceiveTime(String receiveTime) {
		this.receiveTime = receiveTime;
	}

}

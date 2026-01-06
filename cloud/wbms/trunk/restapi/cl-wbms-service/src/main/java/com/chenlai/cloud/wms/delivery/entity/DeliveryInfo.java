/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.delivery.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;

/**
 * 送货信息交互实体类
 * 
 * @author Fly.Wen
 */
public class DeliveryInfo extends AbstractStaticEntity {

	private Integer sendOrderId; // 送货单号ID

	private String sendOrderCode;

	private List<String> sendOrderCodes;

	private Integer orderId; // 订单ID

	private Integer tenantId; // 租户ID

	private String orderCode; // 订单编号

	private String branchCode; // 所属仓库(网点)

	private Double sendFee; // 送货费用

	private String sendCompany; // 送货公司

	private String sendCompanyOrderId; // 送货公司单号

	private Integer customerId; // 委托客户ID

	private Integer receiverId; // 收货客户ID

	private String receiverName; // 收货客户名称

	private String sendAddress; // 送货地址

	private Integer operatorId;

	private Date operateTime; // 送货时间

	private String contactor; // 联系人

	private String contactorPhone; // 联系电话

	private Integer totalQuantity; // 总件数

	private Double totalVolume; // 总体积(cm3)

	private Integer state;

	private Date orderDate;

	private Date queryTimeStart; // 送货起始时间(查询条件用)

	private Date queryTimeEnd; // 送货截止时间(查询条件用)

	private List<OrderGoods> goods; // 送货订单中商品信息集合

	private String receiverCompany;

	private String senderName;

	private String senderTel;

	private String remark;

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
	 * 获取操作时间
	 *
	 * @return operateTime 操作时间
	 */
	public java.util.Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置操作时间
	 *
	 * @param operateTime 操作时间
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
	 * 
	 * 获取 物品总件数
	 *
	 * @return
	 */
	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	/**
	 * 
	 * 设置 物品总件数
	 *
	 * @param totalquantity
	 */
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 
	 * 获取 物品总体积
	 *
	 * @return
	 */
	public Double getTotalVolume() {
		return totalVolume;
	}

	/**
	 * 
	 * 设置 物品总体积
	 *
	 * @param totalVolume
	 */
	public void setTotalVolume(Double totalVolume) {
		this.totalVolume = totalVolume;
	}

	/**
	 * 
	 * 获取 送货起始时间
	 *
	 * @return
	 */
	public Date getQueryTimeStart() {
		return queryTimeStart;
	}

	/**
	 * 
	 * 设置 送货起始时间
	 *
	 * @param queryTimeStart
	 */
	public void setQueryTimeStart(Date queryTimeStart) {
		this.queryTimeStart = queryTimeStart;
	}

	/**
	 * 
	 * 获取 送货截止时间
	 *
	 * @return
	 */
	public Date getQueryTimeEnd() {
		return queryTimeEnd;
	}

	/**
	 * 
	 * 设置 送货截止时间
	 *
	 * @param queryTimeEnd
	 */
	public void setQueryTimeEnd(Date queryTimeEnd) {
		this.queryTimeEnd = queryTimeEnd;
	}

	/**
	 * 
	 * 获取 送货单号
	 *
	 * @return
	 */
	public Integer getSendOrderId() {
		return sendOrderId;
	}

	/**
	 * 
	 * 设置 送货单号
	 *
	 * @param sendOrderId
	 */
	public void setSendOrderId(Integer sendOrderId) {
		this.sendOrderId = sendOrderId;
	}

	/**
	 * 
	 * 获取 送货费用
	 *
	 * @return
	 */
	public Double getSendFee() {
		return sendFee;
	}

	/**
	 * 
	 * 设置 送货费用
	 *
	 * @param sendFee
	 */
	public void setSendFee(Double sendFee) {
		this.sendFee = sendFee;
	}

	/**
	 * 
	 * 获取 送货公司单号
	 *
	 * @return
	 */
	public String getSendCompanyOrderId() {
		return sendCompanyOrderId;
	}

	/**
	 * 
	 * 设置 送货公司单号
	 *
	 * @param sendCompanyOrderId
	 */
	public void setSendCompanyOrderId(String sendCompanyOrderId) {
		this.sendCompanyOrderId = sendCompanyOrderId;
	}

	/**
	 * 
	 * 获取 送货公司
	 *
	 * @return
	 */
	public String getSendCompany() {
		return sendCompany;
	}

	/**
	 * 
	 * 设置 送货公司
	 *
	 * @param sendCompany
	 */
	public void setSendCompany(String sendCompany) {
		this.sendCompany = sendCompany;
	}

	/**
	 * 获取订单时间
	 *
	 * @return orderDate 订单时间
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * 设置订单时间
	 *
	 * @param orderDate 订单时间
	 */
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	/**
	 * 获取送货单号
	 *
	 * @return sendOrderCode 送货单号
	 */
	public String getSendOrderCode() {
		return sendOrderCode;
	}

	/**
	 * 设置送货单号
	 *
	 * @param sendOrderCode 送货单号
	 */
	public void setSendOrderCode(String sendOrderCode) {
		this.sendOrderCode = sendOrderCode;
	}

	/**
	 * 获取操作者ID
	 *
	 * @return operatorId 操作者ID
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 设置操作者ID
	 *
	 * @param operatorId 操作者ID
	 */
	public void setOperatorId(Integer operatorId) {
		this.operatorId = operatorId;
	}

	/**
	 * 获取出库订单状态
	 *
	 * @return state 出库订单状态
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置出库订单状态
	 *
	 * @param state 出库订单状态
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取订单编号数组
	 *
	 * @return sendOrderCodes 订单编号数组
	 */
	public List<String> getSendOrderCodes() {
		return sendOrderCodes;
	}

	/**
	 * 设置订单编号数组
	 *
	 * @param sendOrderCodes 订单编号数组
	 */
	public void setSendOrderCodes(List<String> sendOrderCodes) {
		this.sendOrderCodes = sendOrderCodes;
	}

	/**
	 * 获取收货公司
	 *
	 * @return receiverCompany 收货公司
	 */
	public String getReceiverCompany() {
		return receiverCompany;
	}

	/**
	 * 设置收货公司
	 * 
	 * @param receiverCompany 收货公司
	 */
	public void setReceiverCompany(String receiverCompany) {
		this.receiverCompany = receiverCompany;
	}

	/**
	 * 获取送货人
	 *
	 * @return senderName 送货人
	 */
	public String getSenderName() {
		return senderName;
	}

	/**
	 * 设置送货人
	 * 
	 * @param senderName 送货人
	 */
	public void setSenderName(String senderName) {
		this.senderName = senderName;
	}

	/**
	 * 获取送货人电话
	 *
	 * @return senderTel 送货人电话
	 */
	public String getSenderTel() {
		return senderTel;
	}

	/**
	 * 设置送货人电话
	 * 
	 * @param senderTel 送货人电话
	 */
	public void setSenderTel(String senderTel) {
		this.senderTel = senderTel;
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
}

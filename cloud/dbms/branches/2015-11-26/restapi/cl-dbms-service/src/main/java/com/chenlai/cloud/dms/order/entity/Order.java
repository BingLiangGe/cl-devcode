/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.dms.order.entity;

import java.util.Date;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 订单实体类
 * 
 * @author lance.lin
 */
public class Order extends AbstractStaticEntity {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 1L;

	private String orderNo;

	private String waybillNo;

	private Integer tenantId;

	private String senderCustomer;

	private String senderTel;

	private String senderAddress;

	private Integer receiverCustomerId;

	private String receiverCustomer;

	private String receiverTel;

	private String receiverAddress;

	private Integer goodsId;

	private String goodsName;

	private Integer goodsTypeId;

	private Double totalWeight;

	private Integer totalQuantity;

	private Double totalFreight;

	private Double otherFee;

	private Integer settlementType;

	private Double paymentGoods;

	private Double oldPaymentGoods;

	private Integer paymentGoodsState;

	private Integer paymentGoodsOperator;

	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private java.util.Date paymentGoodsTime;

	private Integer paymentCurrencyId;

	private Integer payMethod;

	private String orderDetailNo;

	private String backBillNo;

	private Integer transportTypeId;

	private Date orderTime;

	private Double totalGoodsValue;

	private Double totalPremium;

	private String sortingBranch;

	private String dispatchBranch;

	private String comments;

	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date createTime;

	private Integer creator;

	private Integer orderSource;

	private String senderBranch;

	private Integer state;

	private String receiverDestination;

	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date sortedTime;

	private String customerOrderNo;

	private Date startTime;

	private Date endTime;

	private List<Integer> states;

	private String receiverProvince;

	private String receiverCity;

	private Integer sortOperator;

	private String backBillRemark;

	private Integer freightCurrencyId;

	private String createBranchCode;

	private Integer senderCustomerId;

	private Integer goodsTypeid;

	private String receiverDistrict;

	private String receiverStreet;

	private Integer sortStatus;

	private Integer sortType;

	private String receiverRegion;

	private String signer;

	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private java.util.Date signTime;

	private Integer settlementState;

	private Integer settlementOperator;

	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private java.util.Date settlementTime;

	private Double realWeight;

	private List<String> branchCodes;

	/**
	 * 货款状态#可选值：0-未登记；1-派件已收；2-网点已返；3-中心已收 对应 fin_goodspaymentcollect.collectState
	 */
	private Integer collectState;

	/**
	 * 取消货款 0= 不取消，1 = 取消 swing使用此字段。。用于客户货款结算功能
	 */
	private Integer cancelPayment = 0;

	/**
	 * 
	 * 分拣状态枚举值
	 * 
	 * @author swing.luo
	 */
	public enum SortStatus {

		UNSORT(0, "待分拣"), SORTSUCCESS(1, "分拣成功"), SORTFAIL(2, "分拣失败");

		private int value;

		private String name;

		private SortStatus(int value, String name) {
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

	/**
	 * 
	 * 结算状态 UNSET(0, "未结算"), ALREADYSET(1, "已结算");
	 * 
	 * @author swing.luo
	 */
	public enum SettlementState {
		/**
		 * 未结算
		 */
		NOT_SET(0, "未结算"),
		/**
		 * 已结算
		 */
		YES_SET(1, "已结算");

		private int value;

		private String name;

		private SettlementState(int value, String name) {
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

	/**
	 * 
	 * 客户货款状态
	 * 
	 * @author swing.luo
	 */
	public enum PaymentGoodsState {
		/**
		 * 未结算
		 */
		NOT_BACK(0, "应返客户"),
		/**
		 * 已返客户
		 */
		YES_BACK(1, "已返客户");

		private int value;

		private String name;

		private PaymentGoodsState(int value, String name) {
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

	/**
	 * 
	 * 分拣状态枚举值
	 * 
	 * @author swing.luo
	 */
	public enum SortType {

		SYSTEM(1, "系统分拣"), MANUAL(2, "手工分拣");

		private int value;

		private String name;

		private SortType(int value, String name) {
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

	/**
	 * 订单状态枚举值
	 * 
	 * @author agin.ge
	 */
	public enum OrderState {

		/**
		 * 下单
		 */
		DOWN_BILL(1, "下单"), SORTED(2, "已分捡"), PLACERECEIV(3, "已收货"), PLACEARRIVE(4, "已到件"), DISTRIBUTION(5, "配送中"), DELIVERING(6, "派件中"), PROBLEM(7,
				"问题件"), INWAREHOUSE(8, "留仓件"), PLACESIGN(9, "已签收"), CANCELED(10, "已取消"), BOUNCE(11, "退件");

		private int value;

		private String name;

		private OrderState(int value, String name) {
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

	/**
	 * 设置分拣状态 0=待分拣 1=分拣成功 2=分拣失败
	 *
	 * @param sortStatus 分拣状态 0=待分拣 1=分拣成功 2=分拣失败
	 */
	public void setSortStatus(Integer sortStatus) {
		this.sortStatus = sortStatus;
	}

	/**
	 * 获取分拣状态 0=待分拣 1=分拣成功 2=分拣失败
	 *
	 * @return sortStatus 分拣状态 0=待分拣 1=分拣成功 2=分拣失败
	 */
	public Integer getSortStatus() {
		return this.sortStatus;
	}

	/**
	 * 设置分拣类型 1=系统分拣 2= 人工分拣
	 *
	 * @param sortType 分拣类型 1=系统分拣 2= 人工分拣
	 */
	public void setSortType(Integer sortType) {
		this.sortType = sortType;
	}

	/**
	 * 获取分拣类型 1=系统分拣 2= 人工分拣
	 *
	 * @return sortType 分拣类型 1=系统分拣 2= 人工分拣
	 */
	public Integer getSortType() {
		return this.sortType;
	}

	/**
	 * 设置分拣操作人 人工分拣有值
	 *
	 * @param sortOperator 分拣操作人 人工分拣有值
	 */
	public void setSortOperator(Integer sortOperator) {
		this.sortOperator = sortOperator;
	}

	/**
	 * 获取分拣操作人 人工分拣有值
	 *
	 * @return sortOperator 分拣操作人 人工分拣有值
	 */
	public Integer getSortOperator() {
		return this.sortOperator;
	}

	/**
	 *
	 * @return orderNo [订单编号]
	 */
	public String getOrderNo() {
		return orderNo;
	}

	/**
	 * 设置[订单编号]
	 * 
	 * @param orderNo 订单编号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 获取 #运单编号(内容和订单编号一样，留作备用)
	 *
	 * @return waybillNo #运单编号(内容和订单编号一样，留作备用)
	 */
	public String getWaybillNo() {
		return waybillNo;
	}

	/**
	 * 设置#运单编号(内容和订单编号一样，留作备用)
	 * 
	 * @param waybillNo #运单编号(内容和订单编号一样，留作备用)
	 */
	public void setWaybillNo(String waybillNo) {
		this.waybillNo = waybillNo;
	}

	/**
	 * 获取 #租户ID
	 *
	 * @return tenantId #租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置#租户ID
	 * 
	 * @param tenantId #租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 设置#寄件客户ID
	 * 
	 * @param sendercustomerid [#寄件客户ID ]
	 */
	public void setSenderCustomerId(Integer senderCustomerId) {
		this.senderCustomerId = senderCustomerId;
	}

	/**
	 * 获取[寄件客户名称]
	 *
	 * @return senderCustomer [寄件客户名称]
	 */
	public String getSenderCustomer() {
		return senderCustomer;
	}

	/**
	 * 设置[寄件客户名称]
	 * 
	 * @param senderCustomer [寄件客户名称]
	 */
	public void setSenderCustomer(String senderCustomer) {
		this.senderCustomer = senderCustomer;
	}

	/**
	 * 获取[电话]
	 *
	 * @return senderTel [电话]
	 */
	public String getSenderTel() {
		return senderTel;
	}

	/**
	 * 设置[电话]
	 * 
	 * @param senderTel [电话]
	 */
	public void setSenderTel(String senderTel) {
		this.senderTel = senderTel;
	}

	/**
	 * 获取[地址]
	 *
	 * @return senderAddress [地址]
	 */
	public String getSenderAddress() {
		return senderAddress;
	}

	/**
	 * 设置[地址]
	 * 
	 * @param senderAddress [地址]
	 */
	public void setSenderAddress(String senderAddress) {
		this.senderAddress = senderAddress;
	}

	/**
	 * 获取[#收件客户ID ]
	 *
	 * @return receiverCustomerId [#收件客户ID ]
	 */
	public Integer getReceiverCustomerId() {
		return receiverCustomerId;
	}

	/**
	 * 设置[#收件客户ID ]
	 * 
	 * @param receiverCustomerId [#收件客户ID ]
	 */
	public void setReceiverCustomerId(Integer receiverCustomerId) {
		this.receiverCustomerId = receiverCustomerId;
	}

	/**
	 * 获取[收件客户名称址]
	 *
	 * @return receiverCustomer [收件客户名称]
	 */
	public String getReceiverCustomer() {
		return receiverCustomer;
	}

	/**
	 * 设置[收件客户名称]
	 * 
	 * @param receiverCustomer [收件客户名称]
	 */
	public void setReceiverCustomer(String receiverCustomer) {
		this.receiverCustomer = receiverCustomer;
	}

	/**
	 * 获取[电话]
	 *
	 * @return receiverTel [电话]
	 */
	public String getReceiverTel() {
		return receiverTel;
	}

	/**
	 * 设置[电话]
	 * 
	 * @param receiverTel [电话]
	 */
	public void setReceiverTel(String receiverTel) {
		this.receiverTel = receiverTel;
	}

	/**
	 * 获取[#地址（省、市、区、街、详细地址） ]
	 *
	 * @return receiverAddress [#地址（省、市、区、街、详细地址） ]
	 */
	public String getReceiverAddress() {
		return receiverAddress;
	}

	/**
	 * 设置[#地址（省、市、区、街、详细地址） ]
	 * 
	 * @param receiverAddress [#地址（省、市、区、街、详细地址） ]
	 */
	public void setReceiverAddress(String receiverAddress) {
		this.receiverAddress = receiverAddress;
	}

	/**
	 * 获取[货物id]
	 *
	 * @return goodsId [货物id]
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 设置[货物id]
	 * 
	 * @param goodsId [货物id]
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 获取[货物名称]
	 *
	 * @return goodsName [货物名称]
	 */
	public String getGoodsName() {
		return goodsName;
	}

	/**
	 * 设置[货物名称]
	 * 
	 * @param goodsName [货物名称]
	 */
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	/**
	 * 获取[货物类型]
	 *
	 * @return goodsTypeId [货物类型]
	 */
	public Integer getGoodsTypeId() {
		return goodsTypeId;
	}

	/**
	 * 设置[货物类型]
	 * 
	 * @param goodsTypeId [货物类型]
	 */
	public void setGoodsTypeId(Integer goodsTypeId) {
		this.goodsTypeId = goodsTypeId;
	}

	/**
	 * 获取[重量 ]
	 *
	 * @return totalWeight [重量 ]
	 */
	public Double getTotalWeight() {
		return totalWeight;
	}

	/**
	 * 设置[重量 ]
	 * 
	 * @param totalWeight [totalWeight]
	 */
	public void setTotalWeight(Double totalWeight) {
		this.totalWeight = totalWeight;
	}

	/**
	 * 获取[件数 ]
	 *
	 * @return totalQuantity [件数 ]
	 */
	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	/**
	 * 设置[件数 ]
	 * 
	 * @param totalQuantity [件数 ]
	 */
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	/**
	 * 获取[运费（可计算） ]
	 *
	 * @return totalFreight [运费（可计算） ]
	 */
	public Double getTotalFreight() {
		return totalFreight;
	}

	/**
	 * 设置[运费（可计算） ]
	 * 
	 * @param totalFreight [运费（可计算） ]
	 */
	public void setTotalFreight(Double totalFreight) {
		this.totalFreight = totalFreight;
	}

	/**
	 * 获取[其他费用（按费用设置显示） ]
	 *
	 * @return otherFee [其他费用（按费用设置显示） ]
	 */
	public Double getOtherFee() {
		return otherFee;
	}

	/**
	 * 设置[其他费用（按费用设置显示） ]
	 * 
	 * @param otherFee [其他费用（按费用设置显示） ]
	 */
	public void setOtherFee(Double otherFee) {
		this.otherFee = otherFee;
	}

	/**
	 * 获取[付款方式]
	 *
	 * @return settlementType [付款方式]
	 */
	public Integer getSettlementType() {
		return settlementType;
	}

	/**
	 * 设置[付款方式]
	 * 
	 * @param settlementType [付款方式]
	 */
	public void setSettlementType(Integer settlementType) {
		this.settlementType = settlementType;
	}

	/**
	 * 获取[货款 ]
	 *
	 * @return paymentGoods [货款 ]
	 */
	public Double getPaymentGoods() {
		return paymentGoods;
	}

	/**
	 * 设置[货款 ]
	 * 
	 * @param paymentGoods [货款 ]
	 */
	public void setPaymentGoods(Double paymentGoods) {
		this.paymentGoods = paymentGoods;
	}

	/**
	 * 获取[原货款 ]
	 *
	 * @return oldPaymentGoods [原货款 ]
	 */
	public Double getOldPaymentGoods() {
		return oldPaymentGoods;
	}

	/**
	 * 设置[原货款 ]
	 * 
	 * @param oldPaymentGoods [原货款 ]
	 */
	public void setOldPaymentGoods(Double oldPaymentGoods) {
		this.oldPaymentGoods = oldPaymentGoods;
	}

	/**
	 * 设置客户货款状态 0=未返客户,1=已返客户
	 *
	 * @param paymentGoodsState 客户货款状态 0=未返客户,1=已返客户
	 */
	public void setPaymentGoodsState(Integer paymentGoodsState) {
		this.paymentGoodsState = paymentGoodsState;
	}

	/**
	 * 获取客户货款状态 0=未返客户,1=已返客户
	 *
	 * @return paymentGoodsState 客户货款状态 0=未返客户,1=已返客户
	 */
	public Integer getPaymentGoodsState() {
		return this.paymentGoodsState;
	}

	/**
	 * 设置返款操作人
	 *
	 * @param paymentGoodsOperator 返款操作人
	 */
	public void setPaymentGoodsOperator(Integer paymentGoodsOperator) {
		this.paymentGoodsOperator = paymentGoodsOperator;
	}

	/**
	 * 获取返款操作人
	 *
	 * @return paymentGoodsOperator 返款操作人
	 */
	public Integer getPaymentGoodsOperator() {
		return this.paymentGoodsOperator;
	}

	/**
	 * 设置返款操作时间
	 *
	 * @param paymentGoodsTime 返款操作时间
	 */
	public void setPaymentGoodsTime(java.util.Date paymentGoodsTime) {
		this.paymentGoodsTime = paymentGoodsTime;
	}

	/**
	 * 获取返款操作时间
	 *
	 * @return paymentGoodsTime 返款操作时间
	 */
	public java.util.Date getPaymentGoodsTime() {
		return this.paymentGoodsTime;
	}

	/**
	 * 获取[#货款币别]
	 *
	 * @return paymentCurrencyId [#货款币别]
	 */
	public Integer getPaymentCurrencyId() {
		return paymentCurrencyId;
	}

	/**
	 * 设置[#货款币别]
	 * 
	 * @param paymentCurrencyId [#货款币别]
	 */
	public void setPaymentCurrencyId(Integer paymentCurrencyId) {
		this.paymentCurrencyId = paymentCurrencyId;
	}

	/**
	 * 获取[支付方式 ]
	 *
	 * @return payMethod [支付方式 ]
	 */
	public Integer getPayMethod() {
		return payMethod;
	}

	/**
	 * 设置[支付方式 ]
	 * 
	 * @param payMethod [支付方式 ]
	 */
	public void setPayMethod(Integer payMethod) {
		this.payMethod = payMethod;
	}

	/**
	 * 获取[子单号 ]
	 *
	 * @return orderDetailNo [子单号 ]
	 */
	public String getOrderDetailNo() {
		return orderDetailNo;
	}

	/**
	 * 设置[子单号 ]
	 * 
	 * @param orderDetailNo [子单号 ]
	 */
	public void setOrderDetailNo(String orderDetailNo) {
		this.orderDetailNo = orderDetailNo;
	}

	/**
	 * 获取[回单号]
	 *
	 * @return backBillNo [回单号]
	 */
	public String getBackBillNo() {
		return backBillNo;
	}

	/**
	 * 设置[回单号]
	 * 
	 * @param backBillNo [回单号]
	 */
	public void setBackBillNo(String backBillNo) {
		this.backBillNo = backBillNo;
	}

	/**
	 * 获取[运输类型]
	 *
	 * @return transportTypeId [运输类型]
	 */
	public Integer getTransportTypeId() {
		return transportTypeId;
	}

	/**
	 * 设置[运输类型]
	 * 
	 * @param transportTypeId [运输类型]
	 */
	public void setTransportTypeId(Integer transportTypeId) {
		this.transportTypeId = transportTypeId;
	}

	/**
	 * 获取[订单时间]
	 *
	 * @return orderTime [订单时间]
	 */
	public Date getOrderTime() {
		return orderTime;
	}

	/**
	 * 设置[订单时间]
	 * 
	 * @param orderTime [订单时间]
	 */
	public void setOrderTime(Date orderTime) {
		this.orderTime = orderTime;
	}

	/**
	 * 获取[保价金额]
	 *
	 * @return totalGoodsValue [保价金额]
	 */
	public Double getTotalGoodsValue() {
		return totalGoodsValue;
	}

	/**
	 * 设置[保价金额]
	 * 
	 * @param totalGoodsValue [保价金额]
	 */
	public void setTotalGoodsValue(Double totalGoodsValue) {
		this.totalGoodsValue = totalGoodsValue;
	}

	/**
	 * 获取[保费]
	 *
	 * @return totalPremium [保费]
	 */
	public Double getTotalPremium() {
		return totalPremium;
	}

	/**
	 * 设置[保费]
	 * 
	 * @param totalPremium [保费]
	 */
	public void setTotalPremium(Double totalPremium) {
		this.totalPremium = totalPremium;
	}

	/**
	 * 获取[分拣网点编号（根据收件人地址解析出来，也可以输入或选择） ]
	 *
	 * @return sortingBranch [分拣网点编号（根据收件人地址解析出来，也可以输入或选择） ]
	 */
	public String getSortingBranch() {
		return sortingBranch;
	}

	/**
	 * 设置[分拣网点编号（根据收件人地址解析出来，也可以输入或选择） ]
	 * 
	 * @param sortingBranch [分拣网点编号（根据收件人地址解析出来，也可以输入或选择） ]
	 */
	public void setSortingBranch(String sortingBranch) {
		this.sortingBranch = sortingBranch;
	}

	/**
	 * 获取[派件网点编号 ]
	 *
	 * @return dispatchBranch [派件网点编号 ]
	 */
	public String getDispatchBranch() {
		return dispatchBranch;
	}

	/**
	 * 设置[派件网点编号 ]
	 * 
	 * @param dispatchBranch [派件网点编号 ]
	 */
	public void setDispatchBranch(String dispatchBranch) {
		this.dispatchBranch = dispatchBranch;
	}

	/**
	 * 获取[备注。]
	 *
	 * @return comments [备注。]
	 */
	public String getComments() {
		return comments;
	}

	/**
	 * 设置[备注。]
	 * 
	 * @param comments [备注。]
	 */
	public void setComments(String comments) {
		this.comments = comments;
	}

	/**
	 * 获取[录入时间]
	 *
	 * @return createTime [录入时间]
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置[录入时间]
	 * 
	 * @param createTime [录入时间]
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取[操作人]
	 *
	 * @return creator [操作人]
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置[操作人]
	 * 
	 * @param creator [操作人]
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 获取[#订单来源:1:web录入;2:PDA录入;3:与第三方对接) ]
	 *
	 * @return orderSource [#订单来源:1:web录入;2:PDA录入;3:与第三方对接) ]
	 */
	public Integer getOrderSource() {
		return orderSource;
	}

	/**
	 * 设置[#订单来源:1:web录入;2:PDA录入;3:与第三方对接) ]
	 * 
	 * @param orderSource [#订单来源:1:web录入;2:PDA录入;3:与第三方对接) ]
	 */
	public void setOrderSource(Integer orderSource) {
		this.orderSource = orderSource;
	}

	/**
	 * 获取[寄件网点编号 ]
	 *
	 * @return senderBranch [寄件网点编号 ]
	 */
	public String getSenderBranch() {
		return senderBranch;
	}

	/**
	 * 设置[寄件网点编号 ]
	 * 
	 * @param senderBranch [寄件网点编号 ]
	 */
	public void setSenderBranch(String senderBranch) {
		this.senderBranch = senderBranch;
	}

	/**
	 * 获取[#订单状态:1:下单; ]
	 *
	 * @return state [#订单状态:1:下单; ]
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置[#订单状态:1:下单; ]
	 * 
	 * @param state [#订单状态:1:下单; ]
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取[#目的地编码]
	 *
	 * @return receiverDestination [#目的地编码]
	 */
	public String getReceiverDestination() {
		return receiverDestination;
	}

	/**
	 * 设置[#目的地编码]
	 * 
	 * @param receiverDestination [#目的地编码]
	 */
	public void setReceiverDestination(String receiverDestination) {
		this.receiverDestination = receiverDestination;
	}

	/**
	 * 获取分拣日期
	 *
	 * @return sortedTime 分拣日期
	 */
	public Date getSortedTime() {
		return sortedTime;
	}

	/**
	 * 设置分拣日期
	 * 
	 * @param sortedTime 分拣日期
	 */
	public void setSortedTime(Date sortedTime) {
		this.sortedTime = sortedTime;
	}

	/**
	 * 获取客户订单号
	 *
	 * @return customerOrderNo 客户订单号
	 */
	public String getCustomerOrderNo() {
		return customerOrderNo;
	}

	/**
	 * 设置客户订单号
	 * 
	 * @param customerOrderNo 客户订单号
	 */
	public void setCustomerOrderNo(String customerOrderNo) {
		this.customerOrderNo = customerOrderNo;
	}

	/**
	 * 获取分拣日期开始
	 *
	 * @return startTime 分拣日期开始
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置分拣日期开始
	 * 
	 * @param startTime 分拣日期开始
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取分拣日期结束
	 *
	 * @return endTime 分拣日期结束
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 设置分拣日期结束
	 * 
	 * @param endTime 分拣日期结束
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	/**
	 * 获取订单状态集合
	 *
	 * @return states 订单状态集合
	 */
	public List<Integer> getStates() {
		return states;
	}

	/**
	 * 设置订单状态集合
	 * 
	 * @param states 订单状态集合
	 */
	public void setStates(List<Integer> states) {
		this.states = states;
	}

	/**
	 * 获取运费币别
	 *
	 * @return freightCurrencyId 运费币别
	 */
	public Integer getFreightCurrencyId() {
		return freightCurrencyId;
	}

	/**
	 * 设置运费币别
	 * 
	 * @param freightCurrencyId 运费币别
	 */
	public void setFreightCurrencyId(Integer freightCurrencyId) {
		this.freightCurrencyId = freightCurrencyId;
	}

	/**
	 * 设置收件省份
	 *
	 * @param receiverProvince 收件省份
	 */
	public void setReceiverProvince(String receiverProvince) {
		this.receiverProvince = receiverProvince;
	}

	/**
	 * 获取收件省份
	 *
	 * @return receiverProvince 收件省份
	 */
	public String getReceiverProvince() {
		return this.receiverProvince;
	}

	/**
	 * 设置收件人城市
	 *
	 * @param receiverCity 收件人城市
	 */
	public void setReceiverCity(String receiverCity) {
		this.receiverCity = receiverCity;
	}

	/**
	 * 获取收件人城市
	 *
	 * @return receiverCity 收件人城市
	 */
	public String getReceiverCity() {
		return this.receiverCity;
	}

	/**
	 * 设置收件人区县
	 *
	 * @param receiverDistrict 收件人区县
	 */
	public void setReceiverDistrict(String receiverDistrict) {
		this.receiverDistrict = receiverDistrict;
	}

	/**
	 * 获取收件人区县
	 *
	 * @return receiverDistrict 收件人区县
	 */
	public String getReceiverDistrict() {
		return this.receiverDistrict;
	}

	/**
	 * 设置收件人街道
	 *
	 * @param receiverStreet 收件人街道
	 */
	public void setReceiverStreet(String receiverStreet) {
		this.receiverStreet = receiverStreet;
	}

	/**
	 * 获取收件人街道
	 *
	 * @return receiverStreet 收件人街道
	 */
	public String getReceiverStreet() {
		return this.receiverStreet;
	}

	/**
	 * 获取寄件客户ID
	 *
	 * @return senderCustomerId 寄件客户ID
	 */
	public Integer getSenderCustomerId() {
		return senderCustomerId;
	}

	/**
	 * 设置货物类型
	 *
	 * @param goodsTypeid 货物类型
	 */
	public void setGoodsTypeid(Integer goodsTypeid) {
		this.goodsTypeid = goodsTypeid;
	}

	/**
	 * 获取货物类型
	 *
	 * @return goodsTypeid 货物类型
	 */
	public Integer getGoodsTypeid() {
		return this.goodsTypeid;
	}

	/**
	 * 获取[backBillRemark]
	 *
	 * @return backBillRemark [backBillRemark]
	 */
	public String getBackBillRemark() {
		return backBillRemark;
	}

	/**
	 * 设置[backBillRemark]
	 * 
	 * @param backBillRemark [backBillRemark]
	 */
	public void setBackBillRemark(String backBillRemark) {
		this.backBillRemark = backBillRemark;
	}

	/**
	 * 获取[收件区县]
	 *
	 * @return receiverRegion [收件区县]
	 */
	public String getReceiverRegion() {
		return receiverRegion;
	}

	/**
	 * 设置[收件区县]
	 * 
	 * @param receiverRegion [收件区县]
	 */
	public void setReceiverRegion(String receiverRegion) {
		this.receiverRegion = receiverRegion;
	}

	/**
	 * 获取[创建网点]
	 *
	 * @return createBranchCode [创建网点]
	 */
	public String getCreateBranchCode() {
		return createBranchCode;
	}

	/**
	 * 设置[创建网点]
	 * 
	 * @param createBranchCode [创建网点]
	 */
	public void setCreateBranchCode(String createBranchCode) {
		this.createBranchCode = createBranchCode;
	}

	/**
	 * 设置签收人
	 *
	 * @param signer 签收人
	 */
	public void setSigner(String signer) {
		this.signer = signer;
	}

	/**
	 * 获取签收人
	 *
	 * @return signer 签收人
	 */
	public String getSigner() {
		return this.signer;
	}

	/**
	 * 设置签收时间
	 *
	 * @param signTime 签收时间
	 */
	public void setSignTime(java.util.Date signTime) {
		this.signTime = signTime;
	}

	/**
	 * 获取签收时间
	 *
	 * @return signTime 签收时间
	 */
	public java.util.Date getSignTime() {
		return this.signTime;
	}

	/**
	 * 设置结算状态 0=未结算，1=已结算
	 *
	 * @param settlementState 结算状态 0=未结算，1=已结算
	 */
	public void setSettlementState(Integer settlementState) {
		this.settlementState = settlementState;
	}

	/**
	 * 获取结算状态 0=未结算，1=已结算
	 *
	 * @return settlementState 结算状态 0=未结算，1=已结算
	 */
	public Integer getSettlementState() {
		return this.settlementState;
	}

	/**
	 * 设置结算人
	 *
	 * @param settlementOperator 结算人
	 */
	public void setSettlementOperator(Integer settlementOperator) {
		this.settlementOperator = settlementOperator;
	}

	/**
	 * 获取结算人
	 *
	 * @return settlementOperator 结算人
	 */
	public Integer getSettlementOperator() {
		return this.settlementOperator;
	}

	/**
	 * 设置结算时间
	 *
	 * @param settlementTime 结算时间
	 */
	public void setSettlementTime(java.util.Date settlementTime) {
		this.settlementTime = settlementTime;
	}

	/**
	 * 获取结算时间
	 *
	 * @return settlementTime 结算时间
	 */
	public java.util.Date getSettlementTime() {
		return this.settlementTime;
	}

	/**
	 * 
	 * 货款状态#可选值：0-未登记；1-派件已收；2-网点已返；3-中心已收 对应 fin_goodspaymentcollect.collectState
	 *
	 * @return
	 */
	public Integer getCollectState() {
		return collectState;
	}

	/**
	 * 
	 * 货款状态#可选值：0-未登记；1-派件已收；2-网点已返；3-中心已收 对应 fin_goodspaymentcollect.collectState
	 *
	 * @param collectState
	 */
	public void setCollectState(Integer collectState) {
		this.collectState = collectState;
	}

	/**
	 * 
	 * 取消货款 0= 不取消，1 = 取消
	 *
	 * @return
	 */
	public Integer getCancelPayment() {
		return cancelPayment;
	}

	/**
	 * 
	 * 取消货款 0= 不取消，1 = 取消
	 *
	 * @param cancelPayment
	 */
	public void setCancelPayment(Integer cancelPayment) {
		this.cancelPayment = cancelPayment;
	}

	/**
	 * 获取称重重量
	 *
	 * @return realWeight 称重重量
	 */
	public Double getRealWeight() {
		return realWeight;
	}

	/**
	 * 设置称重重量
	 * 
	 * @param realWeight 称重重量
	 */
	public void setRealWeight(Double realWeight) {
		this.realWeight = realWeight;
	}

	/**
	 * 获取用户网点及其子网点
	 *
	 * @return branchCodes 用户网点及其子网点
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置用户网点及其子网点
	 * 
	 * @param branchCodes 用户网点及其子网点
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}
}

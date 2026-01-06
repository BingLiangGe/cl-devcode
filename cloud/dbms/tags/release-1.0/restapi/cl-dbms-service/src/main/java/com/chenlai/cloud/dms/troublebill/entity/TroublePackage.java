/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.troublebill.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 问题件登记实体类
 * 
 * @author Lance.Lin
 */
public class TroublePackage extends AbstractStaticEntity {

	private static final long serialVersionUID = -1834324620592215947L;

	private Integer troublePackageId;

	private Integer tenantId;

	private String wayBillNo;

	private String receiveBranchCode;

	private Integer troubleTypeId;

	private String remark;

	private String attachUrl;

	private String booker;

	private String bookBranchCode;

	private Date bookTime;

	private Integer state;

	private Integer handler;

	private String handleBranchCode;

	private Date handleTime;

	private String handleResult;

	private String senderCustomer;

	private List<String> wayBillNos;

	private Date startTime;

	private Date endTime;

	private String replyBranchCode;

	private Integer replyer;

	private Integer reduce;

	private String innerCode;

	private String attachName;

	private Integer queryType;

	private String orderNo;

	private List<String> branchCodes;

	/**
	 * 获取本网点及其子网点编号
	 *
	 * @return branchCodes 本网点及其子网点编号
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置本网点及其子网点编号
	 *
	 * @param branchCodes 本网点及其子网点编号
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}

	/**
	 * 
	 * 确认状态枚举值
	 * 
	 * @author lance.lin
	 */
	public enum troubleState {

		UNTREATED(0, "未处理"), TREATING(1, "处理中"), TREATED(2, "已处理");
		private int value;

		private String name;

		private troubleState(int value, String name) {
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
	 * 获取订单编号
	 *
	 * @return orderNo 订单编号
	 */
	public String getOrderNo() {
		return orderNo;
	}

	/**
	 * 设置订单编号
	 * 
	 * @param orderNo 订单编号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 获取查询类型
	 *
	 * @return queryType 查询类型
	 */
	public Integer getQueryType() {
		return queryType;
	}

	/**
	 * 设置查询类型
	 *
	 * @param queryType 查询类型
	 */
	public void setQueryType(Integer queryType) {
		this.queryType = queryType;
	}

	/**
	 * 获取附件名称
	 *
	 * @return attachName 附件名称
	 */
	public String getAttachName() {
		return attachName;
	}

	/**
	 * 设置附件名称
	 * 
	 * @param attachName 附件名称
	 */
	public void setAttachName(String attachName) {
		this.attachName = attachName;
	}

	/**
	 * 获取内部编号（寄件网点为空时查本身与下属网点）
	 *
	 * @return innerCode 内部编号（寄件网点为空时查本身与下属网点）
	 */
	public String getInnerCode() {
		return innerCode;
	}

	/**
	 * 设置内部编号（寄件网点为空时查本身与下属网点）
	 * 
	 * @param innerCode 内部编号（寄件网点为空时查本身与下属网点）
	 */
	public void setInnerCode(String innerCode) {
		this.innerCode = innerCode;
	}

	/**
	 * 获取问题件ID
	 *
	 * @return troublePackageId 问题件ID
	 */
	public Integer getTroublePackageId() {
		return troublePackageId;
	}

	/**
	 * 设置问题件ID
	 *
	 * @param troublePackageId 问题件ID
	 */
	public void setTroublePackageId(Integer troublePackageId) {
		this.troublePackageId = troublePackageId;
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取运单编号#可关联运单信息表
	 *
	 * @return wayBillNo 运单编号#可关联运单信息表
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置运单编号#可关联运单信息表
	 *
	 * @param wayBillNo 运单编号#可关联运单信息表
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	/**
	 * 获取接收网点编号
	 *
	 * @return receiveBranchCode 接收网点编号
	 */
	public String getReceiveBranchCode() {
		return receiveBranchCode;
	}

	/**
	 * 设置接收网点编号
	 *
	 * @param receiveBranchCode 接收网点编号
	 */
	public void setReceiveBranchCode(String receiveBranchCode) {
		this.receiveBranchCode = receiveBranchCode;
	}

	/**
	 * 获取问题件类型编号
	 *
	 * @return troubleTypeId 问题件类型编号
	 */
	public Integer getTroubleTypeId() {
		return troubleTypeId;
	}

	/**
	 * 设置问题件类型编号
	 *
	 * @param troubleTypeId 问题件类型编号
	 */
	public void setTroubleTypeId(Integer troubleTypeId) {
		this.troubleTypeId = troubleTypeId;
	}

	/**
	 * 获取问题描述
	 *
	 * @return remark 问题描述
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置问题描述
	 *
	 * @param remark 问题描述
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 获取附件
	 *
	 * @return attachUrl 附件
	 */
	public String getAttachUrl() {
		return attachUrl;
	}

	/**
	 * 设置附件
	 *
	 * @param attachUrl 附件
	 */
	public void setAttachUrl(String attachUrl) {
		this.attachUrl = attachUrl;
	}

	/**
	 * 获取登记人编号
	 *
	 * @return booker 登记人编号
	 */
	public String getBooker() {
		return booker;
	}

	/**
	 * 设置登记人编号
	 *
	 * @param booker 登记人编号
	 */
	public void setBooker(String booker) {
		this.booker = booker;
	}

	/**
	 * 获取登记网点编号
	 *
	 * @return bookBranchCode 登记网点编号
	 */
	public String getBookBranchCode() {
		return bookBranchCode;
	}

	/**
	 * 设置登记网点编号
	 *
	 * @param bookBranchCode 登记网点编号
	 */
	public void setBookBranchCode(String bookBranchCode) {
		this.bookBranchCode = bookBranchCode;
	}

	/**
	 * 获取登记时间
	 *
	 * @return bookTime 登记时间
	 */
	public Date getBookTime() {
		return bookTime;
	}

	/**
	 * 设置登记时间
	 *
	 * @param bookTime 登记时间
	 */
	public void setBookTime(Date bookTime) {
		this.bookTime = bookTime;
	}

	/**
	 * 获取处理状态#可选值：0-未处理，1-处理中，2-已处理
	 *
	 * @return state 处理状态#可选值：0-未处理，1-处理中，2-已处理
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置处理状态#可选值：0-未处理，1-处理中，2-已处理
	 *
	 * @param state 处理状态#可选值：0-未处理，1-处理中，2-已处理
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取处理人编号
	 *
	 * @return handler 处理人编号
	 */
	public Integer getHandler() {
		return handler;
	}

	/**
	 * 设置处理人编号
	 *
	 * @param handler 处理人编号
	 */
	public void setHandler(Integer handler) {
		this.handler = handler;
	}

	/**
	 * 获取处理网点编号
	 *
	 * @return handleBranchCode 处理网点编号
	 */
	public String getHandleBranchCode() {
		return handleBranchCode;
	}

	/**
	 * 设置处理网点编号
	 *
	 * @param handleBranchCode 处理网点编号
	 */
	public void setHandleBranchCode(String handleBranchCode) {
		this.handleBranchCode = handleBranchCode;
	}

	/**
	 * 获取处理时间
	 *
	 * @return handleTime 处理时间
	 */
	public Date getHandleTime() {
		return handleTime;
	}

	/**
	 * 设置处理时间
	 *
	 * @param handleTime 处理时间
	 */
	public void setHandleTime(Date handleTime) {
		this.handleTime = handleTime;
	}

	/**
	 * 获取处理结果
	 *
	 * @return handleResult 处理结果
	 */
	public String getHandleResult() {
		return handleResult;
	}

	/**
	 * 设置处理结果
	 *
	 * @param handleResult 处理结果
	 */
	public void setHandleResult(String handleResult) {
		this.handleResult = handleResult;
	}

	/**
	 * 获取寄件客户
	 *
	 * @return senderCustomer 寄件客户
	 */
	public String getSenderCustomer() {
		return senderCustomer;
	}

	/**
	 * 设置寄件客户
	 *
	 * @param senderCustomer 寄件客户
	 */
	public void setSenderCustomer(String senderCustomer) {
		this.senderCustomer = senderCustomer;
	}

	/**
	 * 获取运单号集合
	 *
	 * @return wayBillNos 运单号集合
	 */
	public List<String> getWayBillNos() {
		return wayBillNos;
	}

	/**
	 * 设置运单号集合
	 * 
	 * @param wayBillNos 运单号集合
	 */
	public void setWayBillNos(List<String> wayBillNos) {
		this.wayBillNos = wayBillNos;
	}

	/**
	 * 获取登记时间下限
	 *
	 * @return startTime 登记时间下限
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置登记时间下限
	 * 
	 * @param startTime 登记时间下限
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取登记时间区间上限
	 *
	 * @return endTime 登记时间区间上限
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 设置登记时间区间上限
	 * 
	 * @param endTime 登记时间区间上限
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}

	/**
	 * 获取回复网点
	 *
	 * @return replyBranchCode 回复网点
	 */
	public String getReplyBranchCode() {
		return replyBranchCode;
	}

	/**
	 * 设置回复网点
	 * 
	 * @param replyBranchCode 回复网点
	 */
	public void setReplyBranchCode(String replyBranchCode) {
		this.replyBranchCode = replyBranchCode;
	}

	/**
	 * 获取回复人（关联回复表的回复人编号）
	 *
	 * @return replyer 回复人（关联回复表的回复人编号）
	 */
	public Integer getReplyer() {
		return replyer;
	}

	/**
	 * 设置回复人（关联回复表的回复人编号）
	 * 
	 * @param replyer 回复人（关联回复表的回复人编号）
	 */
	public void setReplyer(Integer replyer) {
		this.replyer = replyer;
	}

	/**
	 * 获取 防止登记页面做修改时出现数据错误的插入运单表的troubleCount字段
	 *
	 * @return reduce 防止登记页面做修改时出现数据错误的插入运单表的troubleCount字段
	 */
	public Integer getReduce() {
		return reduce;
	}

	/**
	 * 设置 防止登记页面做修改时出现数据错误的插入运单表的troubleCount字段
	 *
	 * @param reduce 防止登记页面做修改时出现数据错误的插入运单表的troubleCount字段
	 */
	public void setReduce(Integer reduce) {
		this.reduce = reduce;
	}
}

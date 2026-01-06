/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pettycashbook;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 备用金登记表实体类
 * 
 * @author Lance.Lin
 */
public class PettyCashBook extends AbstractStaticEntity {

	private static final long serialVersionUID = -2547766790559547227L;

	private Integer bookId;

	private Integer tenantId;

	private String center;

	private String branchCode;

	private Integer inOutType;

	private Double beforeAmount;

	private Double tradeAmount;

	private Double afterAmount;

	private String remark;

	private String bookBranch;

	private Integer booker;

	private Date bookTime;

	private String costItem;

	private Date bookStartTime;

	private Date bookEndTime;

	private Double balance;

	/**
	 * 获取余额
	 *
	 * @return balance 余额
	 */
	public Double getBalance() {
		return balance;
	}

	/**
	 * 设置余额
	 *
	 * @param balance 余额
	 */
	public void setBalance(Double balance) {
		this.balance = balance;
	}

	/**
	 * 获取登记开始时间
	 *
	 * @return bookStartTime 登记开始时间
	 */
	public Date getBookStartTime() {
		return bookStartTime;
	}

	/**
	 * 设置登记开始时间
	 *
	 * @param bookStartTime 登记开始时间
	 */
	public void setBookStartTime(Date bookStartTime) {
		this.bookStartTime = bookStartTime;
	}

	/**
	 * 获取登记结束时间
	 *
	 * @return bookEndTime 登记结束时间
	 */
	public Date getBookEndTime() {
		return bookEndTime;
	}

	/**
	 * 设置登记结束时间
	 *
	 * @param bookEndTime 登记结束时间
	 */
	public void setBookEndTime(Date bookEndTime) {
		this.bookEndTime = bookEndTime;
	}

	/**
	 * 获取费用科目
	 *
	 * @return costItem 费用科目
	 */
	public String getCostItem() {
		return costItem;
	}

	/**
	 * 设置费用科目
	 *
	 * @param costItem 费用科目
	 */
	public void setCostItem(String costItem) {
		this.costItem = costItem;
	}

	/**
	 * 获取 登记ID#自增长
	 *
	 * @return bookId 登记ID#自增长
	 */
	public Integer getBookId() {
		return bookId;
	}

	/**
	 * 设置 登记ID#自增长
	 *
	 * @param bookId 登记ID#自增长
	 */
	public void setBookId(Integer bookId) {
		this.bookId = bookId;
	}

	/**
	 * 获取 租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置 租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取 财务中心
	 *
	 * @return center 财务中心
	 */
	public String getCenter() {
		return center;
	}

	/**
	 * 设置 财务中心
	 *
	 * @param center 财务中心
	 */
	public void setCenter(String center) {
		this.center = center;
	}

	/**
	 * 获取 网点#财务中心所辖的直营一级网点
	 *
	 * @return branchCode 网点#财务中心所辖的直营一级网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 网点#财务中心所辖的直营一级网点
	 *
	 * @param branchCode 网点#财务中心所辖的直营一级网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取 收支类型#可选值：1 收入； 2 支出 (即直营网点的收还是支）
	 *
	 * @return inOutType 收支类型#可选值：1 收入； 2 支出 (即直营网点的收还是支）
	 */
	public Integer getInOutType() {
		return inOutType;
	}

	/**
	 * 设置 收支类型#可选值：1 收入； 2 支出 (即直营网点的收还是支）
	 *
	 * @param inOutType 收支类型#可选值：1 收入； 2 支出 (即直营网点的收还是支）
	 */
	public void setInOutType(Integer inOutType) {
		this.inOutType = inOutType;
	}

	/**
	 * 获取交易前金额
	 *
	 * @return beforeAmount 交易前金额
	 */
	public Double getBeforeAmount() {
		return beforeAmount;
	}

	/**
	 * 设置交易前金额
	 *
	 * @param beforeAmount 交易前金额
	 */
	public void setBeforeAmount(Double beforeAmount) {
		this.beforeAmount = beforeAmount;
	}

	/**
	 * 获取交易金额
	 *
	 * @return tradeAmount 交易金额
	 */
	public Double getTradeAmount() {
		return tradeAmount;
	}

	/**
	 * 设置交易金额
	 *
	 * @param tradeAmount 交易金额
	 */
	public void setTradeAmount(Double tradeAmount) {
		this.tradeAmount = tradeAmount;
	}

	/**
	 * 获取交易后金额
	 *
	 * @return afterAmount 交易后金额
	 */
	public Double getAfterAmount() {
		return afterAmount;
	}

	/**
	 * 设置交易后金额
	 *
	 * @param afterAmount 交易后金额
	 */
	public void setAfterAmount(Double afterAmount) {
		this.afterAmount = afterAmount;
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
	 * 获取登记网点
	 *
	 * @return bookBranch 登记网点
	 */
	public String getBookBranch() {
		return bookBranch;
	}

	/**
	 * 设置登记网点
	 *
	 * @param bookBranch 登记网点
	 */
	public void setBookBranch(String bookBranch) {
		this.bookBranch = bookBranch;
	}

	/**
	 * 获取登记人
	 *
	 * @return booker 登记人
	 */
	public Integer getBooker() {
		return booker;
	}

	/**
	 * 设置登记人
	 *
	 * @param booker 登记人
	 */
	public void setBooker(Integer booker) {
		this.booker = booker;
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

	@Override
	public String toString() {
		return "PettyCashBook [bookId=" + bookId + ", tenantId=" + tenantId + ", branchCode=" + branchCode + "]";
	}
}

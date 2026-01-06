/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.accountsheet.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 对账统计实体类
 * 
 * @author nice.wang
 */
public class AccountSheetObj extends AbstractStaticEntity implements Cloneable {

	private static final long serialVersionUID = 7494734354440514118L;

	private Integer tenantId;

	/**
	 * 网点
	 */
	private String branchCode;

	/**
	 * 按时间统计
	 */
	private String time;

	/**
	 * 寄件票数
	 */
	private Integer total;

	/**
	 * 应收中转费
	 */
	private double arTransferFee;

	/**
	 * 应收到付款
	 */
	private double collectAmount;

	/**
	 * 派件票数
	 */
	private Integer total2;

	/**
	 * 应付派件费
	 */
	private double apDeliveryFee;

	/**
	 * 应付到付款
	 */
	private double collectAmount2;

	/**
	 * 寄件统计日期
	 */
	private String createTime;

	/**
	 * 派件统计日期
	 */
	private String createTime2;

	/**
	 * 查询起始日期
	 */
	private Date ordertTmeStart;

	/**
	 * 查询终止日期
	 */
	private Date ordertTmeEnd;

	/**
	 * 网点集合
	 */
	private List<String> branchCodes;

	/**
	 * 寄件网点
	 */
	private String preSiteCode;

	/**
	 * 派件网点
	 */
	private String nextSiteCode;

	/**
	 * 统计
	 */
	private Double total3;

	/**
	 * 保费
	 */
	private double premium;

	/**
	 * 统计方式
	 */
	private String queryType;

	/**
	 * c寄件还是d派件
	 */
	private Integer queryState;

	/**
	 * 获取查询起始日期
	 *
	 * @return ordertTmeStart查询起始日期
	 */
	public Date getOrdertTmeStart() {
		return ordertTmeStart;
	}

	/**
	 * 设置查询起始日期
	 * 
	 * @param ordertTmeStart 查询起始日期
	 */
	public void setOrdertTmeStart(Date ordertTmeStart) {
		this.ordertTmeStart = ordertTmeStart;
	}

	/**
	 * 获取查询终止日期
	 *
	 * @return ordertTmeEnd查询终止日期
	 */
	public Date getOrdertTmeEnd() {
		return ordertTmeEnd;
	}

	/**
	 * 设置查询终止日期
	 * 
	 * @param ordertTmeEnd 查询终止日期
	 */
	public void setOrdertTmeEnd(Date ordertTmeEnd) {
		this.ordertTmeEnd = ordertTmeEnd;
	}

	/**
	 * 获取网点
	 *
	 * @return branchCode 网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点
	 * 
	 * @param branchCode 网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取寄件票数
	 *
	 * @return total寄件票数
	 */
	public Integer getTotal() {
		return total;
	}

	/**
	 * 设置寄件票数
	 * 
	 * @param total寄件票数
	 */
	public void setTotal(Integer total) {
		this.total = total;
	}

	/**
	 * 获取应收中转费
	 *
	 * @return arTransferFee 应收中转费
	 */
	public double getArTransferFee() {
		return arTransferFee;
	}

	/**
	 * 设置应收中转费
	 * 
	 * @param arTransferFee 应收中转费
	 */
	public void setArTransferFee(double arTransferFee) {
		this.arTransferFee = arTransferFee;
	}

	/**
	 * 获取应收到付款
	 *
	 * @return collectAmount 应收到付款
	 */
	public double getCollectAmount() {
		return collectAmount;
	}

	/**
	 * 设置应收到付款
	 * 
	 * @param collectAmount 应收到付款
	 */
	public void setCollectAmount(double collectAmount) {
		this.collectAmount = collectAmount;
	}

	/**
	 * 获取派件票数
	 *
	 * @return total2 派件票数
	 */
	public Integer getTotal2() {
		return total2;
	}

	/**
	 * 设置派件票数
	 * 
	 * @param total2 派件票数
	 */
	public void setTotal2(Integer total2) {
		this.total2 = total2;
	}

	/**
	 * 获取应付派件费
	 *
	 * @return apDeliveryFee 应付派件费
	 */
	public double getApDeliveryFee() {
		return apDeliveryFee;
	}

	/**
	 * 设置应付派件费
	 * 
	 * @param apDeliveryFee 应付派件费
	 */
	public void setApDeliveryFee(double apDeliveryFee) {
		this.apDeliveryFee = apDeliveryFee;
	}

	/**
	 * 获取应付到付款
	 *
	 * @return collectAmount2 应付到付款
	 */
	public double getCollectAmount2() {
		return collectAmount2;
	}

	/**
	 * 设置应付到付款
	 * 
	 * @param collectAmount2 应付到付款
	 */
	public void setCollectAmount2(double collectAmount2) {
		this.collectAmount2 = collectAmount2;
	}

	/**
	 * 获取网点集合
	 *
	 * @return branchCodes 网点集合
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置网点集合
	 * 
	 * @param branchCodes 网点集合
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}

	/**
	 * 获取租夫
	 *
	 * @return tenantId 租夫
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置租夫
	 * 
	 * @param tenantId租夫
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取上一站
	 *
	 * @return preSiteCode 上一站
	 */
	public String getPreSiteCode() {
		return preSiteCode;
	}

	/**
	 * 设置上一站
	 * 
	 * @param preSiteCode 上一站
	 */
	public void setPreSiteCode(String preSiteCode) {
		this.preSiteCode = preSiteCode;
	}

	/**
	 * 获取下一站
	 *
	 * @return nextSiteCode 下一站
	 */
	public String getNextSiteCode() {
		return nextSiteCode;
	}

	/**
	 * 设置下一站
	 * 
	 * @param nextSiteCode 下一站
	 */
	public void setNextSiteCode(String nextSiteCode) {
		this.nextSiteCode = nextSiteCode;
	}

	/**
	 * 获取[serialversionuid]
	 *
	 * @return serialversionuid [serialversionuid]
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	/**
	 * 获取寄件统计日期
	 *
	 * @return createTime 寄件统计日期
	 */
	public String getCreateTime() {
		return createTime;
	}

	/**
	 * 设置寄件统计日期
	 * 
	 * @param createTime 寄件统计日期
	 */
	public void setCreateTime(String createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取派件统计日期
	 *
	 * @return createTime2 派件统计日期
	 */
	public String getCreateTime2() {
		return createTime2;
	}

	/**
	 * 设置派件统计日期
	 * 
	 * @param createTime2 派件统计日期
	 */
	public void setCreateTime2(String createTime2) {
		this.createTime2 = createTime2;
	}

	/**
	 * 获取按时间统计
	 *
	 * @return time 按时间统计
	 */
	public String getTime() {
		return time;
	}

	/**
	 * 设置按时间统计
	 * 
	 * @param time 按时间统计
	 */
	public void setTime(String time) {
		this.time = time;
	}

	/**
	 * 获取合计
	 *
	 * @return total3 合计
	 */
	public Double getTotal3() {
		return total3;
	}

	/**
	 * 设置合计
	 * 
	 * @param total3 合计
	 */
	public void setTotal3(Double total3) {
		this.total3 = total3;
	}

	/**
	 * 获取保费
	 *
	 * @return premium [premium]
	 */
	public double getPremium() {
		return premium;
	}

	/**
	 * 设置保费
	 * 
	 * @param premium 保费
	 */
	public void setPremium(double premium) {
		this.premium = premium;
	}

	/**
	 * 获取统计方式
	 *
	 * @return queryType 统计方式
	 */
	public String getQueryType() {
		return queryType;
	}

	/**
	 * 设置统计方式
	 * 
	 * @param queryType统计方式
	 */
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}

	/**
	 * 获取c寄件还是d派件
	 *
	 * @return queryState c寄件还是d派件
	 */
	public Integer getQueryState() {
		return queryState;
	}

	/**
	 * 设置c寄件还是d派件
	 * 
	 * @param queryState c寄件还是d派件
	 */
	public void setQueryState(Integer queryState) {
		this.queryState = queryState;
	}

}

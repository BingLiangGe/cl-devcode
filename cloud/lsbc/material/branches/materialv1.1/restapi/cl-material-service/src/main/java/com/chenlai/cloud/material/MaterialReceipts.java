/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 
 * 物料库存查询实体类
 * 
 * @author abin.ge
 */
public class MaterialReceipts extends AbstractStaticEntity implements Serializable {

	private static final long serialVersionUID = 3533939283627697873L;

	private Integer receiptsId;

	private Integer tenantId;

	private String receiptsNo;

	private String branchCode;

	private Date receiptDate;

	private Integer materialId;

	private Integer packQuantity;

	private Integer quantity;

	private Double needPay;

	private String supplier;

	private Boolean payState;

	private Integer payStateInt;

	private String startNo;

	private String endNo;

	private String operator;

	private String operateBranch;

	private Date operateTime;

	private String remark;

	private List<String> branchCodes;

	/**
	 * 获取 主键
	 *
	 * @return receiptsId 入库ID
	 */
	public Integer getReceiptsId() {
		return receiptsId;
	}

	/**
	 * 设置 主键
	 * 
	 * @param receiptsId 入库ID
	 */
	public void setReceiptsId(Integer receiptsId) {
		this.receiptsId = receiptsId;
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
	 * 获取 入库序号
	 *
	 * @return receiptsNo 入库序号
	 */
	public String getReceiptsNo() {
		return receiptsNo;
	}

	/**
	 * 设置 入库序号
	 * 
	 * @param receiptsNo 入库序号
	 */
	public void setReceiptsNo(String receiptsNo) {
		this.receiptsNo = receiptsNo;
	}

	/**
	 * 获取 入库网点
	 *
	 * @return branchCode 入库网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 入库网点
	 * 
	 * @param branchCode 入库网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取 进货日期
	 *
	 * @return receiptDate 进货日期
	 */
	public Date getReceiptDate() {
		return receiptDate;
	}

	/**
	 * 设置 进货日期
	 * 
	 * @param receiptDate 进货日期
	 */
	public void setReceiptDate(Date receiptDate) {
		this.receiptDate = receiptDate;
	}

	/**
	 * 获取 物料ID
	 *
	 * @return materialId 物料ID
	 */
	public Integer getMaterialId() {
		return materialId;
	}

	/**
	 * 设置 物料ID
	 * 
	 * @param materialId 物料ID
	 */
	public void setMaterialId(Integer materialId) {
		this.materialId = materialId;
	}

	/**
	 * 获取 包装数
	 *
	 * @return packQuantity 包装数
	 */
	public Integer getPackQuantity() {
		return packQuantity;
	}

	/**
	 * 设置包装数
	 * 
	 * @param packQuantity 包装数
	 */
	public void setPackQuantity(Integer packQuantity) {
		this.packQuantity = packQuantity;
	}

	/**
	 * 获取 实际数量
	 *
	 * @return quantity 实际数量
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * 设置 实际数量
	 * 
	 * @param quantity 实际数量
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取 应付款
	 *
	 * @return needPay 应付款
	 */
	public Double getNeedPay() {
		return needPay;
	}

	/**
	 * 设置 应付款
	 * 
	 * @param needPay 应付款
	 */
	public void setNeedPay(Double needPay) {
		this.needPay = needPay;
	}

	/**
	 * 获取 供应商
	 *
	 * @return supplier 供应商
	 */
	public String getSupplier() {
		return supplier;
	}

	/**
	 * 设置 供应商
	 * 
	 * @param supplier 供应商
	 */
	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	/**
	 * 获取 付款状态
	 *
	 * @return payState 付款状态#可选值:1-已付款； 0-未付款',
	 */
	public Boolean getPayState() {
		return payState;
	}

	/**
	 * 设置 付款状态
	 * 
	 * @param payState 付款状态#可选值:1-已付款； 0-未付款',
	 */
	public void setPayState(Boolean payState) {
		this.payState = payState;
	}

	/**
	 * 获取 开始单号
	 *
	 * @return startNo 开始单号
	 */
	public String getStartNo() {
		return startNo;
	}

	/**
	 * 设置 开始单号
	 * 
	 * @param startNo 开始单号
	 */
	public void setStartNo(String startNo) {
		this.startNo = startNo;
	}

	/**
	 * 获取 结束单号
	 *
	 * @return endNo 结束单号
	 */
	public String getEndNo() {
		return endNo;
	}

	/**
	 * 设置 结束单号
	 * 
	 * @param endNo 结束单号
	 */
	public void setEndNo(String endNo) {
		this.endNo = endNo;
	}

	/**
	 * 获取 操作人
	 *
	 * @return operator 操作人
	 */
	public String getOperator() {
		return operator;
	}

	/**
	 * 设置 操作人
	 * 
	 * @param operator 操作人
	 */
	public void setOperator(String operator) {
		this.operator = operator;
	}

	/**
	 * 获取操作网点
	 *
	 * @return operateBranch 操作网点
	 */
	public String getOperateBranch() {
		return operateBranch;
	}

	/**
	 * 设置 操作网点
	 * 
	 * @param operateBranch 操作网点
	 */
	public void setOperateBranch(String operateBranch) {
		this.operateBranch = operateBranch;
	}

	/**
	 * 获取操作时间
	 *
	 * @return operateTime 操作时间
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置 操作时间
	 * 
	 * @param operateTime 操作时间
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 获取 备注
	 *
	 * @return remark 备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置 备注
	 * 
	 * @param remark 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 设置 网点集
	 * 
	 * @param branchCodes 网点集
	 */
	public List<String> getBranchCodes() {
		return branchCodes;
	}

	/**
	 * 设置 网点集
	 * 
	 * @param branchCodes 网点集
	 */
	public void setBranchCodes(List<String> branchCodes) {
		this.branchCodes = branchCodes;
	}

	public Integer getPayStateInt() {
		return payStateInt;
	}

	public void setPayStateInt(Integer payStateInt) {
		this.payStateInt = payStateInt;
	}

	/**
	 * 获取 序列 *
	 * 
	 * @return serialversionuid 序列
	 */
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}

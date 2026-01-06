/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.cashinoutconfirm;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 网点现金收支确认表实体类
 * 
 * @author Lance.lin
 */
public class CashInoutConfirm extends AbstractStaticEntity {

	private static final long serialVersionUID = 6498359836680464967L;

	private Integer confirmId;

	private Integer tenantId;

	private String branchCode;

	private Integer confirmType;

	private String billNo;

	private String costItem;

	private Double amount;

	private String remark;

	private Integer creator;

	private Date createTime;

	private Integer prepaidAuditState;

	private Integer collectAuditState;

	private Integer staffId;

	private String startTime;

	private String endTime;

	private List<String> wayBillNos;

	/**
	 * 获取 确认ID#自增长
	 *
	 * @return confirmId 确认ID#自增长
	 */
	public Integer getConfirmId() {
		return confirmId;
	}

	/**
	 * 设置 确认ID#自增长
	 *
	 * @param confirmId 确认ID#自增长
	 */
	public void setConfirmId(Integer confirmId) {
		this.confirmId = confirmId;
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
	 * 获取 操作网点#中心（不限）或网点（不限）
	 *
	 * @return branchCode 操作网点#中心（不限）或网点（不限）
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 操作网点#中心（不限）或网点（不限）
	 *
	 * @param branchCode 操作网点#中心（不限）或网点（不限）
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取 确认类型#可选值：1 寄付现金收入；2 到付现金收入；3 回付现金收入；4 月结现金收入；5 接货现金支出；6 配载现金支出；7 送货现金支出；8 网点费用登记。 5-8四种支出都需在备用金登记表中
	 *
	 * @return confirmType 确认类型#可选值：1 寄付现金收入；2 到付现金收入；3 回付现金收入；4 月结现金收入；5 接货现金支出；6 配载现金支出；7 送货现金支出；8 网点费用登记。 5-8四种支出都需在备用金登记表中
	 */
	public Integer getConfirmType() {
		return confirmType;
	}

	/**
	 * 设置 确认类型#可选值：1 寄付现金收入；2 到付现金收入；3 回付现金收入；4 月结现金收入；5 接货现金支出；6 配载现金支出；7 送货现金支出；8 网点费用登记。 5-8四种支出都需在备用金登记表中
	 *
	 * @param confirmType 确认类型#可选值：1 寄付现金收入；2 到付现金收入；3 回付现金收入；4 月结现金收入；5 接货现金支出；6 配载现金支出；7 送货现金支出；8 网点费用登记。 5-8四种支出都需在备用金登记表中
	 */
	public void setConfirmType(Integer confirmType) {
		this.confirmType = confirmType;
	}

	/**
	 * 获取 单号#确认类型：为1、2时运单号；3时回付清单号；4时月结单号；5时出车编号；6时配载单号；7时送货编号；8时为空
	 *
	 * @return billNo 单号#确认类型：为1、2时运单号；3时回付清单号；4时月结单号；5时出车编号；6时配载单号；7时送货编号；8时为空
	 */
	public String getBillNo() {
		return billNo;
	}

	/**
	 * 设置 单号#确认类型：为1、2时运单号；3时回付清单号；4时月结单号；5时出车编号；6时配载单号；7时送货编号；8时为空
	 *
	 * @param billNo 单号#确认类型：为1、2时运单号；3时回付清单号；4时月结单号；5时出车编号；6时配载单号；7时送货编号；8时为空
	 */
	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	/**
	 * 获取 费用
	 *
	 * @return costItem 费用
	 */
	public String getCostItem() {
		return costItem;
	}

	/**
	 * 设置 费用
	 *
	 * @param costItem 费用
	 */
	public void setCostItem(String costItem) {
		this.costItem = costItem;
	}

	/**
	 * 获取 金额
	 *
	 * @return amount 金额
	 */
	public Double getAmount() {
		return amount;
	}

	/**
	 * 设置 金额
	 *
	 * @param amount 金额
	 */
	public void setAmount(Double amount) {
		this.amount = amount;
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
	 * 获取 操作员
	 *
	 * @return creator 操作员
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置 操作员
	 *
	 * @param creator 操作员
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 获取 操作日期
	 *
	 * @return createTime 操作日期
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置 操作日期
	 *
	 * @param createTime 操作日期
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * 获取寄付现金状态
	 *
	 * @return prepaidAuditState 寄付现金状态
	 */
	public Integer getPrepaidAuditState() {
		return prepaidAuditState;
	}

	/**
	 * 设置寄付现金状态
	 *
	 * @param prepaidAuditState 寄付现金状态
	 */
	public void setPrepaidAuditState(Integer prepaidAuditState) {
		this.prepaidAuditState = prepaidAuditState;
	}

	/**
	 * 获取到付现金状态
	 *
	 * @return collectAuditState 到付现金状态
	 */
	public Integer getCollectAuditState() {
		return collectAuditState;
	}

	/**
	 * 设置到付现金状态
	 *
	 * @param collectAuditState 到付现金状态
	 */
	public void setCollectAuditState(Integer collectAuditState) {
		this.collectAuditState = collectAuditState;
	}

	/**
	 * 获取经手人
	 *
	 * @return staffId 经手人
	 */
	public Integer getStaffId() {
		return staffId;
	}

	/**
	 * 设置经手人
	 * 
	 * @param staffId 经手人
	 */
	public void setStaffId(Integer staffId) {
		this.staffId = staffId;
	}

	/**
	 * 获取开始时间
	 *
	 * @return startTime 开始时间
	 */
	public String getStartTime() {
		return startTime;
	}

	/**
	 * 设置开始时间
	 * 
	 * @param startTime 开始时间
	 */
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取结束时间
	 *
	 * @return endTime 结束时间
	 */
	public String getEndTime() {
		return endTime;
	}

	/**
	 * 设置结束时间
	 * 
	 * @param endTime 结束时间
	 */
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	/**
	 * 获取订单号列表[wayBillNos]
	 *
	 * @return wayBillNos [wayBillNos]
	 */
	public List<String> getWayBillNos() {
		return wayBillNos;
	}

	/**
	 * 设置[wayBillNos]
	 * 
	 * @param wayBillNos [wayBillNos]
	 */
	public void setWayBillNos(List<String> wayBillNos) {
		this.wayBillNos = wayBillNos;
	}

	@Override
	public String toString() {
		return "CashInoutConfirm [confirmId=" + confirmId + ", tenantId=" + tenantId + ", branchCode=" + branchCode + ", billNo=" + billNo + "]";
	}
}

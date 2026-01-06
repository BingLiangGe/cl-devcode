package com.chenlai.cloud.wms.fee.entity;

import java.math.BigDecimal;
import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 财务费用登记实体类
 * 
 * @author gavinzhou
 */

public class FinFeeList extends AbstractStaticEntity {

	private Integer customerId;

	private Integer tenantId;

	private String branchCode;

	private Integer feeId;

	private String feeName;

	private BigDecimal amount;

	private Integer operatorId;

	private Date operatorTime;

	private String remark;

	/**
	 * 获取 所属客户ID
	 *
	 * @return customerId 所属客户ID
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置 所属客户ID
	 *
	 * @param customerId 所属客户ID
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取 所属租户
	 *
	 * @return tenantId 所属租户
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置 所属租户
	 *
	 * @param tenantId 所属租户
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取 所属仓库
	 *
	 * @return branchCode 所属仓库
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置 所属仓库
	 *
	 * @param branchCode 所属仓库
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取 费用#数据来自pub_fee表
	 *
	 * @return feeId 费用#数据来自pub_fee表
	 */
	public Integer getFeeId() {
		return feeId;
	}

	/**
	 * 设置 费用#数据来自pub_fee表
	 *
	 * @param feeId 费用#数据来自pub_fee表
	 */
	public void setFeeId(Integer feeId) {
		this.feeId = feeId;
	}

	/**
	 * 获取 费用名称#字段是pub_fee表
	 *
	 * @return feeName 费用名称#字段是pub_fee表
	 */
	public String getFeeName() {
		return feeName;
	}

	/**
	 * 设置 费用名称#字段是pub_fee表
	 *
	 * @param feeName 费用名称#字段是pub_fee表
	 */
	public void setFeeName(String feeName) {
		this.feeName = feeName;
	}

	/**
	 * 
	 * 金额
	 *
	 * @return
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * 
	 * 金额
	 *
	 * @param amount
	 */
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	/**
	 * 获取 登记人
	 *
	 * @return operatorId 登记人
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 设置 登记人
	 *
	 * @param operatorId 登记人
	 */
	public void setOperatorId(Integer operatorId) {
		this.operatorId = operatorId;
	}

	/**
	 * 获取 登记时间
	 *
	 * @return operatorTime 登记时间
	 */
	public Date getOperatorTime() {
		return operatorTime;
	}

	/**
	 * 设置 登记时间
	 *
	 * @param operatorTime 登记时间
	 */
	public void setOperatorTime(Date operatorTime) {
		this.operatorTime = operatorTime;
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
}
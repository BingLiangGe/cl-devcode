/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * TODO
 * 
 * @author chenlai0030
 */
public class MaterialRelease extends AbstractStaticEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	private Integer tenantId;

	private String releaseNo;

	private Date releaseDate;

	private Integer materialId;

	private String useofBranch;

	private Integer packs;

	private Integer quantity;

	private double needReceive;

	private Integer receiveState;

	private String startNo;

	private String endNo;

	private String remark;

	private Integer checkExisting;

	private Integer operator;

	private String operateBranch;

	private Date operateTime;

	private Date startOperateTime;

	private Date endOperateTime;

	private List<String> releaseNos;

	private String branchCode;

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getReleaseNo() {
		return releaseNo;
	}

	public void setReleaseNo(String releaseNo) {
		this.releaseNo = releaseNo;
	}

	public Date getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(Date releaseDate) {
		this.releaseDate = releaseDate;
	}

	public Integer getMaterialId() {
		return materialId;
	}

	public void setMaterialId(Integer materialId) {
		this.materialId = materialId;
	}

	public String getUseofBranch() {
		return useofBranch;
	}

	public void setUseofBranch(String useofBranch) {
		this.useofBranch = useofBranch;
	}

	public Integer getPacks() {
		return packs;
	}

	public void setPacks(Integer packs) {
		this.packs = packs;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public double getNeedReceive() {
		return needReceive;
	}

	public void setNeedReceive(double needReceive) {
		this.needReceive = needReceive;
	}

	public Integer getReceiveState() {
		return receiveState;
	}

	public void setReceiveState(Integer receiveState) {
		this.receiveState = receiveState;
	}

	public String getStartNo() {
		return startNo;
	}

	public void setStartNo(String startNo) {
		this.startNo = startNo;
	}

	public String getEndNo() {
		return endNo;
	}

	public void setEndNo(String endNo) {
		this.endNo = endNo;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Integer getCheckExisting() {
		return checkExisting;
	}

	public void setCheckExisting(Integer checkExisting) {
		this.checkExisting = checkExisting;
	}

	public Integer getOperator() {
		return operator;
	}

	public void setOperator(Integer operator) {
		this.operator = operator;
	}

	public String getOperateBranch() {
		return operateBranch;
	}

	public void setOperateBranch(String operateBranch) {
		this.operateBranch = operateBranch;
	}

	public Date getOperateTime() {
		return operateTime;
	}

	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	public List<String> getReleaseNos() {
		return releaseNos;
	}

	public void setReleaseNos(List<String> releaseNos) {
		this.releaseNos = releaseNos;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Date getStartOperateTime() {
		return startOperateTime;
	}

	public void setStartOperateTime(Date startOperateTime) {
		this.startOperateTime = startOperateTime;
	}

	public Date getEndOperateTime() {
		return endOperateTime;
	}

	public void setEndOperateTime(Date endOperateTime) {
		this.endOperateTime = endOperateTime;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.department;

/**
 * 部门
 * 
 * @author lmiky.lin
 */
public class Department {
	private Integer deptId;

	private Integer tenantId;

	private String deptCode;

	private String deptName;

	private String branchCode;

	private Integer parentId;

	private String tel;

	private String chief;

	private String remark;

	/**
	 * 获取deptId#部门ID#自增长
	 *
	 * @return deptId deptId#部门ID#自增长
	 */
	public Integer getDeptId() {
		return deptId;
	}

	/**
	 * 设置deptId#部门ID#自增长
	 * 
	 * @param deptId deptId#部门ID#自增长
	 */
	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	/**
	 * 获取tenantId#租户ID
	 *
	 * @return tenantId tenantId#租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置tenantId#租户ID
	 * 
	 * @param tenantId tenantId#租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取deptCode#部门编号
	 *
	 * @return deptCode deptCode#部门编号
	 */
	public String getDeptCode() {
		return deptCode;
	}

	/**
	 * 设置deptCode#部门编号
	 * 
	 * @param deptCode deptCode#部门编号
	 */
	public void setDeptCode(String deptCode) {
		this.deptCode = deptCode;
	}

	/**
	 * 获取deptName#部门名称
	 *
	 * @return deptName deptName#部门名称
	 */
	public String getDeptName() {
		return deptName;
	}

	/**
	 * 设置deptName#部门名称
	 * 
	 * @param deptName deptName#部门名称
	 */
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	/**
	 * 获取branchCode#所属网点
	 *
	 * @return branchCode branchCode#所属网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置branchCode#所属网点
	 * 
	 * @param branchCode branchCode#所属网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取parentId#上级部门
	 *
	 * @return parentId parentId#上级部门
	 */
	public Integer getParentId() {
		return parentId;
	}

	/**
	 * 设置parentId#上级部门
	 * 
	 * @param parentId parentId#上级部门
	 */
	public void setParentId(Integer parentId) {
		this.parentId = parentId;
	}

	/**
	 * 获取tel#电话#多个号码间用半角逗号隔开，禁存其它符号
	 *
	 * @return tel tel#电话#多个号码间用半角逗号隔开，禁存其它符号
	 */
	public String getTel() {
		return tel;
	}

	/**
	 * 设置tel#电话#多个号码间用半角逗号隔开，禁存其它符号
	 * 
	 * @param tel tel#电话#多个号码间用半角逗号隔开，禁存其它符号
	 */
	public void setTel(String tel) {
		this.tel = tel;
	}

	/**
	 * 获取chief#部门负责人
	 *
	 * @return chief chief#部门负责人
	 */
	public String getChief() {
		return chief;
	}

	/**
	 * 设置chief#部门负责人
	 * 
	 * @param chief chief#部门负责人
	 */
	public void setChief(String chief) {
		this.chief = chief;
	}

	/**
	 * 获取remark#备注
	 *
	 * @return remark remark#备注
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置remark#备注
	 * 
	 * @param remark remark#备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

}

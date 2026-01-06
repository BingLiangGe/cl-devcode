/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.permission.function.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 角色实体
 * 
 * @author swing.luo
 */
public class Role extends AbstractStaticEntity {

	private static final long serialVersionUID = -397929825762286765L;

	private Integer tenantId;

	private String branchCode;

	private Integer roleId;

	private String roleName;

	private String remark;

	private java.util.Date createtime;

	private Integer state;

	private Integer creator;

	private Integer delFlag;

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
	 * 获取网点编号
	 *
	 * @return branchCode 网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置网点编号
	 *
	 * @param branchCode 网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取角色id
	 *
	 * @return roleId 角色id
	 */
	public Integer getRoleId() {
		return roleId;
	}

	/**
	 * 设置角色id
	 *
	 * @param roleId 角色id
	 */
	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}

	/**
	 * 获取角色名称
	 *
	 * @return roleName 角色名称
	 */
	public String getRoleName() {
		return roleName;
	}

	/**
	 * 设置角色名称
	 *
	 * @param roleName 角色名称
	 */
	public void setRoleName(String roleName) {
		this.roleName = roleName;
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
	 * 获取创建时间
	 *
	 * @return createtime 创建时间
	 */
	public java.util.Date getCreatetime() {
		return createtime;
	}

	/**
	 * 设置创建时间
	 *
	 * @param createtime 创建时间
	 */
	public void setCreatetime(java.util.Date createtime) {
		this.createtime = createtime;
	}

	/**
	 * 获取状态 1=可用，0=禁用
	 *
	 * @return state 状态 1=可用，0=禁用
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置状态 1=可用，0=禁用
	 *
	 * @param state 状态 1=可用，0=禁用
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取创建人
	 *
	 * @return createby 创建人
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置创建人
	 *
	 * @param createby 创建人
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 获取删除状态0=未删除，1=已删除
	 *
	 * @return delFlag 删除状态0=未删除，1=已删除
	 */
	public Integer getDelFlag() {
		return delFlag;
	}

	/**
	 * 设置删除状态0=未删除，1=已删除
	 *
	 * @param delFlag 删除状态0=未删除，1=已删除
	 */
	public void setDelFlag(Integer delFlag) {
		this.delFlag = delFlag;
	}
}

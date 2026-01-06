/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.staff.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 员工实体
 * 
 * @author swing.luo
 */
public class Staff extends AbstractStaticEntity {

	private static final long serialVersionUID = 5485724348279364961L;

	private Integer staffId;

	private Integer tenantId;

	private String staffCode;

	private String staffName;

	private Integer staffTypeId;

	private Integer sex;

	private java.util.Date birthday;

	private String branchCode;

	private Integer deptId;

	private String mobile;

	private Integer positionId;

	private String domiciledArea;

	private String address;

	private String idNumber;

	private String pdaPwd;

	private String emergencyContactor;

	private String emergencyContactTel;

	private String remark;

	private Integer state;

	private String pushAccount;

	private String roleName;

	private Integer updated;

	/**
	 * 获取员工ID#自增长
	 *
	 * @return staffId 员工ID#自增长
	 */
	public Integer getStaffId() {
		return staffId;
	}

	/**
	 * 设置员工ID#自增长
	 *
	 * @param staffId 员工ID#自增长
	 */
	public void setStaffId(Integer staffId) {
		this.staffId = staffId;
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
	 * 获取员工编号
	 *
	 * @return staffCode 员工编号
	 */
	public String getStaffCode() {
		return staffCode;
	}

	/**
	 * 设置员工编号
	 *
	 * @param staffCode 员工编号
	 */
	public void setStaffCode(String staffCode) {
		this.staffCode = staffCode;
	}

	/**
	 * 获取员工姓名
	 *
	 * @return staffName 员工姓名
	 */
	public String getStaffName() {
		return staffName;
	}

	/**
	 * 设置员工姓名
	 *
	 * @param staffName 员工姓名
	 */
	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	/**
	 * 获取员工类型
	 *
	 * @return staffTypeId 员工类型
	 */
	public Integer getStaffTypeId() {
		return staffTypeId;
	}

	/**
	 * 设置员工类型
	 *
	 * @param staffTypeId 员工类型
	 */
	public void setStaffTypeId(Integer staffTypeId) {
		this.staffTypeId = staffTypeId;
	}

	/**
	 * 获取性别#可选值：1-男； 2-女； 0-未知
	 *
	 * @return sex 性别#可选值：1-男； 2-女； 0-未知
	 */
	public Integer getSex() {
		return sex;
	}

	/**
	 * 设置性别#可选值：1-男； 2-女； 0-未知
	 *
	 * @param sex 性别#可选值：1-男； 2-女； 0-未知
	 */
	public void setSex(Integer sex) {
		this.sex = sex;
	}

	/**
	 * 获取出生年月#格式为yyyy-mm-dd，默认sysdate
	 *
	 * @return birthday 出生年月#格式为yyyy-mm-dd，默认sysdate
	 */
	public java.util.Date getBirthday() {
		return birthday;
	}

	/**
	 * 设置出生年月#格式为yyyy-mm-dd，默认sysdate
	 *
	 * @param birthday 出生年月#格式为yyyy-mm-dd，默认sysdate
	 */
	public void setBirthday(java.util.Date birthday) {
		this.birthday = birthday;
	}

	/**
	 * 获取所属网点
	 *
	 * @return branchCode 所属网点
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置所属网点
	 *
	 * @param branchCode 所属网点
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取所属部门
	 *
	 * @return deptId 所属部门
	 */
	public Integer getDeptId() {
		return deptId;
	}

	/**
	 * 设置所属部门
	 *
	 * @param deptId 所属部门
	 */
	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	/**
	 * 获取手机
	 *
	 * @return mobile 手机
	 */
	public String getMobile() {
		return mobile;
	}

	/**
	 * 设置手机
	 *
	 * @param mobile 手机
	 */
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	/**
	 * 获取职位
	 *
	 * @return positionId 职位
	 */
	public Integer getPositionId() {
		return positionId;
	}

	/**
	 * 设置职位
	 *
	 * @param positionId 职位
	 */
	public void setPositionId(Integer positionId) {
		this.positionId = positionId;
	}

	/**
	 * 获取户籍所在地#源自公司区域表，到“区/县”一级
	 *
	 * @return domiciledArea 户籍所在地#源自公司区域表，到“区/县”一级
	 */
	public String getDomiciledArea() {
		return domiciledArea;
	}

	/**
	 * 设置户籍所在地#源自公司区域表，到“区/县”一级
	 *
	 * @param domiciledArea 户籍所在地#源自公司区域表，到“区/县”一级
	 */
	public void setDomiciledArea(String domiciledArea) {
		this.domiciledArea = domiciledArea;
	}

	/**
	 * 获取详细地址#区域下的详细地址
	 *
	 * @return address 详细地址#区域下的详细地址
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * 设置详细地址#区域下的详细地址
	 *
	 * @param address 详细地址#区域下的详细地址
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * 获取身份证号
	 *
	 * @return idNumber 身份证号
	 */
	public String getIdNumber() {
		return idNumber;
	}

	/**
	 * 设置身份证号
	 *
	 * @param idNumber 身份证号
	 */
	public void setIdNumber(String idNumber) {
		this.idNumber = idNumber;
	}

	/**
	 * 获取PDA密码
	 *
	 * @return pdaPwd PDA密码
	 */
	public String getPdaPwd() {
		return pdaPwd;
	}

	/**
	 * 设置PDA密码
	 *
	 * @param pdaPwd PDA密码
	 */
	public void setPdaPwd(String pdaPwd) {
		this.pdaPwd = pdaPwd;
	}

	/**
	 * 获取紧急联系人
	 *
	 * @return emergencyContactor 紧急联系人
	 */
	public String getEmergencyContactor() {
		return emergencyContactor;
	}

	/**
	 * 设置紧急联系人
	 *
	 * @param emergencyContactor 紧急联系人
	 */
	public void setEmergencyContactor(String emergencyContactor) {
		this.emergencyContactor = emergencyContactor;
	}

	/**
	 * 获取紧急联系人电话#多个号码间用半角逗号隔开，禁存其它符号
	 *
	 * @return emergencyContactTel 紧急联系人电话#多个号码间用半角逗号隔开，禁存其它符号
	 */
	public String getEmergencyContactTel() {
		return emergencyContactTel;
	}

	/**
	 * 设置紧急联系人电话#多个号码间用半角逗号隔开，禁存其它符号
	 *
	 * @param emergencyContactTel 紧急联系人电话#多个号码间用半角逗号隔开，禁存其它符号
	 */
	public void setEmergencyContactTel(String emergencyContactTel) {
		this.emergencyContactTel = emergencyContactTel;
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
	 * 获取状态#可选值：1-在职；0-离职；2-休假
	 *
	 * @return state 状态#可选值：1-在职；0-离职；2-休假
	 */
	public Integer getState() {
		return state;
	}

	/**
	 * 设置状态#可选值：1-在职；0-离职；2-休假
	 *
	 * @param state 状态#可选值：1-在职；0-离职；2-休假
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取APP云推送唯一值
	 *
	 * @return pushaccount APP云推送唯一值
	 */
	public String getPushAccount() {
		return pushAccount;
	}

	/**
	 * 设置APP云推送唯一值
	 *
	 * @param pushaccount APP云推送唯一值
	 */
	public void setPushAccount(String pushAccount) {
		this.pushAccount = pushAccount;
	}

	/**
	 * 获取角色名称，如果空代表没有任何权限
	 *
	 * @return rolename 角色名称，如果空代表没有任何权限
	 */
	public String getRoleName() {
		return roleName;
	}

	/**
	 * 设置角色名称，如果空代表没有任何权限
	 *
	 * @param rolename 角色名称，如果空代表没有任何权限
	 */
	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	/**
	 * 获取该记录是否可更新
	 *
	 * @return updated 该记录是否可更新
	 */
	public Integer getUpdated() {
		return updated;
	}

	/**
	 * 设置该记录是否可更新
	 *
	 * @param updated 该记录是否可更新
	 */
	public void setUpdated(Integer updated) {
		this.updated = updated;
	}
}

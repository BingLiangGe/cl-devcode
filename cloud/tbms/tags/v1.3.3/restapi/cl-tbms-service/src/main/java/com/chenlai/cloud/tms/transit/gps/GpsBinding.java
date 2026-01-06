/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.gps;

import java.util.Date;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * GPS绑定设置实体
 * 
 * @author Henry.liu
 */
public class GpsBinding extends AbstractStaticEntity {

	private static final long serialVersionUID = -7366831598033290244L;

	private Integer gpsBindingId;

	private Integer tenantId;

	private String vehicleNo;

	private Integer vehicleTypeId;

	private String vehicleTypeName;

	private String contactor;

	private String tel;

	private String gpsNo;

	private String gpsInterface;

	private String remark;

	private Integer creator;

	private Date createTime;

	private Integer getInterval;

	/**
	 * #读取间隔#单位分钟，指每多少分钟读取一次 获取[getInterval]
	 *
	 * @return getInterval [getInterval]
	 */
	public Integer getGetInterval() {
		return getInterval;
	}

	/**
	 * #读取间隔#单位分钟，指每多少分钟读取一次 设置[getInterval]
	 * 
	 * @param getInterval [getInterval]
	 */
	public void setGetInterval(Integer getInterval) {
		this.getInterval = getInterval;
	}

	/**
	 * 获取GSP绑定设置自增长ID
	 *
	 * @return gpsBindingId GSP绑定设置自增长ID
	 */
	public Integer getGpsBindingId() {
		return gpsBindingId;
	}

	/**
	 * 设置GSP绑定设置自增长ID
	 * 
	 * @param gpsBindingId GSP绑定设置自增长ID
	 */
	public void setGpsBindingId(Integer gpsBindingId) {
		this.gpsBindingId = gpsBindingId;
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
	 * 获取车牌号码
	 *
	 * @return vehicleno 车牌号码
	 */
	public String getVehicleNo() {
		return vehicleNo;
	}

	/**
	 * 设置车牌号码
	 * 
	 * @param vehicleno 车牌号码
	 */
	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}

	/**
	 * 获取车辆类型ID
	 *
	 * @return vehicleTypeId 车辆类型ID
	 */
	public Integer getVehicleTypeId() {
		return vehicleTypeId;
	}

	/**
	 * 设置车辆类型ID
	 * 
	 * @param vehicleTypeId 车辆类型ID
	 */
	public void setVehicleTypeId(Integer vehicleTypeId) {
		this.vehicleTypeId = vehicleTypeId;
	}

	/**
	 * 获取车辆类型
	 *
	 * @return vehicleTypeName 车辆类型
	 */
	public String getVehicleTypeName() {
		return vehicleTypeName;
	}

	/**
	 * 设置车辆类型
	 * 
	 * @param vehicleTypeName 车辆类型
	 */
	public void setVehicleTypeName(String vehicleTypeName) {
		this.vehicleTypeName = vehicleTypeName;
	}

	/**
	 * 获取联系人
	 *
	 * @return contactor 联系人
	 */
	public String getContactor() {
		return contactor;
	}

	/**
	 * 设置联系人
	 * 
	 * @param contactor 联系人
	 */
	public void setContactor(String contactor) {
		this.contactor = contactor;
	}

	/**
	 * 获取联系电话
	 *
	 * @return tel 联系电话
	 */
	public String getTel() {
		return tel;
	}

	/**
	 * 设置联系电话
	 * 
	 * @param tel 联系电话
	 */
	public void setTel(String tel) {
		this.tel = tel;
	}

	/**
	 * 获取gps编号
	 *
	 * @return gpsNo gps编号
	 */
	public String getGpsNo() {
		return gpsNo;
	}

	/**
	 * 设置gps编号
	 * 
	 * @param gpsNo gps编号
	 */
	public void setGpsNo(String gpsNo) {
		this.gpsNo = gpsNo;
	}

	/**
	 * 获取接口地址
	 *
	 * @return gpsInterface 接口地址
	 */
	public String getGpsInterface() {
		return gpsInterface;
	}

	/**
	 * 设置接口地址
	 * 
	 * @param gpsInterface 接口地址
	 */
	public void setGpsInterface(String gpsInterface) {
		this.gpsInterface = gpsInterface;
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
	 * 获取创建人
	 *
	 * @return creator 创建人
	 */
	public Integer getCreator() {
		return creator;
	}

	/**
	 * 设置创建人
	 * 
	 * @param creator 创建人
	 */
	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	/**
	 * 获取创建时间
	 *
	 * @return createTime 创建时间
	 */
	public Date getCreateTime() {
		return createTime;
	}

	/**
	 * 设置创建时间
	 * 
	 * @param createTime 创建时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	@Override
	public String toString() {
		return "GpsBinding [gpsBindingId=" + gpsBindingId + ", tenantId=" + tenantId + ", vehicleNo=" + vehicleNo + ", vehicleTypeId="
				+ vehicleTypeId + ", contactor=" + contactor + ", tel=" + tel + ", gpsNo=" + gpsNo + ", gpsInterface=" + gpsInterface + ", remark="
				+ remark + ", creator=" + creator + ", createTime=" + createTime + "]";
	}

}

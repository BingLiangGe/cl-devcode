/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.stowage.topeerorder;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;
import com.chenlai.cloud.tms.stowage.topeerorderdetail.ToPeerOrderDetail;

/**
 * 转同行实体类
 * 
 * @author Summer.Wu
 */

public class ToPeerOrder extends AbstractStaticEntity {

	private static final long serialVersionUID = 1280352609527909688L;

	private Integer tenantId;

	private String toPeerOrderNo;

	private String peerBranchCode;

	private Integer vehicleSupplierId;

	private String vehicleSupplier;

	private String vehicleNo;

	private String contactor;

	private String tel;

	private Double totalFreight;

	private Date etd;

	private Date eta;

	private Integer creator;

	private Date createTime;

	private String branchCode;

	private List<ToPeerOrderDetail> topeerorderdetail;

	private String wayBillNo;

	private List<String> allBillNos;

	private String queryType;

	/*****************************************************************/
	/**
	 * 获取公司ID
	 *
	 * @return tenantId 公司ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置公司ID
	 * 
	 * @param tenantId 公司ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取转同行单号
	 *
	 * @return toPeerOrderNo 转同行单号
	 */
	public String getToPeerOrderNo() {
		return toPeerOrderNo;
	}

	/**
	 * 设置转同行单号
	 * 
	 * @param toPeerOrderNo 转同行单号
	 */
	public void setToPeerOrderNo(String toPeerOrderNo) {
		this.toPeerOrderNo = toPeerOrderNo;
	}

	/**
	 * 获取同行网点编号
	 *
	 * @return peerBranchCode 同行网点编号
	 */
	public String getPeerBranchCode() {
		return peerBranchCode;
	}

	/**
	 * 设置同行网点编号
	 * 
	 * @param peerBranchCode 同行网点编号
	 */
	public void setPeerBranchCode(String peerBranchCode) {
		this.peerBranchCode = peerBranchCode;
	}

	/**
	 * 获取车辆供应商ID
	 *
	 * @return vehicleSupplierId 车辆供应商ID
	 */
	public Integer getVehicleSupplierId() {
		return vehicleSupplierId;
	}

	/**
	 * 设置车辆供应商ID
	 * 
	 * @param vehicleSupplierId 车辆供应商ID
	 */
	public void setVehicleSupplierId(Integer vehicleSupplierId) {
		this.vehicleSupplierId = vehicleSupplierId;
	}

	/**
	 * 获取车辆供应商名称
	 *
	 * @return vehicleSupplier 车辆供应商名称
	 */
	public String getVehicleSupplier() {
		return vehicleSupplier;
	}

	/**
	 * 设置车辆供应商名称
	 * 
	 * @param vehicleSupplier 车辆供应商名称
	 */
	public void setVehicleSupplier(String vehicleSupplier) {
		this.vehicleSupplier = vehicleSupplier;
	}

	/**
	 * 获取车牌号
	 *
	 * @return vehicleNo 车牌号
	 */
	public String getVehicleNo() {
		return vehicleNo;
	}

	/**
	 * 设置车牌号
	 * 
	 * @param vehicleNo 车牌号
	 */
	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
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
	 * 获取联系人电话
	 *
	 * @return tel 联系人电话
	 */
	public String getTel() {
		return tel;
	}

	/**
	 * 设置联系人电话
	 * 
	 * @param tel 联系人电话
	 */
	public void setTel(String tel) {
		this.tel = tel;
	}

	/**
	 * 获取运输费
	 *
	 * @return totalFreight 运输费
	 */
	public Double getTotalFreight() {
		return totalFreight;
	}

	/**
	 * 设置运输费
	 * 
	 * @param totalFreight 运输费
	 */
	public void setTotalFreight(Double totalFreight) {
		this.totalFreight = totalFreight;
	}

	/**
	 * 获取发车时间
	 *
	 * @return etd 发车时间
	 */
	public Date getEtd() {
		return etd;
	}

	/**
	 * 设置发车时间
	 * 
	 * @param etd 发车时间
	 */
	public void setEtd(Date etd) {
		this.etd = etd;
	}

	/**
	 * 获取到达时间
	 *
	 * @return eta 到达时间
	 */
	public Date getEta() {
		return eta;
	}

	/**
	 * 设置到达时间
	 * 
	 * @param eta 到达时间
	 */
	public void setEta(Date eta) {
		this.eta = eta;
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

	/**
	 * 获取操作网点编号
	 *
	 * @return branchCode 操作网点编号
	 */
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * 设置操作网点编号
	 * 
	 * @param branchCode 操作网点编号
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * 获取转同行明细
	 *
	 * @return topeerorderdetail 转同行明细
	 */
	public List<ToPeerOrderDetail> getTopeerorderdetail() {
		return topeerorderdetail;
	}

	/**
	 * 设置转同行明细
	 * 
	 * @param topeerorderdetail 转同行明细
	 */
	public void setTopeerorderdetail(List<ToPeerOrderDetail> topeerorderdetail) {
		this.topeerorderdetail = topeerorderdetail;
	}

	/**
	 * 获取单号集合
	 *
	 * @return allBillNos 单号集合
	 */
	public List<String> getAllBillNos() {
		return allBillNos;
	}

	/**
	 * 设置单号集合
	 * 
	 * @param allBillNos 单号集合
	 */
	public void setAllBillNos(List<String> allBillNos) {
		this.allBillNos = allBillNos;
	}

	/**
	 * 获取运单编号
	 *
	 * @return wayBillNo 运单编号
	 */
	public String getWayBillNo() {
		return wayBillNo;
	}

	/**
	 * 设置运单编号
	 * 
	 * @param wayBillNo 运单编号
	 */
	public void setWayBillNo(String wayBillNo) {
		this.wayBillNo = wayBillNo;
	}

	/**
	 * 获取单号类型
	 *
	 * @return queryType 单号类型
	 */
	public String getQueryType() {
		return queryType;
	}

	/**
	 * 设置单号类型
	 * 
	 * @param queryType 单号类型
	 */
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}
}

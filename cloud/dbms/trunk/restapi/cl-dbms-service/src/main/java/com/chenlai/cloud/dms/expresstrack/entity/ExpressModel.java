package com.chenlai.cloud.dms.expresstrack.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 快件信息
 */
public class ExpressModel extends AbstractStaticEntity {

	private static final long serialVersionUID = 1L;

	private String scanType;

	private String scanDate;

	private String address;

	private String orderNo;

	/*
	 * 上一站 下一站
	 */
	private String preOrNextStation;

	/*
	 * 签收人
	 */
	private String signName;

	/*
	 * 图片签收（地址）
	 */
	private String photograph;

	public String getScanType() {
		return scanType;
	}

	public void setScanType(String scanType) {
		this.scanType = scanType;
	}

	public String getScanDate() {
		return scanDate;
	}

	public void setScanDate(String scanDate) {
		this.scanDate = scanDate;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPreOrNextStation() {
		return preOrNextStation;
	}

	public void setPreOrNextStation(String preOrNextStation) {
		this.preOrNextStation = preOrNextStation;
	}

	public String getSignName() {
		return signName;
	}

	public void setSignName(String signName) {
		this.signName = signName;
	}

	public String getPhotograph() {
		return photograph;
	}

	public void setPhotograph(String photograph) {
		this.photograph = photograph;
	}

	public String getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

}

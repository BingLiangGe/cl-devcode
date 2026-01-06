package com.chenlai.cloud.ems.exportscan;

import com.chenlai.cloud.ems.entity.AbstractStaticEntity;

/**
 * 扫描字段显示类
 */
public class ExportScanModel extends AbstractStaticEntity {

	/**
	 * 唯一标示
	 */
	private int id;

	/**
	 * 运单号
	 */
	private String bill;

	/**
	 * 扫描类型
	 */
	private String type;

	/**
	 * PDA编号
	 */
	private String snNumber;

	/**
	 * 扫描业务员
	 */
	private String userName;

	/**
	 * 扫描站点
	 */
	private String siteName;

	/**
	 * 扫描时间
	 */
	private String dateTime;

	/**
	 * 状态
	 */
	private String scanType;

	/**
	 * 错误信息
	 */
	private String comments;

	/**
	 * 状态
	 * 
	 * @author demo
	 */
	private int status;

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getScanType() {
		return scanType;
	}

	public void setScanType(String scanType) {
		this.scanType = scanType;
	}

	public String getBill() {
		return bill;
	}

	public void setBill(String bill) {
		this.bill = bill;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getSnNumber() {
		return snNumber;
	}

	public void setSnNumber(String snNumber) {
		this.snNumber = snNumber;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getDateTime() {
		return dateTime;
	}

	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}

}

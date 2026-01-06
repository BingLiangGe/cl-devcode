package com.chenlai.cloud.ems.express;

/**
 * 快件信息
 */
public class ExpressModel {

	/**
	 * 状态：收件、发件、到件
	 */
	private String status;
	/**
	 * 到达时间
	 */
	private String acceptTime;
	/**
	 * 到达地点
	 */
	private String acceptAddress;
	/**
	 * 快件描述
	 */
	private String remark;
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getAcceptTime() {
		return acceptTime;
	}
	public void setAcceptTime(String acceptTime) {
		this.acceptTime = acceptTime;
	}
	public String getAcceptAddress() {
		return acceptAddress;
	}
	public void setAcceptAddress(String acceptAddress) {
		this.acceptAddress = acceptAddress;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	
}


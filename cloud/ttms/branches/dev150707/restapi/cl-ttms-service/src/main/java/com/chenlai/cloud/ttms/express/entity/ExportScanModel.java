package com.chenlai.cloud.ttms.express.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;


/**
 * 扫描字段显示类
 */
public class ExportScanModel extends AbstractStaticEntity{
	private static final long serialVersionUID = -8284499797357150505L;
	private int id;
	private String orderNo;
	private String scanType;
	private String snNumber;
	private String userName;
	private String siteName;
	private String dateTime;
	private String comments;
	private Integer tenantId;
	private int status;
    private String businessType;
    private String branchCode;
    /**
     * 获取业务类型
     * @return
     */
	public String getBusinessType() {
		return businessType;
	}
    /**
     * 设置业务类型 
     * @param businessType
     */
	public void setBusinessType(String businessType) {
		this.businessType = businessType;
	}
	/**
	 * 获取状态
	 * @author demo
	 */
	public int getStatus() {
		return status;
	}
	/**
	 * 设置状态
	 * @author demo
	 */
	public void setStatus(int status) {
		this.status = status;
	}
	/**
	 * 获取唯一标示
	 */
	public int getId() {
		return id;
	}
	/**
	 * 设置唯一标示
	 */
	public void setId(int id) {
		this.id = id;
	}
	/**
	 * 获取错误信息
	 */
	public String getComments() {
		return comments;
	}
	/**
	 * 设置错误信息
	 */
	public void setComments(String comments) {
		this.comments = comments;
	}
	/**
	 *  获取扫描类型
	 */
	public String getScanType() {
		return scanType;
	}
	/**
	 *  设置扫描类型
	 */
	public void setScanType(String scanType) {
		this.scanType = scanType;
	}
	/**
	 * 获取单号
	 */
	public String getOrderNo() {
		return orderNo;
	}
	/**
	 * 设置单号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}
	
	/**
	 * 获取PDA编号
	 */
	public String getSnNumber() {
		return snNumber;
	}

	/**
	 * 获取租户id
	 * @return
	 */
	public Integer getTenantId() {
		return tenantId;
	}
	/**
	 * 设置租户id
	 * @param tenantId
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}
	/**
	 * 设置PDA编号
	 */
	public void setSnNumber(String snNumber) {
		this.snNumber = snNumber;
	}
	/**
	 * 获取扫描业务员
	 */
	public String getUserName() {
		return userName;
	}
	/**
	 * 设置扫描业务员
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}
	/**
	 * 设置扫描站点
	 */
	public String getSiteName() {
		return siteName;
	}
	/**
	 * 获取扫描站点
	 */
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	/**
	 * 获取扫描时间
	 */
	public String getDateTime() {
		return dateTime;
	}
	
	/**
	 * 设置扫描时间
	 */
	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}
	/**
	 * 获取网点编号
	 * @return
	 */
	public String getBranchCode() {
		return branchCode;
	}
	/**
	 * 设置网点编号
	 * @param branchCode
	 */
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}
	
	
}


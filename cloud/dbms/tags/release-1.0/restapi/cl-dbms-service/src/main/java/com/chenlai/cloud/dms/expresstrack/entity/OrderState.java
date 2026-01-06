package com.chenlai.cloud.dms.expresstrack.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

public class OrderState extends AbstractStaticEntity implements Comparable<OrderState> {

	private static final long serialVersionUID = 1L;

	private String orderNo;

	private Date orderTime;

	private String creator;

	private Date scanDate;

	private String scanType;

	private String siteCode;

	private String preOrNextStation;

	private String siteOperator;

	private String signName;

	private Date createDate;

	private String state;

	private Date bookTime;

	private String bookBranchCode;

	private Integer troubleTypeId;

	private List<OrderState> orderDetailStates = new ArrayList<OrderState>();

	/**
	 * 获取订单编号
	 *
	 * @return orderNo 订单编号
	 */
	public String getOrderNo() {
		return orderNo;
	}

	/**
	 * 设置订单编号
	 *
	 * @param orderNo 订单编号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * 获取订单时间
	 *
	 * @return orderTime 订单时间
	 */
	public Date getOrderTime() {
		return orderTime;
	}

	/**
	 * 设置订单时间
	 *
	 * @param orderTime 订单时间
	 */
	public void setOrderTime(Date orderTime) {
		this.orderTime = orderTime;
	}

	/**
	 * 获取订单操作人
	 *
	 * @return creator 订单操作人
	 */
	public String getCreator() {
		return creator;
	}

	/**
	 * 设置订单操作人
	 *
	 * @param creator 订单操作人
	 */
	public void setCreator(String creator) {
		this.creator = creator;
	}

	/**
	 * 获取扫描时间
	 *
	 * @return scanDate 扫描时间
	 */
	public Date getScanDate() {
		return scanDate;
	}

	/**
	 * 设置扫描时间
	 *
	 * @param scanDate 扫描时间
	 */
	public void setScanDate(Date scanDate) {
		this.scanDate = scanDate;
	}

	/**
	 * 获取扫描类型
	 *
	 * @return scanType 扫描类型
	 */
	public String getScanType() {
		return scanType;
	}

	/**
	 * 设置扫描类型
	 *
	 * @param scanType 扫描类型
	 */
	public void setScanType(String scanType) {
		this.scanType = scanType;
	}

	/**
	 * 获取扫描网点编号
	 *
	 * @return siteCode 扫描网点编号
	 */
	public String getSiteCode() {
		return siteCode;
	}

	/**
	 * 设置扫描网点编号
	 *
	 * @param siteCode 扫描网点编号
	 */
	public void setSiteCode(String siteCode) {
		this.siteCode = siteCode;
	}

	/**
	 * 获取上一站或下一站
	 *
	 * @return preOrNextStation 上一站或下一站
	 */
	public String getPreOrNextStation() {
		return preOrNextStation;
	}

	/**
	 * 设置上一站或下一站
	 *
	 * @param preOrNextStation 上一站或下一站
	 */
	public void setPreOrNextStation(String preOrNextStation) {
		this.preOrNextStation = preOrNextStation;
	}

	/**
	 * 获取扫描员
	 *
	 * @return siteOperator 扫描员
	 */
	public String getSiteOperator() {
		return siteOperator;
	}

	/**
	 * 设置扫描员
	 *
	 * @param siteOperator 扫描员
	 */
	public void setSiteOperator(String siteOperator) {
		this.siteOperator = siteOperator;
	}

	/**
	 * 获取签收人
	 *
	 * @return signName 签收人
	 */
	public String getSignName() {
		return signName;
	}

	/**
	 * 设置签收人
	 *
	 * @param signName 签收人
	 */
	public void setSignName(String signName) {
		this.signName = signName;
	}

	/**
	 * 获取签收时间
	 *
	 * @return createDate 签收时间
	 */
	public Date getCreateDate() {
		return createDate;
	}

	/**
	 * 设置签收时间
	 *
	 * @param createDate 签收时间
	 */
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	/**
	 * 获取当前状态信息
	 *
	 * @return state 当前状态信息
	 */
	public String getState() {
		return state;
	}

	/**
	 * 设置当前状态信息
	 *
	 * @param state 当前状态信息
	 */
	public void setState(String state) {
		this.state = state;
	}

	/**
	 * 获取问题件登记时间
	 *
	 * @return bookTime 问题件登记时间
	 */
	public Date getBookTime() {
		return bookTime;
	}

	/**
	 * 设置问题件登记时间
	 *
	 * @param bookTime 问题件登记时间
	 */
	public void setBookTime(Date bookTime) {
		this.bookTime = bookTime;
	}

	/**
	 * 获取问题件登记网点编号
	 *
	 * @return bookBranchCode 问题件登记网点编号
	 */
	public String getBookBranchCode() {
		return bookBranchCode;
	}

	/**
	 * 设置问题件登记网点编号
	 *
	 * @param bookBranchCode 问题件登记网点编号
	 */
	public void setBookBranchCode(String bookBranchCode) {
		this.bookBranchCode = bookBranchCode;
	}

	/**
	 * 获取问题件问题类型id
	 *
	 * @return troubleTypeId 问题件类型id
	 */
	public Integer getTroubleTypeId() {
		return troubleTypeId;
	}

	/**
	 * 设置问题件问题类型id
	 *
	 * @param troubleTypeId 问题件类型id
	 */
	public void setTroubleTypeId(Integer troubleTypeId) {
		this.troubleTypeId = troubleTypeId;
	}

	/**
	 * 获取订单状态详细信息
	 *
	 * @return orderDetailStates [orderDetailStates]
	 */
	public List<OrderState> getOrderDetailStates() {
		return orderDetailStates;
	}

	/**
	 * 设置订单状态详细信息
	 * 
	 * @param orderDetailStates [orderDetailStates]
	 */
	public void setOrderDetailStates(List<OrderState> orderDetailStates) {
		this.orderDetailStates = orderDetailStates;
	}

	@Override
	public int compareTo(OrderState o) {
		// TODO Auto-generated method stub
		if (o != null) {
			if (this.getScanDate() != null && o.getScanDate() != null) {
				if (this.getScanDate().getTime() > o.getScanDate().getTime()) {
					return 1;
				} else if (this.getScanDate().getTime() == o.getScanDate().getTime()) {
					return 0;
				}
			} else {
				return -1;
			}
		}
		return -1;
	}

}

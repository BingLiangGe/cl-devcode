/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.business.entity;

/**
 * 操作记录登记转换字段实体类
 * 
 * @author lance.lin
 */
public class OperationRecordsTDZH {

	private String p1;

	private String p2;

	private String p3;

	private String p4;

	private String p5;

	private String p6;

	private String p7;

	private String p8;

	private String p9;

	/**
	 * 
	 * OperationRecordsTDZH Constructor. 构造函数
	 *
	 */
	public OperationRecordsTDZH() {
		super();
	}

	/**
	 * 
	 * OperationRecordsTDZH Constructor 天地纵横实体类构造函数,用户将本地对象转换
	 *
	 * @param operationRecords 本地操作记录对象
	 */
	public OperationRecordsTDZH(OperationRecords operationRecords) {
		super();
		this.p1 = operationRecords.getBillCode();
		this.p2 = operationRecords.getOperation();
		this.p3 = operationRecords.getSignSite();
		this.p4 = operationRecords.getLnSite();
		this.p5 = operationRecords.getStakeholderId();
		this.p6 = operationRecords.getSignerId();
		this.p7 = operationRecords.getSignTime();
		this.p8 = operationRecords.getRemarks();
		this.p9 = operationRecords.getVehiclelogo();
	}

	/**
	 * 获取运单编号
	 *
	 * @return p1 运单编号
	 */
	public String getP1() {
		return p1;
	}

	/**
	 * 设置运单编号
	 *
	 * @param p1 运单编号
	 */
	public void setP1(String p1) {
		this.p1 = p1;
	}

	/**
	 * 获取操作编号(119)
	 *
	 * @return p2 操作编号(119)
	 */
	public String getP2() {
		return p2;
	}

	/**
	 * 设置操作编号(119)
	 *
	 * @param p2 操作编号(119)
	 */
	public void setP2(String p2) {
		this.p2 = p2;
	}

	/**
	 * 获取登记网点编号
	 *
	 * @return p3 登记网点编号
	 */
	public String getP3() {
		return p3;
	}

	/**
	 * 设置登记网点编号
	 *
	 * @param p3 登记网点编号
	 */
	public void setP3(String p3) {
		this.p3 = p3;
	}

	/**
	 * 获取上/下一网点编号
	 *
	 * @return p4 上/下一网点编号
	 */
	public String getP4() {
		return p4;
	}

	/**
	 * 设置上/下一网点编号
	 *
	 * @param p4 上/下一网点编号
	 */
	public void setP4(String p4) {
		this.p4 = p4;
	}

	/**
	 * 获取相关人员ID(派送登记记录派送员,其他为空值或当前用户)
	 *
	 * @return p5 相关人员ID(派送登记记录派送员,其他为空值或当前用户)
	 */
	public String getP5() {
		return p5;
	}

	/**
	 * 设置相关人员ID(派送登记记录派送员,其他为空值或当前用户)
	 *
	 * @param p5 相关人员ID(派送登记记录派送员,其他为空值或当前用户)
	 */
	public void setP5(String p5) {
		this.p5 = p5;
	}

	/**
	 * 获取登记员ID
	 *
	 * @return p6 登记员ID
	 */
	public String getP6() {
		return p6;
	}

	/**
	 * 设置登记员ID
	 *
	 * @param p6 登记员ID
	 */
	public void setP6(String p6) {
		this.p6 = p6;
	}

	/**
	 * 获取登记时间
	 *
	 * @return p7 登记时间
	 */
	public String getP7() {
		return p7;
	}

	/**
	 * 设置登记时间
	 *
	 * @param p7 登记时间
	 */
	public void setP7(String p7) {
		this.p7 = p7;
	}

	/**
	 * 获取备注
	 *
	 * @return p8 备注
	 */
	public String getP8() {
		return p8;
	}

	/**
	 * 设置备注
	 *
	 * @param p8 备注
	 */
	public void setP8(String p8) {
		this.p8 = p8;
	}

	/**
	 * 获取车标号(02 07 时传入车标号,其他情况传空值)
	 *
	 * @return p9 车标号(02 07 时传入车标号,其他情况传空值)
	 */
	public String getP9() {
		return p9;
	}

	/**
	 * 设置车标号(02 07 时传入车标号,其他情况传空值)
	 *
	 * @param p9 车标号(02 07 时传入车标号,其他情况传空值)
	 */
	public void setP9(String p9) {
		this.p9 = p9;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.business.entity;

/**
 * TODO
 * 
 * @author infi.wang
 */
/**
 *  TODO
 * 
 * @author infi.wang	
 */
/**
 * TODO
 * 
 * @author infi.wang
 */
public class WaybillTDZH {

	private String p1;

	private String p2;

	private String p3;

	private String p4;

	private String p5;

	private String p6;

	private String p7;

	private String p8;

	private String p9;

	private String p10;

	private String p11;

	private String p12;

	private String p13;

	private String p14;

	private String p15;

	private String p16;

	private String p17;

	private String p18;

	private String p19;

	private String p20;

	private String p21;

	private String p22;

	private String p23;

	private String p24;

	private String p25;

	private String p26;

	private String p27;

	private String p28;

	private String p29;

	private String p30;

	private String p31;

	/**
	 * 
	 * WaybillTDZH Constructor. 构造函数
	 *
	 */
	public WaybillTDZH() {
		super();
	}

	/**
	 * 
	 * WaybillTDZH Constructor 天地纵横实体类构造函数,用户将本地对象转换
	 *
	 * @param waybill 本地运单对象
	 */
	public WaybillTDZH(Waybill waybill) {
		super();
		this.p1 = waybill.getBillCode();
		this.p2 = waybill.getSiteCode();
		this.p3 = waybill.getAimSite();
		this.p4 = waybill.getAimCode();
		this.p5 = waybill.getConsignorCode();
		this.p6 = waybill.getConsignorPhone();
		this.p7 = waybill.getConsignor();
		this.p8 = waybill.getConsignorCompany();
		this.p9 = waybill.getConsignorAddress();
		this.p10 = waybill.getReceiverCode();
		this.p11 = waybill.getReceiverPhone();
		this.p12 = waybill.getReceiver();
		this.p13 = waybill.getReceiverCompany();
		this.p14 = waybill.getReceiverAddress();
		this.p15 = waybill.getGoodsName();
		this.p16 = waybill.getPackageType();
		this.p17 = waybill.getCount();
		this.p18 = waybill.getWeight();
		this.p19 = waybill.getVolume();
		this.p20 = waybill.getSupportMoney();
		this.p21 = waybill.getHandoverType();
		this.p22 = waybill.getPayType();
		this.p23 = waybill.getTransportType();
		this.p24 = waybill.getCurrency();
		this.p25 = waybill.getFreight();
		this.p26 = waybill.getDeliveryPay();
		this.p27 = waybill.getProxyTeceiveMoney();
		this.p28 = waybill.getReceiptCode();
		this.p29 = waybill.getNoticeLending();
		this.p30 = waybill.getRemarks();
		this.p31 = waybill.getUserId();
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
	 * 获取网点编号
	 *
	 * @return p2 网点编号
	 */
	public String getP2() {
		return p2;
	}

	/**
	 * 设置网点编号
	 *
	 * @param p2 网点编号
	 */
	public void setP2(String p2) {
		this.p2 = p2;
	}

	/**
	 * 获取目的网点编号
	 *
	 * @return p3 目的网点编号
	 */
	public String getP3() {
		return p3;
	}

	/**
	 * 设置目的网点编号
	 *
	 * @param p3 目的网点编号
	 */
	public void setP3(String p3) {
		this.p3 = p3;
	}

	/**
	 * 获取目的地序号
	 *
	 * @return p4 目的地序号
	 */
	public String getP4() {
		return p4;
	}

	/**
	 * 设置目的地序号
	 *
	 * @param p4 目的地序号
	 */
	public void setP4(String p4) {
		this.p4 = p4;
	}

	/**
	 * 获取发货客户编号
	 *
	 * @return p5 发货客户编号
	 */
	public String getP5() {
		return p5;
	}

	/**
	 * 设置发货客户编号
	 *
	 * @param p5 发货客户编号
	 */
	public void setP5(String p5) {
		this.p5 = p5;
	}

	/**
	 * 获取发货人手机
	 *
	 * @return p6 发货人手机
	 */
	public String getP6() {
		return p6;
	}

	/**
	 * 设置发货人手机
	 *
	 * @param p6 发货人手机
	 */
	public void setP6(String p6) {
		this.p6 = p6;
	}

	/**
	 * 获取发货人
	 *
	 * @return p7 发货人
	 */
	public String getP7() {
		return p7;
	}

	/**
	 * 设置发货人
	 *
	 * @param p7 发货人
	 */
	public void setP7(String p7) {
		this.p7 = p7;
	}

	/**
	 * 获取发货公司
	 *
	 * @return p8 发货公司
	 */
	public String getP8() {
		return p8;
	}

	/**
	 * 设置发货公司
	 *
	 * @param p8 发货公司
	 */
	public void setP8(String p8) {
		this.p8 = p8;
	}

	/**
	 * 获取发货地址
	 *
	 * @return p9 发货地址
	 */
	public String getP9() {
		return p9;
	}

	/**
	 * 设置发货地址
	 *
	 * @param p9 发货地址
	 */
	public void setP9(String p9) {
		this.p9 = p9;
	}

	/**
	 * 获取收货客户编号
	 *
	 * @return p10 收货客户编号
	 */
	public String getP10() {
		return p10;
	}

	/**
	 * 设置收货客户编号
	 *
	 * @param p10 收货客户编号
	 */
	public void setP10(String p10) {
		this.p10 = p10;
	}

	/**
	 * 获取收货人手机
	 *
	 * @return p11 收货人手机
	 */
	public String getP11() {
		return p11;
	}

	/**
	 * 设置收货人手机
	 *
	 * @param p11 收货人手机
	 */
	public void setP11(String p11) {
		this.p11 = p11;
	}

	/**
	 * 获取收货人
	 *
	 * @return p12 收货人
	 */
	public String getP12() {
		return p12;
	}

	/**
	 * 设置收货人
	 *
	 * @param p12 收货人
	 */
	public void setP12(String p12) {
		this.p12 = p12;
	}

	/**
	 * 获取收货公司
	 *
	 * @return p13 收货公司
	 */
	public String getP13() {
		return p13;
	}

	/**
	 * 设置收货公司
	 *
	 * @param p13 收货公司
	 */
	public void setP13(String p13) {
		this.p13 = p13;
	}

	/**
	 * 获取收货地址
	 *
	 * @return p14 收货地址
	 */
	public String getP14() {
		return p14;
	}

	/**
	 * 设置收货地址
	 *
	 * @param p14 收货地址
	 */
	public void setP14(String p14) {
		this.p14 = p14;
	}

	/**
	 * 获取货物名称
	 *
	 * @return p15 货物名称
	 */
	public String getP15() {
		return p15;
	}

	/**
	 * 设置货物名称
	 *
	 * @param p15 货物名称
	 */
	public void setP15(String p15) {
		this.p15 = p15;
	}

	/**
	 * 获取包装类型
	 *
	 * @return p16 包装类型
	 */
	public String getP16() {
		return p16;
	}

	/**
	 * 设置包装类型
	 *
	 * @param p16 包装类型
	 */
	public void setP16(String p16) {
		this.p16 = p16;
	}

	/**
	 * 获取总数量
	 *
	 * @return p17 总数量
	 */
	public String getP17() {
		return p17;
	}

	/**
	 * 设置总数量
	 *
	 * @param p17 总数量
	 */
	public void setP17(String p17) {
		this.p17 = p17;
	}

	/**
	 * 获取总重量
	 *
	 * @return p18 总重量
	 */
	public String getP18() {
		return p18;
	}

	/**
	 * 设置总重量
	 *
	 * @param p18 总重量
	 */
	public void setP18(String p18) {
		this.p18 = p18;
	}

	/**
	 * 获取总体积
	 *
	 * @return p19 总体积
	 */
	public String getP19() {
		return p19;
	}

	/**
	 * 设置总体积
	 *
	 * @param p19 总体积
	 */
	public void setP19(String p19) {
		this.p19 = p19;
	}

	/**
	 * 获取保价金额
	 *
	 * @return p20 保价金额
	 */
	public String getP20() {
		return p20;
	}

	/**
	 * 设置保价金额
	 *
	 * @param p20 保价金额
	 */
	public void setP20(String p20) {
		this.p20 = p20;
	}

	/**
	 * 获取交货类型
	 *
	 * @return p21 交货类型
	 */
	public String getP21() {
		return p21;
	}

	/**
	 * 设置交货类型
	 *
	 * @param p21 交货类型
	 */
	public void setP21(String p21) {
		this.p21 = p21;
	}

	/**
	 * 获取付款类型
	 *
	 * @return p22 付款类型
	 */
	public String getP22() {
		return p22;
	}

	/**
	 * 设置付款类型
	 *
	 * @param p22 付款类型
	 */
	public void setP22(String p22) {
		this.p22 = p22;
	}

	/**
	 * 获取运输类型
	 *
	 * @return p23 运输类型
	 */
	public String getP23() {
		return p23;
	}

	/**
	 * 设置运输类型
	 *
	 * @param p23 运输类型
	 */
	public void setP23(String p23) {
		this.p23 = p23;
	}

	/**
	 * 获取币别(RMB USD)
	 *
	 * @return p24 币别(RMB USD)
	 */
	public String getP24() {
		return p24;
	}

	/**
	 * 设置币别(RMB USD)
	 *
	 * @param p24 币别(RMB USD)
	 */
	public void setP24(String p24) {
		this.p24 = p24;
	}

	/**
	 * 获取总运费
	 *
	 * @return p25 总运费
	 */
	public String getP25() {
		return p25;
	}

	/**
	 * 设置总运费
	 *
	 * @param p25 总运费
	 */
	public void setP25(String p25) {
		this.p25 = p25;
	}

	/**
	 * 获取派送费
	 *
	 * @return p26 派送费
	 */
	public String getP26() {
		return p26;
	}

	/**
	 * 设置派送费
	 *
	 * @param p26 派送费
	 */
	public void setP26(String p26) {
		this.p26 = p26;
	}

	/**
	 * 获取代收款金额
	 *
	 * @return p27 代收款金额
	 */
	public String getP27() {
		return p27;
	}

	/**
	 * 设置代收款金额
	 *
	 * @param p27 代收款金额
	 */
	public void setP27(String p27) {
		this.p27 = p27;
	}

	/**
	 * 获取回单编号
	 *
	 * @return p28 回单编号
	 */
	public String getP28() {
		return p28;
	}

	/**
	 * 设置回单编号
	 *
	 * @param p28 回单编号
	 */
	public void setP28(String p28) {
		this.p28 = p28;
	}

	/**
	 * 获取等通知放货(Y/N)
	 *
	 * @return p29 等通知放货(Y/N)
	 */
	public String getP29() {
		return p29;
	}

	/**
	 * 设置等通知放货(Y/N)
	 *
	 * @param p29 等通知放货(Y/N)
	 */
	public void setP29(String p29) {
		this.p29 = p29;
	}

	/**
	 * 获取备注
	 *
	 * @return p30 备注
	 */
	public String getP30() {
		return p30;
	}

	/**
	 * 设置备注
	 *
	 * @param p30 备注
	 */
	public void setP30(String p30) {
		this.p30 = p30;
	}

	/**
	 * 获取用户ID
	 *
	 * @return p31 用户ID
	 */
	public String getP31() {
		return p31;
	}

	/**
	 * 设置用户ID
	 *
	 * @param p31 用户ID
	 */
	public void setP31(String p31) {
		this.p31 = p31;
	}
}

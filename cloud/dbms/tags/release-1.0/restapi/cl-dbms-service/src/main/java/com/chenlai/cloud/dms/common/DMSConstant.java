/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.common;

/**
 * DMS常量接口
 * 
 * @author lance.lin
 */
public interface DMSConstant {

	// ---------------订单状态--------------------//
	/**
	 * 下单
	 */
	public final int ORDER_STATE_ONE = 1;

	/**
	 * 已分拣
	 */
	public final int ORDER_STATE_TWO = 2;

	/**
	 * 已收货
	 */
	public final int ORDER_STATE_THREE = 3;

	/**
	 * 已到件
	 */
	public final int ORDER_STATE_FOUR = 4;

	/**
	 * 配送中
	 */
	public final int ORDER_STATE_FIVE = 5;

	/**
	 * 派件中
	 */
	public final int ORDER_STATE_SIX = 6;

	/**
	 * 问题件
	 */
	public final int ORDER_STATE_SEVEN = 7;

	/**
	 * 留仓件
	 */
	public final int ORDER_STATE_EIGHT = 8;

	/**
	 * 已签收
	 */
	public final int ORDER_STATE_NINE = 9;

	/**
	 * 已取消
	 */
	public final int ORDER_STATE_TEN = 10;

	/**
	 * 已退件
	 */
	public final int ORDER_STATE_ELEVEN = 11;

	// ---------------扫描状态--------------------//

	/**
	 * 未上传
	 */
	public final int TRANSITBILL_STATE_ZERO = 0;

	/**
	 * 已上传
	 */
	public final int TRANSITBILL_STATE_ONE = 1;

	/**
	 * 上传出错
	 */
	public final int TRANSITBILL_STATE_TWO = 2;

	// ---------------扫描类型--------------------//
	/**
	 * 收件扫描
	 */
	public final String TRANSITBILL_SCANTYPE_ONE = "01";

	/**
	 * 发件扫描
	 */
	public final String TRANSITBILL_SCANTYPE_TWO = "02";

	/**
	 * 到件扫描
	 */
	public final String TRANSITBILL_SCANTYPE_THREE = "03";

	/**
	 * 派件扫描
	 */
	public final String TRANSITBILL_SCANTYPE_FOUR = "04";

	/**
	 * 装袋扫描
	 */
	public final String TRANSITBILL_SCANTYPE_FIVE = "05";

	/**
	 * 拆袋扫描
	 */
	public final String TRANSITBILL_SCANTYPE_SIX = "06";

	/**
	 * 问题件扫描
	 */
	public final String TRANSITBILL_SCANTYPE_SEVEN = "07";

	/**
	 * 货件留仓扫描
	 */
	public final String TRANSITBILL_SCANTYPE_EIGHT = "08";

	/**
	 * 一票多件扫描
	 */
	public final String TRANSITBILL_SCANTYPE_TEN = "10";

	/**
	 * 到件确认扫描
	 */
	public final String TRANSITBILL_SCANTYPE_ELEVEN = "11";

	/**
	 * 发件确认扫描
	 */
	public final String TRANSITBILL_SCANTYPE_TWELVE = "12";

	/**
	 * 退件发件扫描
	 */
	public final String TRANSITBILL_SCANTYPE_THIRTEEN = "13";

	/**
	 * 退件到件扫描
	 */
	public final String TRANSITBILL_SCANTYPE_FOURTEEN = "14";

	/**
	 * 货单发件扫描
	 */
	public final String TRANSITBILL_SCANTYPE_FIFTEEN = "15";

	/**
	 * 货件到件扫描
	 */
	public final String TRANSITBILL_SCANTYPE_SIXTEEN = "16";

	/**
	 * 退件收件扫描
	 */
	public final String TRANSITBILL_SCANTYPE_TWENTY = "20";

	/**
	 * 退件返件
	 */
	public final String TRANSITBILL_SCANTYPE_TWENTYONE = "21";

	/**
	 * 支付方式：现金
	 */
	public final static int PAYMENT_CASH = 1;

	/**
	 * 支付方式：POS
	 */
	public final static int PAYMENT_POS = 3;

	/**
	 * ebms的租户
	 */
	public final static int EBMS_TENANTID = 58;

	/**
	 * 来源#可选值：1-系统
	 */
	public final static int DATA_FROM_SYSTEM = 1;

	/**
	 * 预付款 来源#可选值：2-用户
	 */
	public final static int DATA_FROM_USER = 1;

	/**
	 * 预付款，默认费用code
	 */
	public final static String ADVANCE_FEE_CODE = "100";
}

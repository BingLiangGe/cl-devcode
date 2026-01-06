/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.common;

/**
 * WMS常量接口
 * 
 * @author gavinzhou
 */
public interface WMSConstant {

	/**
	 * WMS产品编号 在GoodsContoller.uploadPic中用到
	 */
	public final String WMS_PRODUCT_CODE = "WMS";

	// ---------------入库单状态--------------------//
	/**
	 * 制单
	 */
	public final String STOCKIN_STATUS_ONE = "1";

	/**
	 * 确认
	 */
	public final String STOCKIN_STATUS_TWO = "2";

	/**
	 * 到货
	 */
	public final String STOCKIN_STATUS_THREE = "3";

	/**
	 * 收货中
	 */
	public final String STOCKIN_STATUS_FOUR = "4";

	/**
	 * 已收货
	 */
	public final String STOCKIN_STATUS_FIVE = "5";

	/**
	 * 入库中
	 */
	public final String STOCKIN_STATUS_SIX = "6";

	/**
	 * 完成
	 */
	public final String STOCKIN_STATUS_SEVEN = "7";

	// ======errorCode==========//
	/**
	 * 未完成
	 */
	public final String NOT_FINISH_ERROR = "001";

	/**
	 * 已完成
	 */
	public final String YES_FINISH_ERROR = "002";

	// ==============财务查询==========//
	/**
	 * 内部用户
	 */
	public final Integer INSID_USER_TYPE = 0;

	/**
	 * 外部用户
	 */
	public final Integer OUTSID_USER_TYPE = 1;

	/**
	 * 货物上传图片最小宽度
	 */
	public final int GOODS_IMAGE_MIN_WIDTH = 300;

	/**
	 * 货物上传图片最小高度
	 */
	public final int GOODS_IMAGE_MIN_HEIGHT = 300;

	/**
	 * 指定货物上传图片压缩宽度
	 */
	public final int GOODS_IMAGE_ZOOM_WIDTH = 300;

	/**
	 * 指定货物上传图片压缩高度
	 */
	public final int GOODS_IMAGE_ZOOM_HEIGHT = 300;
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.refund.dao;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.pay.IPayMarker;
import com.chenlai.cloud.pay.refund.entity.RefundOrder;

/**
 * 退款订单Dao
 * 
 * @author swing.luo
 */
public interface IRefundOrderDao extends IPayMarker {

	/**
	 * 
	 * 添加退款订单
	 *
	 * @param refundOrder
	 */
	public void add(RefundOrder refundOrder);

	/**
	 * 
	 * 退款退款单号查询退款订单信息
	 *
	 * @param refundNo
	 * @return
	 */
	public RefundOrder queryByRefundNo(String refundNo);

	/**
	 * 
	 * 根据业务编号查询退款订单信息
	 *
	 * @param productCode 产品编号
	 * @param businessNo 业务编号
	 * @return
	 */
	public RefundOrder queryByBusinessNo(@Param("productCode") String productCode, @Param("businessNo") String businessNo);
}

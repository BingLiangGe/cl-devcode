/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.contant;

/**
 * 常量类
 * 
 * @author Swing.Luo
 */
public abstract class PayContants {

	/**
	 * 
	 * 交易状态
	 * 
	 * @author Swing
	 */
	public static class TradeStatus {
		/**
		 * 等待付款 交易创建
		 */
		public static String WAIT_PAY = "WAIT_PAY";

		/**
		 * 交易完成，已经付款成功
		 */
		public static String TRADE_SUCCESS = "TRADE_SUCCESS";

		/**
		 * 交易关闭，用户未在指定时间内完成付款
		 */
		public static String TRADE_CLOSE = "TRADE_CLOSE";
	}

	/**
	 * 
	 * 支付方式
	 * 
	 * @author Swing
	 */
	public static class PaymentMethod {
		/**
		 * 支付宝
		 */
		public static String ALIPAY = "ALIPAY";

		/**
		 * 微信支付 (预定义)，暂未启用
		 */
		public static String WEIXIN = "WEIXIN";
	}

	/**
	 * 
	 * 通知类型 PAY=支付，REFUND=退款
	 * 
	 * @author Swing
	 */
	public static class NotifyType {
		/**
		 * PAY=支付订单
		 */
		public static String PAY = "PAY";

		/**
		 * REFUND=退款
		 */
		public static String REFUND = "REFUND";
	}

	/**
	 * 
	 * 运行状态： WAIT=等待执行，RUN=正在执行 END=结束
	 * 
	 * @author Swing
	 */
	public static class NotifyRunStatus {

		/**
		 * WAIT=等待执行
		 */
		public static int WAIT = 0;

		/**
		 * RUN=正在执行
		 */
		public static int RUN = 1;

		/**
		 * END=结束
		 */
		public static int END = 2;
	}

	/**
	 * 
	 * 通知状态 ：创建 = CREATE,SUCCESS=成功，FAILED=失败
	 * 
	 * @author Swing
	 */
	public static class NotifyStatus {

		/**
		 * 创建 WAIT
		 */
		public static String CREATE = "CREATE";

		/**
		 * 成功 SUCCESS
		 */
		public static String SUCCESS = "SUCCESS";

		/**
		 * 失败 FAILED
		 */
		public static String FAILED = "FAILED";
	}

	/**
	 * 
	 * 退款状态
	 * 
	 * @author Swing
	 */
	public static class RefundStatus {

		/**
		 * 等待退款，创建退款订单默认状态
		 */
		public static String WAIT_REFUND = "WAIT_REFUND";

		/**
		 * 退款成功
		 */
		public static String REFUND_SUCCESS = "REFUND_SUCCESS";

		/**
		 * 退款关闭，未在指定时间内完成退款
		 */
		public static String REFUND_CLOSE = "TRADE_CLOSE";
	}
}

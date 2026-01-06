/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.job;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.chenlai.cloud.paas.common.contant.PayContants.TradeStatus;
import com.chenlai.cloud.paas.common.job.JobServer;
import com.chenlai.cloud.paas.common.util.DateUtils;
import com.chenlai.cloud.pay.payorder.service.IPayOrderService;

/**
 * 定时关闭过期的支付和退款订单
 * 
 * @author swing.luo
 */
@Component
public class CloseOrderJobServer extends JobServer {

	@Autowired
	private IPayOrderService payOrderService;

	/**
	 * 超时时间设定 24，单位小时
	 */
	private final static int LIMIT_HOUR = 24;

	/**
	 * 关闭已经超时的订单<br>
	 * 时间间隔： 五分钟执行一次
	 *
	 */
	@Override
	@Scheduled(cron = "0 0/5 *  * * ? ")
	public void handler() {
		Date nowTime = null;
		Date timeout = null;
		try {
			// 当前时间
			nowTime = DateUtils.getNow();
			// 超时时间，减去24小时
			timeout = DateUtils.subHour(nowTime, LIMIT_HOUR);
			// 关闭订单
			int count = payOrderService.closeByTimeout(TradeStatus.TRADE_CLOSE, nowTime, TradeStatus.WAIT_PAY, timeout);
			logger.debug("定时关闭超时订单 【{}】 条, 执行时间：{} ,超时参数：{}", count, DateUtils.dateToStr(nowTime), DateUtils.dateToStr(timeout));
		} catch (Exception e) {
			logger.error("定时关闭订单异常", e);
		} finally {
			// 释放内存
			nowTime = null;
			timeout = null;
		}
	}
}

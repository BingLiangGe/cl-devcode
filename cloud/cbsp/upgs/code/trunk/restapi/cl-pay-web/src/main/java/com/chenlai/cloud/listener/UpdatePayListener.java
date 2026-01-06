/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.listener;

import org.springframework.beans.factory.annotation.Autowired;

import com.chenlai.cloud.paas.common.listener.AbstractListener;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;
import com.chenlai.cloud.pay.payorder.service.IPayOrderService;
import com.chenlai.cloud.pay.queue.UpdatePayQueue;

/**
 * 向业务系统发送通知监听
 * 
 * @author Swing.luo
 */
public class UpdatePayListener extends AbstractListener {

	private UpdatePayQueue updateQueue = UpdatePayQueue.getInstance();

	@Autowired
	private IPayOrderService payOrderService;

	/**
	 * 
	 * 向业务系统发送通知服务
	 * 
	 * @author Swing.luo
	 */
	class UpdateRunner implements Runnable {

		@Override
		public void run() {
			while (isRunning) {
				try {
					// 获取消息通知
					PayOrder payOrder = updateQueue.take();
					// 更新支付结果
					payOrderService.updatePayResult(payOrder);
					// 业务处理
				} catch (Exception e) {
					logger.error("Send Notify Listener Error ", e);
				}
			}
		}
	}

	@Override
	public void init() {
		// 设置线程
		super.setRunnable(new UpdateRunner());
	}
}

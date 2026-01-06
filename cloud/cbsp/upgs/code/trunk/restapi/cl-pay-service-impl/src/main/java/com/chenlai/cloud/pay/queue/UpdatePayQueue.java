/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.queue;

import com.chenlai.cloud.paas.common.queue.AbstractQueue;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;

/**
 * 更新支付结果 队列
 * 
 * @author Swing.luo
 */
public class UpdatePayQueue extends AbstractQueue<PayOrder> {

	/**
	 * 
	 * 单例模式
	 * 
	 * @author Swing.luo
	 */
	static class SendNotifyInstanceHolder {
		static UpdatePayQueue instance = new UpdatePayQueue();
	}

	/**
	 * 
	 * 返回单例对象
	 *
	 * @return
	 */
	public static UpdatePayQueue getInstance() {
		return SendNotifyInstanceHolder.instance;
	}

}

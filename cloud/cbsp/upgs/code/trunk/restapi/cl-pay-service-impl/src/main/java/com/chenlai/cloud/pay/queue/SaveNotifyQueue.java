/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.queue;

import com.chenlai.cloud.paas.common.queue.AbstractQueue;
import com.chenlai.cloud.pay.sys.entity.Notify;

/**
 * 保存通知消息队列池
 * 
 * @author Swing
 */
public class SaveNotifyQueue extends AbstractQueue<Notify> {
	/**
	 * 
	 * 单例模式
	 * 
	 * @author Swing.luo
	 */
	static class SaveNotifyInstanceHolder {
		static SaveNotifyQueue instance = new SaveNotifyQueue();
	}

	/**
	 * 
	 * 返回单例对象
	 *
	 * @return
	 */
	public static SaveNotifyQueue getInstance() {
		return SaveNotifyInstanceHolder.instance;
	}
}

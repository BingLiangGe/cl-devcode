/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.listener;

import org.springframework.beans.factory.annotation.Autowired;

import com.chenlai.cloud.paas.common.listener.AbstractListener;
import com.chenlai.cloud.pay.queue.SaveNotifyQueue;
import com.chenlai.cloud.pay.sys.entity.Notify;
import com.chenlai.cloud.pay.sys.service.INotifyService;

/**
 * 保存Notify通知数据的监听
 * 
 * @author Swing.luo
 */
public class SaveNotifyListener extends AbstractListener {

	private SaveNotifyQueue notifyQueue = SaveNotifyQueue.getInstance();

	@Autowired
	private INotifyService notifyService;

	/**
	 * 
	 * 保存通知线程服务
	 * 
	 * @author Swing.luo
	 */
	class SaveRunner implements Runnable {

		@Override
		public void run() {
			while (isRunning) {
				try {
					Notify notify = notifyQueue.take();
					notifyService.updateNotify(notify);
				} catch (Exception e) {
					logger.error("Save Notify Listener Error ", e);
				}
			}
		}
	}

	@Override
	public void init() {
		// 设置线程
		super.setRunnable(new SaveRunner());
	}

}

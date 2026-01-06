/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.job;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.chenlai.cloud.paas.common.contant.PayContants;
import com.chenlai.cloud.paas.common.job.JobServer;
import com.chenlai.cloud.paas.common.util.DateUtils;
import com.chenlai.cloud.pay.queue.SendNotifyQueue;
import com.chenlai.cloud.pay.sys.entity.Notify;
import com.chenlai.cloud.pay.sys.service.INotifyService;

/**
 * 定时发送通知服务
 * 
 * @author swing.luo
 */
@Component
public class SendNotifyJobServer extends JobServer {

	private SendNotifyQueue sendNotifyQueue = SendNotifyQueue.getInstance();

	@Autowired
	private INotifyService notifyService;

	/**
	 * 定时发送通知，在通知表查找符合要求通知信息 <br>
	 * 时间间隔： 一分钟执行一次
	 *
	 */
	@Override
	@Scheduled(cron = "0 0/1 *  * * ? ")
	public void handler() {
		Date runTime = null;
		List<Notify> notifys = null;
		List<String> notifyIds = null;
		try {
			// 当前时间
			runTime = DateUtils.getNow();
			notifys = notifyService.getRunNotifys(runTime, PayContants.NotifyStatus.FAILED, PayContants.NotifyRunStatus.WAIT);
			// 通知结果为空则不需要继续执行
			if (notifys == null || notifys.isEmpty()) {
				logger.debug("定时发送通知: 无可发送记录 ");
				return;
			}
			// 将状态修改为真正执行
			notifyIds = getNotifyIds(notifys);
			logger.debug("定时发送通知:NotifyId[{}]", StringUtils.join(notifyIds, ","));
			notifyService.updateRunStatus(notifyIds, PayContants.NotifyRunStatus.RUN);
			// 添加到发送队列
			for (Notify notify : notifys) {
				sendNotifyQueue.put(notify);
			}
		} catch (Exception e) {
			logger.error("定时发送通知异常", e);
		} finally {
			// 释放内存
			runTime = null;
			notifys = null;
			notifyIds = null;
		}
	}

	/**
	 * 
	 * 获取通知Id
	 * 
	 * @param notifys
	 * @return
	 */
	private static List<String> getNotifyIds(List<Notify> notifys) {
		if (notifys == null || notifys.isEmpty()) {
			return null;
		}
		List<String> notifyIds = new ArrayList<String>(notifys.size());
		for (Notify notify : notifys) {
			notifyIds.add(notify.getNotifyId());
		}
		return notifyIds;
	}
}

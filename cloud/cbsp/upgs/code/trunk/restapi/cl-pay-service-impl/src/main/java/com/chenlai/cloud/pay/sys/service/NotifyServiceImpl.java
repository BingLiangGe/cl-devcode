/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.sys.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.contant.PayContants;
import com.chenlai.cloud.paas.common.util.DateUtils;
import com.chenlai.cloud.paas.common.util.NoUtils;
import com.chenlai.cloud.pay.sys.dao.INotifyDao;
import com.chenlai.cloud.pay.sys.entity.Notify;

/**
 * 通知服务Service
 * 
 * @author swing.luo
 */
@Service("notifyService")
public class NotifyServiceImpl implements INotifyService {

	@Autowired
	private INotifyDao notifyDao;

	@Override
	public void saveNotify(String orderNo, String notifyType) {
		// 保存通知信息
		Notify notify = new Notify();
		notify.setNotifyId(NoUtils.notifyNo());
		notify.setOrderNo(orderNo);
		notify.setNotifyType(notifyType);
		notify.setNotifyNum(0);
		notify.setCreateTime(DateUtils.getNow());
		// 状态：创建
		notify.setStatus(PayContants.NotifyStatus.CREATE);
		// 执行状态，默认等待执行
		notify.setRunStatus(PayContants.NotifyRunStatus.WAIT);
		notifyDao.addNotify(notify);
	}

	@Override
	public void updateNotify(Notify notify) {
		notifyDao.updateNotify(notify);
	}

	@Override
	public Notify queryByNotifyId(String notifyId) {
		return notifyDao.queryByNotifyId(notifyId);
	}

	@Override
	public Notify queryByOrderNo(String notifyType, String orderNo) {
		return notifyDao.queryByOrderNo(notifyType, orderNo);
	}

	@Override
	public List<Notify> getRunNotifys(Date runTime, String status, int runStatus) {
		return notifyDao.getRunNotifys(runTime, status, runStatus);
	}

	@Override
	public void updateRunStatus(List<String> notifyIds, int runStatus) {
		notifyDao.updateRunStatus(notifyIds, runStatus);
	}

}

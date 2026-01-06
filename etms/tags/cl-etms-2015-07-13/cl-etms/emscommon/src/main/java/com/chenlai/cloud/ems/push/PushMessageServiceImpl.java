/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.push;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.pushmanager.IPushManager;
import com.chenlai.cloud.ems.tenant.ITenantDao;
import com.chenlai.cloud.ems.tenant.Tenant;
import com.chenlai.cloud.ems.user.IUserDao;
import com.chenlai.cloud.ems.user.User;

/**
 * 消息推送Service实现类
 * 
 * @auther piano.pi
 */

@Service
public class PushMessageServiceImpl implements IPushMessageService {

	@Autowired
	private IPushMessageDao pushMessageDao;

	@Autowired
	private IPushManager pushManagerUtils;

	@Autowired
	private IUserDao userDao;

	@Autowired
	private ITenantDao tenantDao;

	public List<PushMessage> queryAllPushMessage(PushMessage pushMessage) {
		return pushMessageDao.queryAllPushMessage(pushMessage);
	}

	private Logger log = LoggerFactory.getLogger(this.getClass());

	public void savePushMessage(List<PushMessage> pushMessages) {
		for (PushMessage pushMessage : pushMessages) {
			if (pushMessage.getTargetCode() != null && !"".equals(pushMessage.getTargetCode())) {
				if (pushMessage.getMessageType().intValue() == 1) {
					if (pushMessage.getMessageContent().length() > 50) {
						throw new ChenLaiException("13001");
					}
				}
				String targetCodes = pushMessage.getTargetCode();
				targetCodes = targetCodes.replace("[", "").replace("]", "").replaceAll("\"", "");
				String[] targetCodeAttr = targetCodes.split(",");
				for (String targetCode : targetCodeAttr) {
					pushMessage.setTargetCode(targetCode);
					User user = userDao.getUserByIdAndCode(Integer.parseInt(pushMessage.getTenantId()), targetCode);
					Tenant tenant = tenantDao.getById(Integer.parseInt(pushMessage.getTenantId()));
					pushMessage.setSourceName(tenant.getTenantName());
					pushMessage.setTargetName(user.getUserName());
					pushMessage.setIsRead(0);
					// DemofixBug，修复bug， 无论是新增还是修改消息，都默认的是当前系统时间，不允许用户手动修改发送时间
					SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");// 设置日期格式
					String nowDate = df.format(new Date());
					Date nDate = null;
					try {
						nDate = df.parse(nowDate);
					} catch (ParseException e) {
						log.error("获取系统时间错误:" + e);
					}
					pushMessage.setSendTime(nDate);
					if (user.getPushAccount() != null && !"".equals(user.getPushAccount())) {
						pushMessage.setIsSuccess(1);
						pushMessageDao.insertPushMessage(pushMessage);
						pushManagerUtils.setMessage(pushMessage);
						pushManagerUtils.pushSingleMessage(3, null, pushMessage.getMessageType(), user.getPushAccount());
					} else {
						pushMessage.setIsSuccess(0);
						pushMessageDao.insertPushMessage(pushMessage);
					}
				}
			}
		}
	}

	public void markPushMessageIsRead(Integer messageId, Integer isRead) {
		pushMessageDao.updateReadMark(messageId, isRead);
	}

}

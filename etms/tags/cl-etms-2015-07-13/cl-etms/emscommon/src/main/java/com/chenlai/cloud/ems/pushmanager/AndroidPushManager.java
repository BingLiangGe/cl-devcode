/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.pushmanager;

import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.push.PushMessage;

/**
 * Android推送类
 * 
 * @auther piano.pi
 */
@Service
public class AndroidPushManager extends AbstractPushManager {

	private PushMessage pushMessage;

	public String createMessageContent(Integer messageType) {
		StringBuffer text = new StringBuffer();
		text.append("{\"title\":\"");
		if (messageType.intValue() == 1) {
			text.append(pushMessage.getSourceName());
		} else {
			text.append(pushMessage.getMessageContent());
		}
		text.append("\",\"description\":\"");
		text.append(pushMessage.getMessageContent());
		text.append("\",\"custom_content\":{");
		text.append("\"sourceName\":");
		text.append("\"" + pushMessage.getSourceName() + "\",");
		text.append("\"messageId\":");
		text.append("\"" + pushMessage.getMessageId() + "\"");
		text.append("}}");
		return text.toString();
	}

	@Override
	public void pushSingleMessage(Integer deviceType, String message, Integer messageType, String userId) {
		message = this.createMessageContent(messageType);
		super.pushSingleMessage(deviceType, message, messageType, userId);
	}

	@Override
	public void pushMessage(Integer deviceType, String message, Integer messageType) {
		message = this.createMessageContent(messageType);
		super.pushMessage(deviceType, message, messageType);
	}

	public PushMessage getPushMessage() {
		return pushMessage;
	}

	public void setPushMessage(PushMessage pushMessage) {
		this.pushMessage = pushMessage;
	}

	public void init() {
		new AndroidPushManager();
	}

	public void setMessage(PushMessage pushMessage) {
		this.pushMessage = pushMessage;
	}

}

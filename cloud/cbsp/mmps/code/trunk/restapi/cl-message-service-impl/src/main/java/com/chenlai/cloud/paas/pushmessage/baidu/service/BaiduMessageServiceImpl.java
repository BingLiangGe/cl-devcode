/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.pushmessage.baidu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.StringUtils;
import com.alibaba.fastjson.JSONObject;
import com.baidu.yun.push.client.BaiduPushClient;
import com.baidu.yun.push.exception.PushClientException;
import com.baidu.yun.push.exception.PushServerException;
import com.baidu.yun.push.model.MsgSendInfo;
import com.baidu.yun.push.model.PushMsgToAllRequest;
import com.baidu.yun.push.model.PushMsgToAllResponse;
import com.baidu.yun.push.model.PushMsgToSingleDeviceRequest;
import com.baidu.yun.push.model.PushMsgToSingleDeviceResponse;
import com.baidu.yun.push.model.QueryMsgStatusRequest;
import com.baidu.yun.push.model.QueryMsgStatusResponse;
import com.chenlai.cloud.paas.pushmessage.baidu.entity.DeviceType;
import com.chenlai.cloud.paas.pushmessage.baidu.entity.MessageType;
import com.chenlai.cloud.paas.pushmessage.entity.Message;

/**
 * 百度消息推送接口实现
 * 
 * @author Terry.Zhong
 */
@Service("baiduMessageService")
public class BaiduMessageServiceImpl implements IBaiduMessageService {
	@Autowired
	private InstancePushClient instancePushClient;

	/**
	 * 拼接Android消息内容
	 * 
	 * @param message 消息实体对象
	 * @return
	 */
	private String createAndroidMessage(Message message) {
		JSONObject notification = new JSONObject();
		notification.put("title", message.getProductCode() + "-" + message.getSenderName());
		notification.put("description", message.getMessageContent());

		// 自定义内容，key-value
		JSONObject jsonCustormCont = new JSONObject();
		jsonCustormCont.put("senderName", message.getSenderName());
		jsonCustormCont.put("args", message.getKeyword());
		jsonCustormCont.put("messageContent", message.getMessageContent());

		// 自定义消息内容
		notification.put("custom_content", jsonCustormCont);

		return notification.toString();
	}

	/**
	 * 拼接ios消息
	 * 
	 * @param message 消息实体对象
	 * @return String
	 * @exception
	 */
	private String createIosMessage(Message message) {
		// 设置通知铃声样式，用户自定义。
		JSONObject jsonAPS = new JSONObject();
		jsonAPS.put("alert", message.getMessageContent());
		jsonAPS.put("sound", "");
		jsonAPS.put("args", message.getKeyword());

		JSONObject notification = new JSONObject();
		notification.put("aps", jsonAPS);
		notification.put("sourceName", message.getSenderName());
		notification.put("messageContent", message.getMessageContent());

		return notification.toJSONString();
	}

	@Override
	public String pushMessageToSingle(Message message, String channelId, DeviceType deviceType) throws Exception {
		// 消息ID
		String messageId = null;
		BaiduPushClient pushClient = instancePushClient.getPushClientByProductCode(message.getProductCode());
		try {
			PushMsgToSingleDeviceRequest request = new PushMsgToSingleDeviceRequest();
			request.addChannelId(channelId);
			// message有效时间,这里设置5个小时
			request.addMsgExpires(3600 * 5);

			if (deviceType == DeviceType.IOS) {
				// 1：通知,0:透传消息.默认为0 注：IOS只有通知.
				request.addMessageType(MessageType.NOTIFICATION.getValue());
				request.addMessage(createIosMessage(message));

				// 1:测试状态 2:生产状态，仅IOS应用推送时使用
				request.setDeployStatus(2);
			} else {
				request.addMessageType(message.getMessageType());
				request.addMessage(createAndroidMessage(message));
			}

			request.addDeviceType(deviceType.getValue());
			PushMsgToSingleDeviceResponse response = pushClient.pushMsgToSingleDevice(request);

			if (!StringUtils.isEmpty(response.getMsgId())) {
				messageId = response.getMsgId();
				List<MsgSendInfo> msgSendInfos = queryMessageStatus(message.getProductCode(), new String[] { messageId }, deviceType);
				if (msgSendInfos != null && !msgSendInfos.isEmpty()) {
					// 3表示发送失败
					if (msgSendInfos.get(0).getMsgStatus() != 3) {
						message.setIsSuccess(1);
					}
				}
			}
		} catch (PushClientException e) {
			throw e;
		} catch (PushServerException e) {
			throw e;
		}

		return messageId;
	}

	@Override
	public List<MsgSendInfo> queryMessageStatus(String productCode, String[] msgIds, DeviceType deviceType) throws PushClientException,
			PushServerException {
		if (!StringUtils.isEmpty(productCode)) {
			BaiduPushClient pushClient = instancePushClient.getPushClientByProductCode(productCode);

			QueryMsgStatusRequest requestStatus = new QueryMsgStatusRequest();
			requestStatus.addMsgIds(msgIds);
			requestStatus.addDeviceType(deviceType.getValue());

			QueryMsgStatusResponse responseStatus = pushClient.queryMsgStatus(requestStatus);
			return responseStatus.getMsgSendInfos();
		}

		return null;
	}

	@Override
	public String pushMessageToAll(Message message, DeviceType deviceType) throws Exception {
		String messageId = "";
		BaiduPushClient pushClient = instancePushClient.getPushClientByProductCode(message.getProductCode());
		try {
			PushMsgToAllRequest request = new PushMsgToAllRequest();

			// message有效时间,这里设置5个小时
			request.addMsgExpires(3600 * 5);

			if (deviceType == DeviceType.IOS) {
				// 1：通知,0:透传消息.默认为0 注：IOS只有通知.
				request.addMessageType(MessageType.NOTIFICATION.getValue());
				request.addMessage(createIosMessage(message));

				// 1:测试状态 2:生产状态，仅IOS应用推送时使用
				request.setDeployStatus(2);
			} else {
				request.addMessageType(message.getMessageType());
				request.addMessage(createAndroidMessage(message));
			}

			// 如果设置的定时推送时间小于当前时间，则默认一分钟后发送消息，由于百度api的限制，定时推送时间必须超过当前时间一分钟
			long nowTime = message.getSendTime().getTime() / 1000 + 60;
			long sendTime = message.getSendTime().getTime() / 1000;
			if (message.getSendTime() != null && sendTime > nowTime) {
				request.addSendTime(sendTime);
			} else {
				request.addSendTime(nowTime);
			}

			request.addDeviceType(deviceType.getValue());
			PushMsgToAllResponse response = pushClient.pushMsgToAll(request);
			if (!StringUtils.isEmpty(response.getMsgId())) {
				messageId = response.getMsgId();
				List<MsgSendInfo> msgSendInfos = queryMessageStatus(message.getProductCode(), new String[] { messageId }, deviceType);

				// 3表示发送失败
				if (msgSendInfos != null && !msgSendInfos.isEmpty()) {
					if (msgSendInfos.get(0).getMsgStatus() != 3) {
						message.setIsSuccess(1);
					}
				}
			}
		} catch (PushClientException e) {
			throw e;
		} catch (PushServerException e) {
			throw e;
		}

		return messageId;
	}
}

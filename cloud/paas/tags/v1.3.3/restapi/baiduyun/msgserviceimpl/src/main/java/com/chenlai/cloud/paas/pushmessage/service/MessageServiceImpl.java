/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.pushmessage.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.StringUtils;
import com.alibaba.fastjson.JSON;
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
import com.chenlai.cloud.paas.pushmessage.bean.PushMessage;
import com.chenlai.cloud.paas.pushmessage.dao.PushMessageDao;

/**
 * 
 * 消息推送接口实现
 * 
 * @author gavinzhou
 */
@Service("messageService")
@SuppressWarnings("unused")
public class MessageServiceImpl implements IMessageService {

	@Autowired
	private PushMessageDao pushMessageDao;

	@Autowired
	private InstancePushClient instancePushClient;

	private org.slf4j.Logger log = LoggerFactory.getLogger(this.getClass());

	private static SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	public void updateMarkPushMessage(Integer tenantId, String messageId, boolean isRead) {
		if (!StringUtils.isEmpty(messageId)) {
			pushMessageDao.updateReadMark(Integer.parseInt(messageId), isRead, tenantId);
		}
	}

	/**
	 * 拼接Android消息内容
	 * 
	 * @param message
	 * @return
	 */
	private String createAndroidMessage(PushMessage message) {
		JSONObject notification = new JSONObject();
		notification.put("title", message.getProductCode() + "-" + message.getSourceName());
		notification.put("description", message.getMessageContent());
		JSONObject jsonCustormCont = new JSONObject();
		// 自定义内容，key-value
		jsonCustormCont.put("sourceName", message.getSourceName());
		jsonCustormCont.put("messageContent", message.getMessageContent());
		notification.put("custom_content", jsonCustormCont);
		return notification.toString();
	}

	/**
	 * 
	 * 拼接ios消息
	 * 
	 * @author gavinzhou
	 * @version 1.1.0
	 * @date:2015年8月31日-下午4:32:21
	 * @param message
	 * @return String
	 * @exception
	 */
	private String createIosMessage(PushMessage message) {
		JSONObject notification = new JSONObject();
		JSONObject jsonAPS = new JSONObject();
		jsonAPS.put("alert", message.getMessageContent());
		jsonAPS.put("sound", ""); // 设置通知铃声样式，用户自定义。
		notification.put("aps", jsonAPS);
		notification.put("sourceName", message.getSourceName());
		notification.put("messageContent", message.getMessageContent());
		return notification.toJSONString();
	}

	public String queryMessageList(PushMessage pushMessage) {
		List<PushMessage> list = new ArrayList<PushMessage>();
		if (null != pushMessage) {
			list = pushMessageDao.queryMessageList(pushMessage);
		}
		String jsonStr = JSON.toJSONString(list, true);
		return jsonStr;
	}

	public String pushMessageToSingle(PushMessage pushMessage, String channelId, Integer deviceType) throws Exception {
		String msgId = "";
		if (!StringUtils.isEmpty(channelId)) {
			BaiduPushClient pushClient = instancePushClient.getPushClientByProductCode(pushMessage.getProductCode());
			try {
				PushMsgToSingleDeviceRequest request = new PushMsgToSingleDeviceRequest();
				request.addChannelId(channelId);
				request.addMsgExpires(3600 * 5); // message有效时间,这里设置5个小时
				if (deviceType.equals(4)) {
					// 1：通知,0:透传消息.默认为0 注：IOS只有通知.
					request.addMessageType(1);
					request.addMessage(createIosMessage(pushMessage));
				} else {
					request.addMessageType(pushMessage.getMessageType());
					request.addMessage(createAndroidMessage(pushMessage));
				}
				request.addDeviceType(deviceType);
				PushMsgToSingleDeviceResponse response = pushClient.pushMsgToSingleDevice(request);
				if (!StringUtils.isEmpty(response.getMsgId())) {
					msgId = response.getMsgId();
					List<MsgSendInfo> msgSendInfos = queryMsgStatus(pushMessage.getProductCode(), new String[] { msgId }, deviceType);
					if (msgSendInfos != null && !msgSendInfos.isEmpty()) {
						// 3表示发送失败
						if (msgSendInfos.get(0).getMsgStatus() != 3) {
							pushMessage.setSuccess(true);
						}
					}
					if (pushMessage.getSendTime() != null) {
						pushMessage.setSendTime(new Date());
					}
					pushMessage.setRead(true);
					// 消息存入本地数据库
					pushMessageDao.insertPushMessage(pushMessage);

				}
			} catch (PushClientException e) {
				throw e;
			} catch (PushServerException e) {
				throw e;
			}
		}
		return msgId;
	}

	public List<MsgSendInfo> queryMsgStatus(String productCode, String[] msgIds, Integer deviceType) throws PushClientException, PushServerException {
		List<MsgSendInfo> msgSendInfos = new ArrayList<MsgSendInfo>();
		if (!StringUtils.isEmpty(productCode)) {
			BaiduPushClient pushClient = instancePushClient.getPushClientByProductCode(productCode);
			QueryMsgStatusRequest requestStatus = new QueryMsgStatusRequest();
			requestStatus.addMsgIds(msgIds);
			requestStatus.addDeviceType(deviceType);
			QueryMsgStatusResponse responseStatus = pushClient.queryMsgStatus(requestStatus);
			msgSendInfos = responseStatus.getMsgSendInfos();
		}
		return msgSendInfos;
	}

	public String pushMessageToAll(PushMessage pushMessage, Integer deviceType) throws Exception {
		String msgId = "";
		BaiduPushClient pushClient = instancePushClient.getPushClientByProductCode(pushMessage.getProductCode());
		try {
			PushMsgToAllRequest request = new PushMsgToAllRequest();
			request.addMsgExpires(3600 * 5); // message有效时间,这里设置5个小时
			if (deviceType.equals(4)) {
				// 1：通知,0:透传消息.默认为0 注：IOS只有通知.
				request.addMessageType(1);
				request.addMessage(createIosMessage(pushMessage));
				request.addDepolyStatus(2);// 1:测试状态 2:生产状态，仅IOS应用推送时使用
			} else {
				request.addMessageType(pushMessage.getMessageType());
				request.addMessage(createAndroidMessage(pushMessage));
			}
			// 如果设置的定时推送时间小于当前时间，则默认一分钟后发送消息，由于百度api的限制，定时推送时间必须超过当前时间一分钟
			long nowTime = pushMessage.getSendTime().getTime() / 1000 + 60;
			long sendTime = pushMessage.getSendTime().getTime() / 1000;
			if (pushMessage.getSendTime() != null && sendTime > nowTime) {
				request.addSendTime(sendTime);
			} else {
				request.addSendTime(nowTime);
			}
			request.addDeviceType(deviceType);
			PushMsgToAllResponse response = pushClient.pushMsgToAll(request);
			if (!StringUtils.isEmpty(response.getMsgId())) {
				msgId = response.getMsgId();
				List<MsgSendInfo> msgSendInfos = queryMsgStatus(pushMessage.getProductCode(), new String[] { msgId }, deviceType);
				// 3表示发送失败
				if (msgSendInfos != null && !msgSendInfos.isEmpty()) {
					if (msgSendInfos.get(0).getMsgStatus() != 3) {
						pushMessage.setSuccess(true);
					}
				}
				pushMessage.setRead(true);
				// 消息存入本地数据库
				pushMessageDao.insertPushMessage(pushMessage);
			}
		} catch (PushClientException e) {
			throw e;
		} catch (PushServerException e) {
			throw e;
		}
		return msgId;
	}
}

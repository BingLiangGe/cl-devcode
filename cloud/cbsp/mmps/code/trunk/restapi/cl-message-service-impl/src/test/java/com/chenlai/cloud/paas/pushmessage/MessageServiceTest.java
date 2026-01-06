/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.AbstractTransactionalJUnit4SpringContextTests;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.baidu.yun.push.model.MsgSendInfo;
import com.chenlai.cloud.paas.pushmessage.baidu.entity.DeviceType;
import com.chenlai.cloud.paas.pushmessage.baidu.entity.MessageType;
import com.chenlai.cloud.paas.pushmessage.entity.Message;
import com.chenlai.cloud.paas.pushmessage.entity.QueryMessage;
import com.chenlai.cloud.paas.pushmessage.mqtt.entity.MqttServer;
import com.chenlai.cloud.paas.pushmessage.service.IMessageService;
import com.chenlai.cloud.paas.pushmessage.util.CommonUtil;

/**
 * 消息推送服务的单元测试类
 * 
 * @author Terry.Zhong
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = { "classpath*:applicationContextForTest.xml" })
public class MessageServiceTest extends AbstractTransactionalJUnit4SpringContextTests {

	@Resource
	private IMessageService messageService;

	@Test
	public void testPushSingleMessageToBaidu() {
		Integer tenantId = 2;
		String fromUserId = "terry";
		String fromUserName = "钟国良的测试账号";
		String toUserId = "lh";
		String title = "钟国良的测试标题";
		String content = "A message from terry test.";
		String keyword = "pub_troubletype";

		try {
			messageService.pushMessage(tenantId, fromUserId, fromUserName, toUserId, title, content, keyword);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testPushMessageToBaidu() {
		Integer tenantId = 2;
		String fromUserId = "terry";
		String fromUserName = "钟国良的测试账号";
		List<String> userIds = new ArrayList<String>();
		userIds.add("lh");
		userIds.add("la");
		String title = "这里是标题";
		String content = "A message from terry test.";
		String keyword = "pub_troubletype";

		try {
			messageService.pushMessage(tenantId, fromUserId, fromUserName, userIds, title, content, keyword);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testQueryMessage() {
		try {
			QueryMessage message = new QueryMessage();
			message.setTenantId(2);
			message.setMessageType(MessageType.NOTIFICATION.getValue());
			String string = messageService.queryMessage(message);
			System.out.println("===============>" + string);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testQueryMessageStatus() {
		String productCode = "TMS";
		String[] msgIds = { "671" };
		DeviceType deviceType = DeviceType.ANDROID;

		try {
			List<MsgSendInfo> list = messageService.queryMessageStatus(productCode, msgIds, deviceType);
			System.out.println("===============>" + list.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testUpdateMessage() {
		try {
			Message message = new Message();
			message.setRecordId(112);
			message.setTenantId(58);
			message.setBranchCode("setBranchCode");
			message.setProductCode("setProductCode");
			message.setSenderId("setSenderId");
			message.setSenderName("setSenderName");

			message.setReceiverId("setReceiverId");
			message.setReceiverName("setReceiverName");
			message.setMessageId(CommonUtil.MESSAGE_ID);
			message.setMessageType(MessageType.NOTIFICATION.getValue());
			message.setMessageSource(1);

			message.setKeyword("setKeyword");
			message.setTitle("setTitle");
			message.setMessageContent("setMessageContent");
			message.setIsSuccess(1);
			message.setSendTime(new Date());

			message.setRead(false);
			message.setReadTime(null);

			messageService.updateMessage(message);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testUpdateMessageState() {
		Integer tenantId = 2;
		String messageId = "5dc05cc6-421b-4d6a-9e92-37425575d70b";
		try {
			messageService.updateMessage(tenantId, messageId);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testUpdateMessageByUserId() {
		Integer tenantId = 2;
		String userId = "la";
		String messageId = "72cf8f9b-abb1-45b3-8d70-5f9856703385";
		try {
			messageService.updateMessage(tenantId, userId, messageId);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testPushSingleMessageToMqtt() {
		Integer tenantId = 2;
		String fromUserId = "terry";
		String fromUserName = "钟国良的测试账号";
		String toUserId = "lh";
		String content = "A message from terry test.";
		String keyword = "pub_troubletype";

		try {
			messageService.pushMessage(tenantId, fromUserId, fromUserName, toUserId, content, keyword);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testPushMessageToMqtt() {
		Integer tenantId = 2;
		String fromUserId = "terry";
		String fromUserName = "钟国良的测试账号";
		List<String> userIds = new ArrayList<String>();
		userIds.add("lh");
		userIds.add("la");
		String content = "A message from terry.";
		String title = "这里是标题";
		String keyword = "pub_troubletype";

		try {
			messageService.pushMessage(tenantId, fromUserId, fromUserName, userIds, title, content, keyword);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testQueryMqttServer() {
		MqttServer mqttServer = messageService.queryMqttServer();
		System.out.println(mqttServer);
	}

	@Test
	public void testQueryMessageList() {
		QueryMessage message = new QueryMessage();
		try {
			message.setTenantId(58);
			List<Message> list = messageService.queryMessageList(message);
			System.out.println("==============>" + list.size());

			message.setFetchSize(3);
			list = messageService.queryMessageList(message);
			System.out.println("==============>" + list.size());

			message.setFetchSize(5);
			list = messageService.queryMessageList(message);
			System.out.println("==============>" + list.size());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

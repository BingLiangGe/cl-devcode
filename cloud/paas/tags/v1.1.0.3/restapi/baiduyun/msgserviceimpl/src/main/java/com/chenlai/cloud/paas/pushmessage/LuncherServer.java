package com.chenlai.cloud.paas.pushmessage;

import java.io.IOException;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.chenlai.cloud.paas.pushmessage.bean.PushMessage;
import com.chenlai.cloud.paas.pushmessage.service.IMessageService;

public class LuncherServer {
	public static void main(String[] args) {
		String configLocation = "classpath:provider.xml";
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(configLocation);
		IMessageService messageService = (IMessageService) context.getBean("messageService");
		PushMessage pushMessage = new PushMessage();
		// pushMessage.setMessageContent("消息内容");
		// pushMessage.setProductName("test_modify");
		pushMessage.setTenantId(2);
		// pushMessage.setSourceName("发送方");
		// pushMessage.setTargetCode("接收方usercode");
		// pushMessage.setTargetName("接收方userName");
		// pushMessage.setSendTime(new Date());
		// pushMessage.setMessageType(1);
		// messageService.pushMessage2Single(pushMessage, "959222461018288472");
		String json = messageService.queryMessageList(pushMessage);
		// List<PushMessage> aa = jsonArray.toList(jsonArray, PushMessage.class);
		// System.out.print(aa.size());
		context.start();
		System.out.println("Press any key to exit." + json);
		try {
			System.in.read();
			context.close();

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}

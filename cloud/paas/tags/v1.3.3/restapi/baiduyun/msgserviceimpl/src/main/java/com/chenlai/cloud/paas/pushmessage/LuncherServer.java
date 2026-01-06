package com.chenlai.cloud.paas.pushmessage;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.chenlai.cloud.paas.pushmessage.bean.PushMessage;
import com.chenlai.cloud.paas.pushmessage.service.IMessageService;

public class LuncherServer {
	private static SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	public static void main(String[] args) {

		String configLocation = "classpath:provider.xml";
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("classpath:provider.xml");
		IMessageService messageService = (IMessageService) context.getBean("messageService");
		PushMessage pushMessage = new PushMessage();
		pushMessage.setMessageContent("消息内容");
		pushMessage.setProductCode("DTMS");
		pushMessage.setTenantId(3);
		pushMessage.setSourceName("发送方");
		pushMessage.setTargetCode("接收方usercode");
		pushMessage.setTargetName("接收方userName");
		pushMessage.setMessageType(0);
		pushMessage.setSendTime(new Date());
		try {
			// pushMessage.setSendTime(format.parse("2015-9-7 12:00:00"));
			messageService.pushMessageToSingle(pushMessage, "4434667627530346960", 3);
			// messageService.pushMessageToAll(pushMessage, 3);
		} catch (Exception e1) {
			System.out.println(e1);
		}
		// String json = messageService.queryMessageList(pushMessage);
		// List<PushMessage> aa = jsonArray.toList(jsonArray, PushMessage.class);
		// System.out.print(aa.size());
		// context.start();
		System.out.println("Press any key to exit.");
		try {
			System.in.read();
			// context.close();

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}

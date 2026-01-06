/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.service.dubbserviceconsume;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.commons.io.IOUtils;

/**
 * dubbo 消费类
 * 
 * @author Bill Xu
 */
public class ConsumeService {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		// String configLocation = "consumer.xml";
		// ApplicationContext context = new ClassPathXmlApplicationContext(configLocation);
		// String[] names = context.getBeanDefinitionNames();
		// System.out.print("Beans:");
		// for (String string : names) {
		// System.out.print(string);
		// System.out.print(",");
		// }

		// List<Area4> ls = new ArrayList<Area4>();
		// ls.add(new Area4(1, "1", "1", "1"));
		// ls.add(new Area4(2, "1", "1", "1"));
//		DubboServerUtil.cacheServer.putValueByKey("ESA:123456:M:9729749274382", "9729749274382", 10000);
		System.out.println(DubboServerUtil.cacheServer.getValueByKey("ESA:123456:M:9729749274382"));
		 System.out
		 .println(DubboServerUtil.fileUpload.uploadFile("test", "1010", "1000", IOUtils.toByteArray(new FileInputStream("d:\\collBill.txt"))));
		// System.out.println(DubboServerUtil.fileUpload.deleteFile("TMS", "2012399017760.gif", "2"));
		System.out.println("successsfull");
		System.exit(0);

	}
}

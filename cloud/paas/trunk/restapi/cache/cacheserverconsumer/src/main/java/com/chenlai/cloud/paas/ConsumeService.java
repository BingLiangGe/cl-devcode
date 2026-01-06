/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas;

import java.util.ArrayList;
import java.util.List;


/**
 * 缓存服务测试
 * 
 * @author Bill Xu
 */
public class ConsumeService {

	public static void main(String[] args) {
		// String configLocation = "consumer.xml";
		// ApplicationContext context = new ClassPathXmlApplicationContext(configLocation);
		// String[] names = context.getBeanDefinitionNames();
		// System.out.print("Beans:");
		// for (String string : names) {
		// System.out.print(string);
		// System.out.print(",");
		// }

		List<Area> ls = new ArrayList<Area>();
		ls.add(new Area(1, "1", "1", "1"));
		ls.add(new Area(2, "1", "1", "1"));
		CacheUtil.cacheServer.putObjectByKey("key1312121", SerializeUtil.serialize(ls), 0);
		// CacheUtil.fileUpload.uploadFile("test", "", IOUtils.toByteArray(new FileInputStream("d:\\collBill.txt")));
		System.out.println("successsfull");
		System.exit(0);

	}

}

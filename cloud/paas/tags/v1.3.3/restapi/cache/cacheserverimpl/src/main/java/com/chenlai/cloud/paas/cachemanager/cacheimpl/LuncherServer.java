package com.chenlai.cloud.paas.cachemanager.cacheimpl;

import java.io.IOException;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.chenlai.cloud.paas.cachemanager.cacheimpl.util.JedisPoolUtils;

public class LuncherServer {

	public static void main(String[] args) {
		String configLocation = "provider.xml";
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(configLocation);
		JedisPoolUtils.getJedis();
		String[] names = context.getBeanDefinitionNames();
		System.out.print("Beans:");
		for (String string : names) {
			System.out.print(string + ",");
		}

		System.out.println();
		context.start();

		System.out.println("Press any key to exit.");
		try {
			System.in.read();
			context.close();

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}

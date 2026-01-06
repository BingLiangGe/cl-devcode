package com.chenlai.cloud.paas.service.dubbserviceprovider;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LuncherServer {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		 //String configLocation = "classpath:dubboserverprovider.xml";
		String configLocation = "file:/data/service/conf/dubboserverprovider.xml";
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(configLocation);
		// String[] names = context.getBeanDefinitionNames();
		// ICacheServer cacheServer = (ICacheServer) context.getBean("cacheservice");
		// IFileUpload fileUpload = (IFileUpload) context.getBean("fileuploadservice");

		// System.out.println(fileUpload.uploadFile("tenentId", "productName", "collBill.txt",
		// IOUtils.toByteArray(new FileInputStream("d:\\collBill.txt"))));
		// System.out.println(cacheServer);
		// System.out.println(fileUpload);
		//
		// System.out.print("Beans:");
		// for (String string : names) {
		// System.out.print(string + ",");
		// }

		// System.out.println();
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

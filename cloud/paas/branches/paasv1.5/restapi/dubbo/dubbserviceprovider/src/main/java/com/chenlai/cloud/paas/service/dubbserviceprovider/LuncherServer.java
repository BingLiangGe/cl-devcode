package com.chenlai.cloud.paas.service.dubbserviceprovider;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.commons.io.IOUtils;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.chenlai.cloud.paas.cachemanager.cache.ICacheServer;
import com.chenlai.cloud.paas.filemanager.fileupload.IFileUpload;

public class LuncherServer {

	public static void main(String[] args) throws FileNotFoundException, IOException {
//		 String configLocation = "classpath:dubboserverprovider.xml";
		String configLocation = "file:/data/service/conf/dubboserverprovider.xml";
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(configLocation);
		// String[] names = context.getBeanDefinitionNames();
//		 ICacheServer cacheServer = (ICacheServer) context.getBean("cacheservice");
		 IFileUpload fileUpload = (IFileUpload) context.getBean("fileuploadservice");
//public String uploadFile(String tenentId, String productName, String fileName, byte[] fileContent) {
		 String fileContent = "test fastdfs to get connection";
		 System.out.println(fileUpload.uploadFile("1", "test", "test.txt",fileContent.getBytes()));
//		 IOUtils.toByteArray(new FileInputStream("d:\\collBill.txt"))));
		// System.out.println(cacheServer);
		// System.out.println(fileUpload);
		//
		// System.out.print("Beans:");
		// for (String string : names) {
		// System.out.print(string + ",");
		// }

		// System.out.println();
		context.start();

		 while (true)
		    {
		
				System.out.println("Press any key to exit.");
				try {
					int keyValue = System.in.read();
					
					System.out.println("keyValule=" + keyValue);
					
					if(keyValue==113){
						context.close();
						break;
					}
					
					
				} catch (IOException e) {
					e.printStackTrace();
				}
		
			}
	}
}

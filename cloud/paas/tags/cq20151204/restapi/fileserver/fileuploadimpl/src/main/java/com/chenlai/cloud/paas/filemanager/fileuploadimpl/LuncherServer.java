package com.chenlai.cloud.paas.filemanager.fileuploadimpl;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.commons.io.IOUtils;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.chenlai.cloud.paas.filemanager.fileupload.IFileUpload;

public class LuncherServer {

	public static void main(String[] args) {
		String configLocation = "classpath:fileuploadprovider.xml";
		// String configLocation = "file:/data/service/conf/fileuploadprovider.xml";
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(configLocation);
		String[] names = context.getBeanDefinitionNames();
		System.out.print("Beans:");
		for (String string : names) {
			System.out.print("[beanName:" + string + "],");
		}

		context.start();
		//
		IFileUpload fileUpload = (IFileUpload) context.getBean("fileUploadService");
		try {
			fileUpload.uploadFile("2", "aaa", "collBill.txt", IOUtils.toByteArray(new FileInputStream("d:\\dcollBill.txt")));
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		}
		System.out.println(fileUpload.getVersionByProductCode("WSA"));
		// System.out.println();

		System.out.println("Press any key to exit.");
		try {
			System.in.read();
			context.close();

		} catch (IOException e) {
			e.printStackTrace();
		}

	}
}

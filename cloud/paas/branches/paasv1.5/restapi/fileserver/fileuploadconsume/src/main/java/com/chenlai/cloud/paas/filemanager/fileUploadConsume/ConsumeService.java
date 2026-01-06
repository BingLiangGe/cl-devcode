/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.filemanager.fileUploadConsume;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.commons.io.IOUtils;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.chenlai.cloud.paas.filemanager.fileupload.IFileUpload;



/**
 * 文件上传具体实现
 * 
 * @author Demo Yan
 */

public class ConsumeService {

	public static void main(String[] args) throws FileNotFoundException, IOException {
		String configLocation = "classpath:consumer.xml";
		ApplicationContext context = new ClassPathXmlApplicationContext(configLocation);
		IFileUpload fileUpload = (IFileUpload) context.getBean("fileuploadservice");
		String fileName = fileUpload.uploadFile("1212", "ems", "collBill.txt", IOUtils.toByteArray(new FileInputStream("d:\\collBill.txt")));
		System.out.println(fileName);
		// System.out.println(fileUpload.deleteFile("ems", "collBill.txt", "1212"));
		// System.out.println("fileName==" + fileUpload.queryFilePath("test", "1000", "34534"));
		// String[] names = context.getBeanDefinitionNames();
		// System.out.print("Beans:");
		// for (String string : names) {
		// System.out.print(string);
		// System.out.print(",");
		// }
		// fileUpload.uploadFile("test", "1000", "34534", IOUtils.toByteArray(new FileInputStream("d:\\collBill.txt")));
		System.out.println("successfully");
		System.exit(0);

	}
}

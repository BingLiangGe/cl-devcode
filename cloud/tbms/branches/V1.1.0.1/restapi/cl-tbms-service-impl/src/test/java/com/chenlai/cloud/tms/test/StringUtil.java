/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.test;

import java.io.File;

/**
 * 字符串的帮助类
 * 
 * @author Terry.Zhong
 */
public class StringUtil {
	public static void main(String[] args) {
		String path = "D:\\devcode\\cloud\\paas\\trunk\\restapi\\platform\\cl-platform-service-impl\\src\\main\\resources\\mapper";
		File file = new File(path);
		File[] tempList = file.listFiles();

		for (int i = 0; i < tempList.length; i++) {
			if (tempList[i].isFile()) {
				System.out.println("<mapper resource=\"mapper/" + tempList[i].getName() + "\"/>");
			}
		}
	}
}

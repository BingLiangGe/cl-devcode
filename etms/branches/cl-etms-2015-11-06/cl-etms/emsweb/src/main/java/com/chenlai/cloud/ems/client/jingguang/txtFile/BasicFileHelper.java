/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.client.jingguang.txtFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * TXT文件的处理
 * 
 * @author lance.lin
 */
public class BasicFileHelper {

	private final static String FILE_RY = "RY.TXT";

	private final static String FILE_USER = "USER.TXT";

	private final static String FILE_VERSION = "Version.txt";

	private final static String FILE_ZD = "ZD.TXT";

	private static Integer isBarUserZero = 0;// 巴枪用户标识:1是,0否

	private static Integer isBarUserOne = 1;// 巴枪用户标识:1是,0否

	private static Logger logger = LoggerFactory.getLogger(BasicFileHelper.class);

	/**
	 * 
	 * 解析目录下 Version.txt文件内容
	 *
	 * @param dirPath
	 * @return
	 */
	public static String parserVersion(String dirPath) {
		List<String> resultLines = readerFile(dirPath, FILE_VERSION);
		if (resultLines != null && !resultLines.isEmpty()) {
			String version = resultLines.get(0);
			return version.replace(".", "-");
		}
		return null;
	}

	/**
	 * 
	 * 解析目录下 RY.txt文件内容
	 *
	 * @param dirPath
	 * @return
	 */
	public static List<TxtBasicsPublicBG> parserRY(String dirPath, Date updateTime, Integer tenantId) {
		return parserResult(dirPath, FILE_RY, updateTime, tenantId, null, null);
	}

	/**
	 * 
	 * 解析目录下 USER.txt文件内容
	 *
	 * @param dirPath
	 * @return
	 */
	public static List<TxtBasicsPublicBG> parserUser(String dirPath, Date updateTime, Integer tenantId, String siteCode) {
		return parserResult(dirPath, FILE_USER, updateTime, tenantId, null, siteCode);
	}

	/**
	 * 
	 * 解析目录下 ZD.txt文件内容
	 *
	 * @param dirPath
	 * @return
	 */
	public static List<TxtBasicsPublicBG> parserZD(String dirPath, Date updateTime, Integer tenantId, String payCenter) {
		return parserResult(dirPath, FILE_ZD, updateTime, tenantId, payCenter, null);
	}

	private static List<TxtBasicsPublicBG> parserResult(String dirPath, String file, Date updateTime, Integer tenantId, String payCenter,
			String siteCode) {
		List<String> contextList = readerFile(dirPath, file);
		List<TxtBasicsPublicBG> resultList = new ArrayList<TxtBasicsPublicBG>();
		if (contextList == null || contextList.isEmpty()) {
			return resultList;
		}
		TxtBasicsPublicBG txtBasicsPublicBG = null;
		for (String contextLine : contextList) {
			txtBasicsPublicBG = new TxtBasicsPublicBG();
			if (!StringUtils.contains(contextLine, ",")) {
				continue;
			}
			String[] contextArr = StringUtils.split(contextLine, ",");
			if (contextArr.length != 2) {
				continue;
			}
			String code = contextArr[0].trim();
			String name = contextArr[1].trim();
			if (StringUtils.isBlank(code) || StringUtils.isBlank(name)) {
				continue;
			}
			if (FILE_RY.equals(file)) {
				// 设置人员编号,名称
				txtBasicsPublicBG.setUserCode(code);
				txtBasicsPublicBG.setUserName(name);
				txtBasicsPublicBG.setIsBarUser(isBarUserZero);
			} else if (FILE_USER.equals(file)) {
				// 设置账号,密码,巴枪用户标识:1是,0否
				txtBasicsPublicBG.setUserCode(code);
				txtBasicsPublicBG.setPassword(name);
				txtBasicsPublicBG.setSiteCode(siteCode);
				txtBasicsPublicBG.setIsBarUser(isBarUserOne);

			} else if (FILE_ZD.equals(file)) {
				// 网点编号,名称
				txtBasicsPublicBG.setSiteCode(code);
				txtBasicsPublicBG.setSiteName(name);
				txtBasicsPublicBG.setPayCenter(payCenter);
			}
			txtBasicsPublicBG.setTenantId(tenantId);
			txtBasicsPublicBG.setUpdateTime(updateTime);
			resultList.add(txtBasicsPublicBG);
		}
		return resultList;
	}

	/**
	 * 
	 * 读取文件内容
	 *
	 * @param dirPath
	 * @param fileName
	 * @return
	 */
	private static List<String> readerFile(String dirPath, String fileName) {
		try {
			File readFile = new File(dirPath, fileName);
			// 文件不存在错误
			if (!readFile.exists()) {
				logger.debug("File is not exists [{}{}{}]", dirPath, File.separator, fileName);
				return null;
			} else if (readFile.isDirectory()) { // 判断是否为文件夹,如果是文件夹则删除文件夹
				logger.debug("[{}{}{}] is directory, delete this directory.", dirPath, File.separator, fileName);
				FileUtils.deleteDirectory(readFile);
				return null;
			}
			// 判断文件是否有权限读取
			if (!readFile.canRead()) {
				logger.error("[{}{}{}] File content con't read.", dirPath, File.separator, fileName);
				return null;
			}
			return FileUtils.readLines(readFile, "GBK");
		} catch (IOException e) {
			logger.error("Failed to read file contents ：", e);
			return null;
		}
	}

	/**
	 * 
	 * 移动基础资料文件
	 *
	 * @param srcDir 原文件夹
	 * @param destDir 目标文件夹
	 * @param version 版本号
	 */
	public static void moveBasicFile(String srcDir, String destDir, String version) {
		try {
			// 目标文件夹
			File destDirFile = new File(destDir + File.separator + version);
			// 如果文件夹存在就删除
			if (destDirFile.exists()) {
				FileUtils.deleteDirectory(destDirFile);
			}
			// 移动人员文件
			File srcFile = new File(srcDir, FILE_RY);
			if (srcFile.exists())
				FileUtils.moveFileToDirectory(srcFile, destDirFile, true);
			// 移动用户文件
			srcFile = new File(srcDir, FILE_USER);
			if (srcFile.exists())
				FileUtils.moveFileToDirectory(srcFile, destDirFile, true);
			// 移动站点文件
			srcFile = new File(srcDir, FILE_ZD);
			if (srcFile.exists())
				FileUtils.moveFileToDirectory(srcFile, destDirFile, true);
			// 移动版本文件
			srcFile = new File(srcDir, FILE_VERSION);
			if (srcFile.exists())
				FileUtils.moveFileToDirectory(srcFile, destDirFile, true);
		} catch (IOException e) {
			logger.error("Move BasicFile Error: ", e);
		}
	}

	/**
	 * 
	 * 移动文件
	 *
	 * @param srcFile 源文件
	 * @param destFile 目标文件
	 * @throws IOException
	 */
	public static void moveFile(File srcFile, File destFile) throws IOException {
		// 如果文件存则则删除
		if (destFile.exists()) {
			destFile.delete();
		}
		FileUtils.moveFile(srcFile, destFile);
	}

	/**
	 * 
	 * 移动文件夹下面的文件
	 *
	 * @param srcFile 源文件夹
	 * @param destFile 目标文件夹
	 * @throws IOException
	 */
	public static void moveDir(String srcDirPath, String destDirPath) throws IOException {
		// 开始文件夹
		File srcDirFile = new File(srcDirPath);
		// 移动文件
		File[] files = srcDirFile.listFiles();
		for (File srcFile : files) {
			FileUtils.moveFileToDirectory(srcFile, new File(destDirPath), true);
		}
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.client.jingguang.txtFile;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 定时任务类
 * 
 * @author Summer.wu
 */
@Component
public class TxtTimedTask {
	@Autowired
	private ITxtFileOperationService txtFileOperationService;

	@Value("#{properties['timetask.open']}")
	private Boolean timeTask;// 定时任务开关

	private static Logger logger = LoggerFactory.getLogger(TxtTimedTask.class);

	/**
	 * 从ftp上下载数据下来保存到本地数据库
	 * 
	 */
	public void download() {
		// 每30分钟执行一次
		Date date = new Date();
		DateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String time = format.format(date);
		logger.debug("Download Ftp: {}", time);
		if (timeTask) {
			txtFileOperationService.downLoadTxt();
		}
	}

	/**
	 * 本地上传数据到ftp
	 * 
	 */
	public void upload() {
		Date date = new Date();
		DateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String time = format.format(date);
		System.out.println("上传" + time);
		// 每5分钟执行一次
		if (timeTask) {
			txtFileOperationService.upLoadTxt();
		}
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.api;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Map;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.annotation.DisableAuth;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.util.FormVaild;
//import com.chenlai.cloud.ems.util.PropertiesUtils;
import com.chenlai.cloud.ems.util.ResultMapUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;

/**
 * PAD异常日志上传接口
 * 
 * @auther swing.luo
 */
@RestController
public class PADLogController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 文件上传根目录
	 */
	@Value("#{properties['pda.log.dir']}")
	private String PDA_LOG_DIR;

	private final static String CHARSET_NAME = "UTF-8";

	/**
	 * 
	 * PAD日志上传接口
	 *
	 * @param filename
	 * @param filecontent
	 * @return
	 */
	@DisableAuth
	@RequestMapping(value = "/crashlog/upload")
	public Map<String, Object> logger(String filename, String filecontent) {
		// 参数验证
		FormVaild.validNull(filename, MessageConstant.CODE_20003);
		// FormVaild.validValue(filename, "^\\d+-\\w+-\\d+.[a-zA-Z]+$", MessageConstant.CODE_20005);
		FormVaild.validNull(filecontent, MessageConstant.CODE_20004);

		if (log.isInfoEnabled()) {
			log.info("文件名：filename = " + filename + "文件内容: filecontent" + filecontent);
		}
		File file = null;
		OutputStream output = null;
		try {
			// 文件上传路径
			file = new File(builderLogPath(filename));
			// 判断文件夹是否存在，不存在则创建
			if (!file.getParentFile().exists()) {
				synchronized (file) {
					if (!file.getParentFile().exists()) {
						file.getParentFile().mkdirs();
					}
				}
			}
			output = new FileOutputStream(file);
			IOUtils.write(filecontent.getBytes(CHARSET_NAME), output);
			// 关闭文件流
			output.flush();
			output.close();
		} catch (Exception e) {
			log.error("PAD日志上传异常", e);
			throw new ChenLaiException(e, MessageConstant.CODE_20002);
		} finally {
			filename = null;
			filecontent = null;
			file = null;
			output = null;
		}
		return ResultMapUtils.getSuccessMap();
	}

	/**
	 * 
	 * 获取租户图片上传路径
	 *
	 * @param filename
	 * @return
	 */
	private String builderLogPath(String filename) {
		StringBuffer path = new StringBuffer();
		path.append(StringUtils.removeEnd(PDA_LOG_DIR, "/")).append("/").append(filename);
		return path.toString();
	}

}

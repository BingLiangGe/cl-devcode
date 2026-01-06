/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pdacrashlog;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.authentication.annotation.DisableAuth;
import com.chenlai.cloud.paas.common.message.MessageHelper;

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
		Map<String, Object> result = new HashMap<String, Object>();
		// 参数验证
		if (StringUtils.isEmpty(filename)) {
			result.put("status", 0);
			result.put("messsage", MessageHelper.getMessage("pda_20003"));
			return result;
		}
		if (StringUtils.isEmpty(filecontent)) {
			result.put("status", 0);
			result.put("messsage", MessageHelper.getMessage("pda_20004"));
			return result;
		}
		if (log.isInfoEnabled()) {
			log.info("文件名：filename = " + filename + "文件内容: filecontent" + filecontent);
		}
		File file = null;
		OutputStream output = null;
		try {
			file = new File(PDA_LOG_DIR);
			if (!file.exists()) {
				file.mkdirs();
			}
			output = new FileOutputStream(PDA_LOG_DIR + File.separator + filename);
			IOUtils.write(filecontent.getBytes(CHARSET_NAME), output);
			result.put("status", 1);
			result.put("messsage", MessageHelper.getMessage("pda_20001"));
			// 关闭文件流
			output.flush();
			output.close();
		} catch (Exception e) {
			log.error("PAD日志上传异常", e);
			result.put("status", 0);
			result.put("messsage", MessageHelper.getMessage("pda_20002"));
		} finally {
			filename = null;
			filecontent = null;
			file = null;
			output = null;
		}
		return result;
	}
}

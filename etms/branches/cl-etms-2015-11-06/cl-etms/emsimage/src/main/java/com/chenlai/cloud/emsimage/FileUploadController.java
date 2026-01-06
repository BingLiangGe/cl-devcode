/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.emsimage;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

import com.chenlai.cloud.ems.util.CacheUtils;

/**
 * 该Servlet用户从PDA端接收上传的图片。
 * 
 * @auther Demo Yan
 */
@RestController
public class FileUploadController {

	private Logger logger = LoggerFactory.getLogger(FileUploadController.class);

	/**
	 * 文件上传根目录
	 */
	@Value("#{properties['upload.dir']}")
	private String UPLOAD_DIR;

	@Value("#{properties['upload.pic.maxsize']}")
	private int File_Size_Max = 100;

	private final static int KB = 1024;

	/**
	 * 图片名称规则
	 */
	public static final String PICNAME = "^[A-Za-z0-9]+(-){1}[A-Za-z0-9]+(-){1}[0-9]+(-){1}[0-9]{8}(-){1}[A-Za-z0-9]+\\.(jpg|bmp|gif|ico|pcx|jpeg|tif|png|raw|tga)$";

	@RequestMapping("/imageUpload.do")
	public Map<String, String> imageUpload(String authtoken, MultipartHttpServletRequest request) {
		Map<String, String> result = new HashMap<String, String>();
		result.put("status", "1");
		result.put("message", "上传成功！");
		try {
			// 认证请求是否合法
			if (StringUtils.isBlank(authtoken) || CacheUtils.getAttr(authtoken) == null) {
				result.put("status", "9");
				result.put("message", "认证失败！");
				return result;
			}
			Iterator<String> fileNames = request.getFileNames();
			while (fileNames.hasNext()) {
				List<MultipartFile> upfiles = request.getFiles(fileNames.next());
				for (MultipartFile multFile : upfiles) {
					CommonsMultipartFile upFile = (CommonsMultipartFile) multFile;
					String fileName = upFile.getFileItem().getName();
					Pattern pattern = Pattern.compile(PICNAME, Pattern.CASE_INSENSITIVE);
					Matcher matcher = pattern.matcher(fileName);
					if (!matcher.find()) {
						result.put("status", "0");
						result.put("message", "图片名称不符合规范！");
						return result;
					}
					// 单个文件大小不能超过100kb
					if (upFile.getSize() > (File_Size_Max * KB)) {
						result.put("status", "0");
						result.put("message", "文件不能超过100K");
						return result;
					}
					// 文件上传
					String filePath = getUploadPath(fileName);
					File destFile = new File(filePath);
					if (!destFile.getParentFile().exists()) {
						synchronized (destFile) {
							if (!destFile.getParentFile().exists()) {
								destFile.getParentFile().mkdirs();
							}
						}
					}
					upFile.transferTo(destFile);
				}
			}
		} catch (Exception e) {
			logger.debug("EmsImage 图片上传错误", e);
			result.put("status", "0");
			result.put("message", "上传文件失败，请联系管理员！");
		}
		return result;
	}

	private String getUploadPath(String fileName) throws IOException {
		// 处理文件目录结尾是否存在"/"，不存在则加上"/"
		String rootDir = StringUtils.replace(UPLOAD_DIR, "\\", "/");
		if (!rootDir.endsWith("/")) {
			rootDir += "/";
		}
		return new StringBuffer(rootDir).append(StringUtils.replace(fileName, "-", "/")).toString();
	}
}

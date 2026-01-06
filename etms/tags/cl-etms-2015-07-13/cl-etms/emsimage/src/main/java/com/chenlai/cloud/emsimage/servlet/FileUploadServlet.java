/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.emsimage.servlet;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadBase;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.commons.lang.StringUtils;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.emsimage.util.PropertiesUtils;
import com.chenlai.cloud.paas.service.dubbserviceconsume.DubboServerUtil;

/**
 * 该Servlet用户从PDA端接收上传的图片。
 * 
 * @auther Demo Yan
 */
@WebServlet(name = "imageUpload", urlPatterns = "/imageUpload.do", loadOnStartup = 1)
public class FileUploadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private static final String TOKEN = "token";

	private static final String SESSION_USER = "session_user";

	/**
	 * 文件上传根目录
	 */
	private final static String UPLOAD_DIR = PropertiesUtils.getStringValue("upload.dir");

	/**
	 * 临时路径
	 */
	// private final static String TEMP_DIR = PropertiesUtils.getStringValue("upload.tempdir");

	private final static int KB = 1024;

	private final static int File_Size_Max = 100;

	/**
	 * 图片名称规则
	 */
	public static final String PICNAME = "^[A-Za-z0-9]+(-){1}[A-Za-z0-9]+(-){1}[0-9]+(-){1}[0-9]{8}(-){1}[A-Za-z0-9]+\\.(jpg|bmp|gif|ico|pcx|jpeg|tif|png|raw|tga)$";

	@Override
	public void init() throws ServletException {
		super.init();
	}

	@Override
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

	@Override
	public void doPost(HttpServletRequest request, HttpServletResponse response) {

		response.setHeader("Content-type", "application/json;charset=UTF-8");
		response.setCharacterEncoding("utf-8");
		response.setContentType("application/json");

		PrintWriter out = null;
		DiskFileItemFactory df = new DiskFileItemFactory();

		ServletFileUpload sf = new ServletFileUpload(df);
		sf.setHeaderEncoding("UTF-8");// 处理文件名中文
		sf.setFileSizeMax(KB * File_Size_Max);// 上传文件最大为100k

		Map<String, String> result = new HashMap<String, String>();
		result.put("status", "1");
		result.put("message", "上传成功！");

		// Jedis jedis = pool.getResource();

		// 解析
		List<FileItem> fileItems = null;
		try {
			out = response.getWriter();
			fileItems = sf.parseRequest(request);

			boolean isAuthenrized = false;

			/**
			 * 首先检查token，如果没有token或者token过期，则直接退出 主要原因是： 如果客户先发图片，再发token，这样会把图片先保存然后再告诉客户没有认证
			 */

			for (FileItem fileItem : fileItems) {
				if (fileItem.isFormField()) {
					String itemName = fileItem.getFieldName();
					if (itemName.equals(TOKEN)) {
						String tokenValue = fileItem.getString("utf-8");

						// 判断是否为token，如果是token，则在Redis去检查token，如果不在redis中，直接退出
						if (DubboServerUtil.cacheServer.getValueByKey(SESSION_USER + ":" + tokenValue) != null) {

							result.put("status", "9");
							result.put("message", "认证失败！");
							isAuthenrized = false;
						} else {
							isAuthenrized = true;
						}
						break;
					}
				}
			}

			// 认证通过，下面只处理图片
			if (isAuthenrized) {
				// 遍历
				for (FileItem fileItem : fileItems) {

					if (!fileItem.isFormField()) {
						String fileName = fileItem.getName();

						// 此处检查图片名称是否符合规范
						Pattern pattern = Pattern.compile(PICNAME, Pattern.CASE_INSENSITIVE);
						Matcher matcher = pattern.matcher(fileName);
						if (!matcher.find()) {
							result.put("status", "0");
							result.put("message", "图片名称不符合规范！");
							break;
						}
						;

						// 此处生成存储文件路径
						String filePath = getUploadPath(fileName);

						// 判断文件目录是否存在，不存在则创建,特别注意在多线程下的情况
						File upFile = new File(filePath);
						if (!upFile.getParentFile().exists()) {
							synchronized (upFile) {
								if (!upFile.getParentFile().exists()) {
									upFile.getParentFile().mkdirs();
								}
							}
						}
						// 写文件到磁盘
						fileItem.write(upFile);
					}
				}
			}

		} catch (FileUploadBase.FileSizeLimitExceededException e) {
			result.put("status", "0");
			result.put("message", "文件不能超过100K");
		} catch (FileUploadException e1) {
			result.put("status", "0");
			result.put("message", "上传文件失败，请联系管理员！");
		} catch (Exception e) {
			result.put("status", "0");
			result.put("message", "上传文件失败，请联系管理员！");
		}

		out.write(JSON.toJSONString(result));
		out.flush();
		out.close();
	}

	private static String getUploadPath(String fileName) throws IOException {
		// 处理文件目录结尾是否存在"/"，不存在则加上"/"
		String rootDir = StringUtils.replace(UPLOAD_DIR, "\\", "/");
		if (!rootDir.endsWith("/")) {
			rootDir += "/";
		}
		return new StringBuffer(rootDir).append(StringUtils.replace(fileName, "-", "/")).toString();
	}
}

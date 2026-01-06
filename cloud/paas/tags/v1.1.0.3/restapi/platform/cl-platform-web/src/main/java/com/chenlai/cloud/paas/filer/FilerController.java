/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.filer;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.Plupload;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.util.PluploadUtil;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.filemanager.fileupload.IFileUpload;

/**
 * TODO 文件上传类
 *
 * @author summer.wu
 */
@RestController
@RequestMapping("/filer")
public class FilerController {

	@Autowired
	private IFileUpload fileUpload;

	/**
	 * 文件上传
	 *
	 * @param plupload
	 * @param request
	 * @throws IllegalStateException
	 * @throws IOException
	 */
	@RequestMapping(value = "/upload", method = RequestMethod.POST)
	public Object uploadFile(Plupload plupload, HttpServletRequest request) throws IllegalStateException, IOException {
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		String tenantId = sessionUser.getTenantId().toString();
		plupload.setRequest(request);
		InputStream in = PluploadUtil.uploadStream(plupload);
		String fileName = plupload.getName();
		byte[] bytes = toByteArray(in);

		String disFileName = fileUpload.uploadFile(tenantId, "TMS", fileName, bytes);
		return disFileName;
	}

	/**
	 * 删除上传文件
	 *
	 * @param plupload
	 * @param request
	 * @throws IllegalStateException
	 * @throws IOException
	 */
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public Object deleteFile(HttpServletRequest request, @RequestParam String url) throws IllegalStateException, IOException {
		String tenantId = RedisCacheUtils.getUser(request).getTenantId().toString();
		Integer delStatus = fileUpload.deleteFile("TMS", url, tenantId);
		return delStatus;
	}

	/**
	 * TODO.Hepler
	 */
	public static byte[] toByteArray(InputStream input) throws IOException {
		ByteArrayOutputStream output = new ByteArrayOutputStream();
		byte[] buffer = new byte[4096];
		int n = 0;
		while (-1 != (n = input.read(buffer))) {
			output.write(buffer, 0, n);
		}
		return output.toByteArray();
	}

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.client.jingguang.ftp;

import java.io.File;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * ftp接口实现类
 * 
 * @author summer.wu
 */
@Service("ftpService")
public class FtpServiceImpl implements IFtpService {
	@Value("#{properties['ftp.ip']}")
	private String ip;// 服务器IP地址

	@Value("#{properties['ftp.port']}")
	private int port;// 端口号

	@Value("#{properties['ftp.download.username']}")
	private String FTPDownloadUserName; // 下载用户名

	@Value("#{properties['ftp.download.password']}")
	private String FTPDownloadPassWord;// 下载密码

	@Value("#{properties['ftp.upload.username']}")
	private String FTPUploadUserName; // 上传用户名

	@Value("#{properties['ftp.upload.password']}")
	private String FTPUploadPassWord;// 上传密码

	@Value("#{properties['ftp.savafile.localpath']}")
	private String localSavePath;// 下载文件本地保存目录

	@Value("#{properties['ftp.uploadfile.path']}")
	private String uploadPath;// 上传文件本地保存目录

	@Override
	public void downFile() {
		FtpUtils ftp = new FtpUtils();
		ftp.downloadFiles(ip, port, FTPDownloadUserName, FTPDownloadPassWord, localSavePath);
	}

	@Override
	public int upload() {
		File[] files = null;
		File uploadFiles = new File(uploadPath);
		if (uploadFiles.isDirectory()) {
			files = uploadFiles.listFiles();
		}
		FtpUtils ftp = new FtpUtils();
		int successCount = ftp.upLoadFiles(files, ip, port, FTPUploadUserName, FTPUploadPassWord);
		return successCount;
	}

}

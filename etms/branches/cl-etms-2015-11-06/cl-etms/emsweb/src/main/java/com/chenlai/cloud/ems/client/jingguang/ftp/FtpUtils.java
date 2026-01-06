/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.client.jingguang.ftp;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.alibaba.dubbo.common.json.ParseException;

/**
 * ftp操作类
 * 
 * @author summer.wu
 */
public class FtpUtils {

	private static FTPClient ftpClient;

	private final static String strencoding = "GBK";

	private final String usertxt = "USER.TXT";

	private final String zdtxt = "ZD.TXT";

	private final String rytxt = "RY.TXT";

	private final String versiontxt = "Version.txt";

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	/**
	 * init ftp servere
	 */
	public FtpUtils() {
	}

	/**
	 * 从京广客户FTP下载文件
	 *
	 * @param ip
	 * @param port
	 * @param FTPUploadUserName
	 * @param FTPDownloadPassWord
	 * @param localSavePath ：下载文件本地保存路径
	 * @return
	 */
	public Boolean downloadFiles(String ip, int port, String FTPUploadUserName, String FTPDownloadPassWord, String localSavePath) {
		this.connectServer(ip, port, FTPUploadUserName, FTPDownloadPassWord, null);
		FTPFile file = getFile("/");

		if (file != null) {
			logger.debug("FTP:download directory {} ", file.getName());
		} else {
			logger.debug("FTP:not found download directory ");
			return false;
		}

		return creatFile(file, localSavePath);
	}

	/**
	 * 上传文件给京广客户FTP
	 *
	 * @param files ：上传的文件
	 * @param ip
	 * @param port
	 * @param FTPDownloadUserName
	 * @param FTPUploadPassWord
	 * @return int :返回上传成功的文件个数
	 */
	public int upLoadFiles(File[] files, String ip, int port, String FTPDownloadUserName, String FTPUploadPassWord) {
		int successCount = 0;// 上传成功的文件个数
		if (files == null || files.length == 0) {
			return successCount;
		}
		try {
			this.connectServer(ip, port, FTPDownloadUserName, FTPUploadPassWord, null);
			for (int i = 0; i < files.length; i++) {

				FileInputStream fis = null;
				fis = new FileInputStream(files[i]);
				// 设置上传目录
				ftpClient.changeWorkingDirectory("/");
				ftpClient.setBufferSize(1024);
				ftpClient.setControlEncoding(strencoding);
				// 设置文件类型（二进制）
				ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
				ftpClient.enterLocalPassiveMode();// 每次数据连接之前，ftp client告诉ftp server开通一个端口来传输数据
				Boolean resultBoolean = ftpClient.storeFile(files[i].getName(), fis);
				if (resultBoolean) {
					successCount += 1;
				}
				fis.close();
			}
		} catch (IOException e) {
			logger.error("FTP ERROR: ", e);
		} finally {
			this.closeServer();
		}
		return successCount;
	}

	/**
	 * 连接到服务器
	 *
	 * @param ip
	 * @param port
	 * @param userName
	 * @param userPwd
	 * @param path
	 */
	public void connectServer(String ip, int port, String userName, String userPwd, String path) {
		ftpClient = new FTPClient();
		try {
			// 连接
			ftpClient.connect(ip, port);
			// 登录
			ftpClient.login(userName, userPwd);
			if (path != null && path.length() > 0) {
				// 跳转到指定目录
				ftpClient.changeWorkingDirectory(path);
			}
			if (ftpClient.isConnected()) {
				System.out.println("ftp已登录上！");
			}
		} catch (SocketException e) {
			logger.error("FTP ERROR: ", e);
			this.closeServer();
		} catch (IOException e) {
			logger.error("FTP ERROR: ", e);
			this.closeServer();
		}
	}

	/**
	 * 断开ftp连接
	 * 
	 */
	public void closeServer() {
		if (ftpClient.isConnected()) {
			try {
				ftpClient.logout();
				ftpClient.disconnect();
				if (!ftpClient.isConnected()) {
					System.out.println("ftp已断开连接");
				}
			} catch (IOException e) {
				logger.error("FTP ERROR: ", e);
			}
		}
	}

	/**
	 * 读取指定目录下的文件名
	 *
	 * @param path
	 * @return List<String> ：文件名
	 */
	public List<String> getFileList(String path) {
		List<String> fileLists = new ArrayList<String>();
		// 获得指定目录下所有文件名
		FTPFile[] ftpFiles = null;
		try {
			ftpClient.enterLocalPassiveMode();// 每次数据连接之前，ftp client告诉ftp server开通一个端口来传输数据
			ftpFiles = ftpClient.listFiles(path);
		} catch (IOException e) {
			logger.error("FTP ERROR: ", e);
			this.closeServer();
		}
		for (int i = 0; ftpFiles != null && i < ftpFiles.length; i++) {
			FTPFile file = ftpFiles[i];
			if (file.isFile()) {
				fileLists.add(file.getName());
			}
		}
		return fileLists;
	}

	/**
	 * 拿到储存有USER.TXT ZD.TXT RY.TXT Version.txt的最新文件夹
	 *
	 * @param path
	 * @return
	 */
	public FTPFile getFile(String path) {
		FTPFile[] ftpFiles = null;
		FTPFile okFile = null;
		try {
			// 获得指定目录下所有文件名
			ftpClient.enterLocalPassiveMode();// 每次数据连接之前，ftp client告诉ftp server开通一个端口来传输数据
			ftpFiles = ftpClient.listFiles(path);
			List<FTPFile> fileLs = new ArrayList<FTPFile>();
			for (int i = 0; i < ftpFiles.length; i++) {
				FTPFile file = ftpFiles[i];
				if (file != null && file.isDirectory()) {
					fileLs.add(file);
				}
			}
			if (fileLs == null || fileLs.size() == 0) {
				return null;
			}
			okFile = verifyFile(bubbleSort(fileLs));// 按照时间先后顺序排序以及拿到正确的数据
		} catch (Exception e) {
			logger.error("FTP ERROR: ", e);
			this.closeServer();
		}
		return okFile;
	}

	/**
	 * 下载到本地
	 *
	 * @param file
	 * @return
	 */
	public Boolean creatFile(FTPFile file, String localSavePath) {
		Boolean result = false;
		// 获得指定目录下所有文件名
		String childPath = "/" + file.getName();
		FTPFile[] ftpFileChilds = null;
		try {
			ftpClient.enterLocalPassiveMode();// 每次数据连接之前，ftp client告诉ftp server开通一个端口来传输数据
			ftpFileChilds = ftpClient.listFiles(childPath);
			// 每次下载文件之前先删除文件夹里所有的文件
			if (ftpFileChilds != null && ftpFileChilds.length > 0) {
				File fileObj = new File(localSavePath);
				if (!fileObj.exists() && !fileObj.isDirectory()) {// 目录不存在就创建一个
					fileObj.mkdir();
				}
				File[] files = fileObj.listFiles();
				if (files != null && files.length > 0) {
					for (File delFile : files) {
						delFile.delete();
					}
				}
			}
			// 下载ftp上面的txt文件
			ftpClient.changeWorkingDirectory(childPath);// 跳转到指定目录
			for (FTPFile ff : ftpFileChilds) {
				logger.debug("FTP download file path:{}/{} ", childPath, ff.getName());
				File localFile = new File(localSavePath + "/" + ff.getName());
				OutputStream is = new FileOutputStream(localFile);
				ftpClient.retrieveFile(ff.getName(), is);
				result = true;
				is.close();
			}
		} catch (IOException e) {
			logger.error("FTP creatFile error ", e);
			this.closeServer();
		} finally {
			if (ftpClient.isConnected()) {
				try {
					ftpClient.logout();
					ftpClient.disconnect();
				} catch (IOException e) {
					logger.error("FTP ERROR: ", e);
				}
			}
		}
		return result;
	}

	/**
	 * 验证文件夹是否只含有USER.TXT ZD.TXT RY.TXT Version.txt这四个文件
	 *
	 * @param fileLs
	 * @return
	 */
	public FTPFile verifyFile(List<FTPFile> fileLs) {
		for (int i = 0; i < fileLs.size(); i++) {
			try {
				String childPath = "/" + fileLs.get(i).getName();
				FTPFile[] ftpFileChilds = null;
				// 获得指定目录下所有文件名
				ftpClient.enterLocalPassiveMode();// 每次数据连接之前，ftp client告诉ftp server开通一个端口来传输数据
				ftpFileChilds = ftpClient.listFiles(childPath);
				if (ftpFileChilds.length != 4) {
					continue;
				}
				int verifyFile = 0;
				for (int j = 0; j < ftpFileChilds.length; j++) {
					if ((usertxt).equals(ftpFileChilds[j].getName())) {
						verifyFile += 1;
					}
					if ((zdtxt).equals(ftpFileChilds[j].getName())) {
						verifyFile += 1;
					}
					if ((rytxt).equals(ftpFileChilds[j].getName())) {
						verifyFile += 1;
					}
					if ((versiontxt).equals(ftpFileChilds[j].getName())) {
						verifyFile += 1;
					}
				}
				if (verifyFile == 4) {
					return fileLs.get(i);
				}
			} catch (IOException e) {
				logger.error("FTP ERROR: ", e);
				this.closeServer();
			}
		}
		return null;
	}

	/**
	 * 针对文件的创建时间进行冒泡排序，时间最近的list的index最小
	 *
	 * @param ls
	 * @return List<FTPFile>
	 */
	public List<FTPFile> bubbleSort(List<FTPFile> ls) {
		FTPFile temp = null;
		for (int i = 0; i < ls.size(); i++) {// 趟数
			for (int j = 0; j < ls.size() - i - 1; j++) {// 比较次数
				if (ls.get(j).getTimestamp() == null) {
					ls.remove(j);
					continue;
				}
				if (ls.get(j + 1).getTimestamp() == null) {
					ls.remove(j + 1);
					continue;
				}
				if (ls.get(j).getTimestamp().getTimeInMillis() < ls.get(j + 1).getTimestamp().getTimeInMillis()) {// 交换位置
					temp = ls.get(j);
					ls.set(j, ls.get(j + 1));
					ls.set(j + 1, temp);
				}
			}
		}
		return ls;
	}

	/**
	 * @param fileName
	 * @return function:从服务器上读取指定的文件
	 * @throws ParseException
	 * @throws IOException
	 */
	public String readFile(String fileName) throws ParseException {
		InputStream ins = null;
		StringBuilder builder = null;
		try {
			// 从服务器上读取指定的文件
			ins = ftpClient.retrieveFileStream(fileName);
			BufferedReader reader = new BufferedReader(new InputStreamReader(ins, "GBK"));
			String line;
			builder = new StringBuilder(150);
			while ((line = reader.readLine()) != null) {
				builder.append(line);
			}
			reader.close();
			if (ins != null) {
				ins.close();
			}
			// 主动调用一次getReply()把接下来的226消费掉. 这样做是可以解决这个返回null问题
			ftpClient.getReply();
		} catch (IOException e) {
			logger.error("FTP ERROR: ", e);
			closeServer();
		}
		return builder.toString();
	}

	/**
	 * @param fileName function:删除文件
	 */
	public void deleteFile(String fileName) {
		try {
			ftpClient.deleteFile(fileName);
		} catch (IOException e) {
			logger.error("FTP ERROR: ", e);
			this.closeServer();
		}
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.service.impl;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FilenameUtils;
import org.csource.common.NameValuePair;
import org.csource.fastdfs.ClientGlobal;
import org.csource.fastdfs.ProtoCommon;
import org.csource.fastdfs.StorageClient;
import org.csource.fastdfs.StorageServer;
import org.csource.fastdfs.TrackerClient;
import org.csource.fastdfs.TrackerServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.alibaba.dubbo.common.utils.StringUtils;
import com.chenlai.entity.VendorApp;
import com.chenlai.service.IFileUploadService;

/**
 * 文件上传具体实现
 * 
 * @author Demo Yan
 */
@Service("fileUploadService")
public class FileUploadServiceImpl implements IFileUploadService {

	private StorageServer storageServer;

	private static final String REMOTE_FILENAME = "remote_filename";

	private static final String GROUP_NAME = "group_name";

	@Value("#{myProperties['path']}")
	private String UP_PATH;

	private static Logger logger = LoggerFactory.getLogger(FileUploadServiceImpl.class);

	@Autowired
	@Qualifier("fabricDBUtils")
	private FabricDBCPUtils fabricDBUtils;
	static {
		try {
			// 初始化配置文件
			ClientGlobal.init("/data/conf/cl_fileserver/fdfs_client.conf");
			// ClientGlobal.init("d:\\fdfs_client.conf");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private StorageClient getFastDFSClient() {
		StorageClient storageClient = null;
		try {
			TrackerClient trackerClient = new TrackerClient();
			TrackerServer trackerServer = trackerClient.getConnection();
			// 测试网络情况和服务器是否宕机
			if (!ProtoCommon.activeTest(trackerServer.getSocket())) {
				throw new IOException();
			}
			storageClient = new StorageClient(trackerServer, storageServer);
		} catch (IOException e) {
			logger.error("获取StorageClient对象异常", e);
		}
		return storageClient;
	}

	@Override
	public String uploadFile(Integer tenentId, String productName, String fileName, byte[] fileContent) {
		StorageClient storageClient = getFastDFSClient();
		FastDFSFile fastDFSFile = new FastDFSFile(productName + fileName, fileContent, FilenameUtils.getExtension(fileName));
		NameValuePair[] meta_list = new NameValuePair[3];
		meta_list[0] = new NameValuePair("width", "1");
		meta_list[1] = new NameValuePair("heigth", "0");
		meta_list[2] = new NameValuePair("author", "yanxin");
		String[] uploadResults = null;
		try {
			uploadResults = storageClient.upload_file(fastDFSFile.getContent(), fastDFSFile.getExt(), meta_list);
		} catch (IOException e) {
			logger.error("上传文件IO错误", e);
		} catch (Exception e) {
			logger.error("上传文件异常", e);
		}
		// 获取元数据
		String groupName = uploadResults[0]; // 取到group1的组
		String remoteFileName = uploadResults[1]; // 取到服务器的绝对路径
		String fileAbsolutePath = "http://" + UP_PATH + "/" + groupName + "/" + remoteFileName;
		fabricDBUtils.save(productName, fileName, tenentId, fileAbsolutePath);
		return fileAbsolutePath;
	}

	@Override
	public String queryFilePath(String productName, String fileName) {
		String filePath = null;
		if (!StringUtils.isEmpty(productName) && !StringUtils.isEmpty(fileName)) {
			try {
				filePath = fabricDBUtils.queryFilePath(productName, fileName);
			} catch (DataAccessException e) {
				logger.error("查询异常", e);
			}
		}
		return filePath;
	}

	@Override
	@Transactional(value = "txManager_common", propagation = Propagation.REQUIRED)
	public Integer delFileByProductCode(String productName, String fileName) throws IOException, Exception {
		StorageClient storageClient = getFastDFSClient();
		int result = 0;
		if (!StringUtils.isEmpty(productName) && !StringUtils.isEmpty(fileName)) {
			String filePath = queryFilePath(productName, fileName);
			if (!StringUtils.isEmpty(filePath)) {
				Map<String, String> fileInfoMap = getGroupNameAndFileName(filePath);
				result = storageClient.delete_file(fileInfoMap.get(GROUP_NAME), fileInfoMap.get(REMOTE_FILENAME));
			}
		}
		if (result == 0) {
			// 删除数据库记录
			fabricDBUtils.delete(productName, fileName);
		}
		return result;
	}

	@Override
	public byte[] getFileByteForFastDFS(String productName, String fileName) throws IOException, Exception {
		StorageClient storageClient = getFastDFSClient();
		byte[] fileBytes = null;
		String serverUrl = queryFilePath(productName, fileName);
		if (!StringUtils.isEmpty(serverUrl)) {
			Map<String, String> fileInfoMap = getGroupNameAndFileName(serverUrl);
			fileBytes = storageClient.download_file(fileInfoMap.get(GROUP_NAME), fileInfoMap.get(REMOTE_FILENAME));
		}
		return fileBytes;
	}

	@Override
	public void delFileByUrl(String productCode, String fileName) throws IOException, Exception {
		StorageClient storageClient = getFastDFSClient();
		String serverUrl = queryFilePath(productCode, fileName);
		Map<String, String> fileInfoMap = getGroupNameAndFileName(serverUrl);
		storageClient.delete_file(fileInfoMap.get(GROUP_NAME), fileInfoMap.get(REMOTE_FILENAME));
		fabricDBUtils.delByFileUrl(fileName);
	}

	private Map<String, String> getGroupNameAndFileName(String serverUrl) {
		Map<String, String> resultMap = new HashMap<String, String>();
		if (!StringUtils.isEmpty(serverUrl)) {
			String group_name = "";
			String remote_filename = "";
			String[] arrStr = serverUrl.split("//");
			String tempUrl = arrStr[1].substring(arrStr[1].indexOf("/") + 1, arrStr[1].length());
			group_name = tempUrl.substring(0, tempUrl.indexOf("/"));
			remote_filename = tempUrl.substring(tempUrl.indexOf("/") + 1);
			resultMap.put(GROUP_NAME, group_name);
			resultMap.put(REMOTE_FILENAME, remote_filename);
		}
		return resultMap;
	}

	/**
	 * 根据产品名称获取文件上传大小限制
	 * 
	 * @param productName
	 * @return
	 */
	@Override
	public int getUpFileMaxSize(String productName) {
		int fileSize = 0;
		if (!StringUtils.isEmpty(productName)) {
			try {
				fileSize = fabricDBUtils.getFileSizeByProductName(productName);
			} catch (DataAccessException e) {
				logger.error("读取文件大小异常", e);
			}
		}
		return fileSize;
	}

	@Override
	public String getVersionByProductCode(String productCode) {
		String version = "";
		if (!StringUtils.isEmpty(productCode)) {
			version = fabricDBUtils.getVersionByProductCode(productCode);
		}
		return version;
	}

	@Override
	public void upVersionByProductCode(String productCode, String upfilepath) {
		if (!StringUtils.isEmpty(productCode)) {
			fabricDBUtils.upVersionByProductCode(productCode, upfilepath);
		}
	}

	@Override
	public Map<String, String> getLinkByProductCode(String productCode) {
		Map<String, String> result = new HashMap<String, String>();
		if (!StringUtils.isEmpty(productCode)) {
			result = fabricDBUtils.getLinkByProductCode(productCode);
		}
		return result;
	}

	@Override
	public void saveVersion(VendorApp vendorApp) {
		if (null != vendorApp) {
			fabricDBUtils.saveVersion(vendorApp);
		}
	}
}

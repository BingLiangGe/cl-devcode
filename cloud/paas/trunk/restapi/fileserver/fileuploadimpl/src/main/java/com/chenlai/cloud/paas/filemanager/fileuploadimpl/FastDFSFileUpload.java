/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.filemanager.fileuploadimpl;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FilenameUtils;
import org.csource.common.NameValuePair;
import org.csource.fastdfs.ClientGlobal;
import org.csource.fastdfs.ServerInfo;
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
import com.chenlai.cloud.paas.filemanager.fileupload.IFileUpload;
import com.chenlai.cloud.paas.filemanager.fileupload.entity.VendorApp;

/**
 * 文件上传具体实现
 * 
 * @author Demo Yan
 */
@Service("fileUploadService")
public class FastDFSFileUpload implements IFileUpload {

	private static TrackerClient trackerClient;

	private static TrackerServer trackerServer;

	private static StorageServer storageServer;

	private static StorageClient storageClient;

	@Value("#{properties['path']}")
	private String UP_PATH;

	private static Logger logger = LoggerFactory.getLogger(FastDFSFileUpload.class);

	@Autowired
	@Qualifier("fabricDBUtils")
	private FabricDBCPUtils fabricDBUtils;
	static {
		try {

			// 初始化配置文件
			ClientGlobal.init("/data/service/conf/fdfs_client.conf");
			// ClientGlobal.init("d:\\fdfs_client.conf");

			trackerClient = new TrackerClient();
			trackerServer = trackerClient.getConnection();

			storageClient = new StorageClient(trackerServer, storageServer);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	@Transactional(value = "txManager_common", propagation = Propagation.REQUIRED)
	public String uploadFile(String tenentId, String productName, String fileName, byte[] fileContent) {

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
		// String filepath = queryFilePath(productName, fileName, tenentId);

		// if (!StringUtils.isEmpty(filepath)) {
		// fabricDBUtils.update(productName, remoteFileName, tenentId, fileAbsolutePath);
		// } else {
		// // 把上传记录保存到数据库
		// fabricDBUtils.save(productName, fileName, tenentId, fileAbsolutePath);
		// }

		fabricDBUtils.save(productName, fileName, tenentId, fileAbsolutePath);

		return fileAbsolutePath;

	}

	public static StorageServer[] getStoreStorages(String groupName) throws IOException {
		return trackerClient.getStoreStorages(trackerServer, groupName);
	}

	public static ServerInfo[] getFetchStorages(String groupName, String remoteFileName) throws IOException {
		return trackerClient.getFetchStorages(trackerServer, groupName, remoteFileName);
	}

	@Override
	public String queryFilePath(String productName, String fileName, String tenentId) {
		String filePath = null;
		if (!StringUtils.isEmpty(productName) && !StringUtils.isEmpty(fileName) && !StringUtils.isEmpty(tenentId)) {
			try {
				filePath = fabricDBUtils.queryFilePath(productName, fileName, tenentId);
			} catch (DataAccessException e) {
				logger.error("查询异常", e);
			}
		}
		return filePath;
	}

	@Override
	@Transactional(value = "txManager_common", propagation = Propagation.REQUIRED)
	public Integer deleteFile(String productName, String fileName, String tenentId) {
		int result = 0;
		if (!StringUtils.isEmpty(productName) && !StringUtils.isEmpty(fileName) && !StringUtils.isEmpty(tenentId)) {
			String filePath = queryFilePath(productName, fileName, tenentId);
			if (!StringUtils.isEmpty(filePath)) {
				String[] arrStr = filePath.split("//");
				if (arrStr.length > 0) {
					filePath = arrStr[1].substring(arrStr[1].indexOf("/") + 1, arrStr[1].length());
				}
				// 删除服务器上的文件
				try {
					result = storageClient.delete_file(filePath.substring(0, filePath.indexOf("/")),
							filePath.substring(filePath.indexOf("/") + 1, filePath.length()));
				} catch (IOException e) {
					logger.error("删除文件出现IO异常", e);
				} catch (Exception e) {
					logger.error("删除文件出现异常", e);
				}
			}
		}
		if (result == 0) {
			// 删除数据库记录
			fabricDBUtils.delete(productName, fileName, tenentId);
		}

		return result;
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
	@Transactional(value = "txManager_common", propagation = Propagation.REQUIRED)
	public void upVersionByProductCode(String productCode, String upfilepath) {
		if (!StringUtils.isEmpty(productCode)) {
			fabricDBUtils.upVersionByProductCode(productCode, upfilepath);
		}
	}

	@Override
	@Transactional(value = "txManager_common", propagation = Propagation.REQUIRED)
	public void saveVersion(VendorApp vendorApp) {
		if (null != vendorApp) {
			fabricDBUtils.saveVersion(vendorApp);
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

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.service;

import java.io.IOException;
import java.util.Map;

import com.chenlai.entity.VendorApp;

/**
 * 文件上传接口
 * 
 * @author Bill Xu
 */
public interface IFileUploadService {

	/**
	 * 
	 * 上传文件
	 *
	 * @param productName
	 * @param fileName
	 * @param tenantId
	 * @param fileContent
	 * @return 返回分布式文件名
	 */
	public String uploadFile(Integer tenentId, String productName, String fileName, byte[] fileContent);

	/**
	 * 查找文件在文件服务上的绝对路径
	 * 
	 * @param productName 产品名称
	 * @param fileName 文件名
	 * @param tenenId 租户Id
	 * @return 文件绝对路径
	 * @author gavinzhou
	 */
	public String queryFilePath(String productName, String fileName);

	/**
	 * 
	 * 根据文件名、产品code、租户ID从fastDFS上获取文件
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年10月30日-上午11:51:24
	 * @param productName 产品code
	 * @param fileName 文件名称
	 * @return byte[]
	 * @exception IOException,Exception
	 */
	public byte[] getFileByteForFastDFS(String productName, String fileName) throws IOException, Exception;

	/**
	 * 删除文件服务器上的文件
	 * 
	 * @param productCode 产品编码
	 * @param fileName 文件名
	 * @return 0：成功 ，非0失败
	 * @throws IOException,Exception
	 */
	public Integer delFileByProductCode(String productCode, String fileName) throws IOException, Exception;

	/**
	 * 
	 * 根据文件ur删除文件
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月21日-下午3:47:43
	 * @param fileName uuid文件名
	 * @param productCode 产品编码
	 * @exception
	 */
	public void delFileByUrl(String productCode, String fileName) throws IOException, Exception;

	/**
	 * 根据产品名称获取文件上传大小限制
	 * 
	 * @param productName
	 * @return
	 */
	public int getUpFileMaxSize(String productName);

	/**
	 * 
	 * 根据productCode获取版本号
	 *
	 * @param productCode
	 * @return
	 */
	public String getVersionByProductCode(String productCode);

	/**
	 * 
	 * 更新版本号
	 *
	 * @param productCode
	 */
	public void upVersionByProductCode(String productCode, String upfilepath);

	/**
	 * 
	 * 保存版本信息
	 *
	 * @param vendorApp
	 */
	public void saveVersion(final VendorApp vendorApp);

	/**
	 * 
	 * 根据productCode获取版本号、下载连接
	 *
	 * @param productCode
	 * @return
	 */
	public Map<String, String> getLinkByProductCode(String productCode);
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.filemanager.fileupload;

import java.util.Map;

import com.chenlai.cloud.paas.filemanager.fileupload.entity.VendorApp;

/**
 * 文件上传接口
 * 
 * @author Bill Xu
 */
public interface IFileUpload {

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
	public String uploadFile(String tenentId, String productName, String fileName, byte[] fileContent);

	/**
	 * 查找文件在文件服务上的绝对路径
	 * 
	 * @param productName 产品名称
	 * @param fileName 文件名
	 * @param tenenId 租户Id
	 * @return 文件绝对路径
	 * @author gavinzhou
	 */
	public String queryFilePath(String productName, String fileName, String tenenId);

	/**
	 * 删除文件服务器上的文件
	 * 
	 * @param productName 产品名称
	 * @param fileName 文件名
	 * @param tenentId 租户id
	 * @return 0：成功 ，非0失败
	 * @throws Exception
	 */
	public Integer deleteFile(String productName, String fileName, String tenentId);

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

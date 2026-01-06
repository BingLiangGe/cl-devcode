/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.client.jingguang.txtFile;

/**
 * 定时调用接口
 * 
 * @author lance.lin
 */
public interface ITxtFileOperationService {

	/**
	 * 
	 * 上传数据处理（生成TXT文件后上传）
	 *
	 */
	public void upLoadTxt();

	/**
	 * 
	 * 下载数据处理（基础资料的保存处理）
	 *
	 */
	public void downLoadTxt();
}

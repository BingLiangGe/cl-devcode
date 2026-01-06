/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.exchangedata;

import java.util.Properties;

import sun.net.ftp.FtpClient;
/**
 *  通过FTP读取K8/E3数据接口
 * 
 * @auther Bill Xu
 */
@SuppressWarnings("restriction")
public abstract class ExchangeFTPFileData extends ITableData{

	public abstract FtpClient connectFTP(Properties property);

	public abstract void logout(FtpClient ftpClient);
}


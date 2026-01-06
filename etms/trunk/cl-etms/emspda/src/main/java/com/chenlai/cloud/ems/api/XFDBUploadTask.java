/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.api;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.stereotype.Component;

import com.chenlai.cloud.ems.upload.IUploadDataService;

/**
 * 信丰数据上传任务，（揽件、签收件、扫描件数据上传）
 * 
 * @auther infi.wang
 */
@Component("xfDBUploadTask")
public class XFDBUploadTask {

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	private static SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	@Autowired
	private IUploadDataService uploadDataService;

	@Value("#{properties['istimetask']}")
	private String isStartTimedTask;// 是否启用定时任务

	public void uploadData() {
		// 如果配置中定时器开启，就执行数据上传业务
		if ("true".equals(isStartTimedTask)) {
			logger.info("开始上传信丰数据。包括揽件、签收、扫描数据:" + df.format(new Date()));
			uploadCollectBill();
			uploadSignBill();
			uploadTransitBill();
			logger.info("信丰数据完成一次数据上传。");
		}
	}

	/**
	 * 
	 * 上传揽件表 ems：collectbill 对应 信丰：taorderinfo 注意：如果批量数据上传出错，并且是sql异常的错误，就会进行逐行上传逻辑。但是如果数据库连接异常就不执行逐行上传逻辑
	 *
	 * @throws SQLException sql异常
	 */

	private void uploadCollectBill() {
		List<Map<String, Object>> collectBillData = new ArrayList<Map<String, Object>>();
		try {
			collectBillData = uploadDataService.findCollectBill();
			uploadDataService.uploadCollectBillByBatch(collectBillData);
		} catch (CannotGetJdbcConnectionException ce) {
			logger.error("网络异常，数据库连接失败。", ce);
		} catch (Exception ex) {
			uploadDataService.uploadCollectBillByLine(collectBillData);
			logger.error("批量上传揽件数据出错", ex);
		}
	}

	/**
	 * 
	 * 上传签收表 ems：signbill 对应 信丰：tabackorder注意：如果批量数据上传出错，并且是sql异常的错误，就会进行逐行上传逻辑。但是如果数据库连接异常就不执行逐行上传逻辑
	 *
	 * @throws SQLException sql异常
	 */
	private void uploadSignBill() {
		List<Map<String, Object>> signBillData = new ArrayList<Map<String, Object>>();
		try {
			signBillData = uploadDataService.findSignBill();
			uploadDataService.uploadSignBillByBatch(signBillData);
		} catch (CannotGetJdbcConnectionException ce) {
			logger.error("网络异常，数据库连接失败。", ce);
		} catch (Exception ex) {
			logger.error("批量上传签收件数据出错", ex);
			uploadDataService.uploadSignBillByLine(signBillData);
		}
	}

	/**
	 * 
	 * 上传扫描表 ems：transitbill 对应 信丰：TaBarScanData注意：如果批量数据上传出错，并且是sql异常的错误，就会进行逐行上传逻辑。但是如果数据库连接异常就不执行逐行上传逻辑
	 *
	 * @throws SQLException sql异常
	 */
	public void uploadTransitBill() {

		List<Map<String, Object>> transitBillData = new ArrayList<Map<String, Object>>();
		try {
			transitBillData = uploadDataService.findTransitBill();
			uploadDataService.uploadTransitBillByBatch(transitBillData);
		} catch (CannotGetJdbcConnectionException ce) {
			logger.error("网络异常，数据库连接失败。", ce);
		} catch (Exception ex) {
			logger.error("批量上传扫描件数据出错", ex);
			uploadDataService.uploadTransitBillByLine(transitBillData);
		}
	}

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.upload;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.upload.dao.CollectBillDao;
import com.chenlai.cloud.ems.upload.dao.SignBillDao;
import com.chenlai.cloud.ems.upload.dao.TransitBillDao;
import com.chenlai.cloud.ems.upload.utils.BillStatus;

/**
 * 上传数据服务接口实现类。信丰数据上传：揽件表（collectbill），签收扫描表(signbill),扫描表(transitbill)
 * 
 * @author infi.wang
 */
@Service("uploadDataService")
public class UploadDataServiceImpl implements IUploadDataService {

	private static Logger logger = LoggerFactory.getLogger(UploadDataServiceImpl.class);

	@Autowired
	@Qualifier("oracle_jdbcTemplate")
	private JdbcTemplate oracle_jdbcTemplates;

	@Autowired
	@Qualifier("emsMysql_jdbcTemplate")
	private JdbcTemplate emsMysql_jdbcTemplates;

	@Autowired
	private CollectBillDao collectBillDao;

	@Autowired
	private SignBillDao signBillDao;

	@Autowired
	private TransitBillDao transitBillDao;

	public List<Map<String, Object>> findCollectBill() throws Exception {
		return collectBillDao.findAllByEMS();
	}

	public List<Map<String, Object>> findSignBill() throws Exception {
		return signBillDao.findAllByEMS();
	}

	public List<Map<String, Object>> findTransitBill() throws Exception {
		return transitBillDao.findAllByEMS();
	}

	public void uploadCollectBillByBatch(List<Map<String, Object>> collectBillData) throws Exception {
		collectBillDao.addTaorderInfoForXF(collectBillData);
		collectBillDao.addCollectBillHistory(collectBillData, BillStatus.UPLOADED.getValue());
		collectBillDao.deleteCollectBill(collectBillData);
	}

	public void uploadSignBillByBatch(List<Map<String, Object>> signBillData) throws Exception {
		signBillDao.addTabackOrderForXF(signBillData);
		signBillDao.addSignBillHistoryForEMS(signBillData, BillStatus.UPLOADED.getValue());
		signBillDao.deleteSignBillForEMS(signBillData);
	}

	public void uploadTransitBillByBatch(List<Map<String, Object>> transitBillData) throws Exception {
		transitBillDao.addTaBarScanForXF(transitBillData);
		transitBillDao.addTransitBillHistoryForEMS(transitBillData, BillStatus.UPLOADED.getValue());
		transitBillDao.deleteTransitBillForEMS(transitBillData);
	}

	public void uploadCollectBillByLine(List<Map<String, Object>> collectBillData) {
		logger.info("开始逐条上传揽件数据");
		Integer dataCount = collectBillData.size();
		// 信丰oracle数据库连接是否正常
		boolean isCanConnection = true;
		for (int i = 0; i < dataCount; i++) {
			Map<String, Object> billMap = collectBillData.get(i);
			try {
				collectBillDao.addTaorderInfoForXFBySingle(billMap);
				collectBillDao.addCollectBillForEMSBySingle(billMap, BillStatus.UPLOADED.getValue());
			} catch (CannotGetJdbcConnectionException ce) {
				logger.error("网络异常，数据库连接失败。", ce);
				isCanConnection = false;
				break;
			} catch (Exception e) {
				logger.error("逐条上传揽件数据到信丰的数据库出现异常，写入揽件历史表，标记为错误。", e);
				collectBillDao.addCollectBillForEMSBySingle(billMap, BillStatus.ERROR.getValue());
			} finally {
				// 删除揽件临时表的数据前，要先检查数据库连接是否正常
				if (isCanConnection) {
					List<Map<String, Object>> collectBills = new ArrayList<Map<String, Object>>();
					collectBills.add(billMap);
					collectBillDao.deleteCollectBill(collectBills);
				}
			}
		}

	}

	public void uploadSignBillByLine(List<Map<String, Object>> signBillData) {
		logger.info("开始逐条上传签收件数据");
		Integer dataCount = signBillData.size();
		// 信丰oracle数据库连接是否正常
		boolean isCanConnection = true;
		for (int i = 0; i < dataCount; i++) {
			Map<String, Object> billMap = signBillData.get(i);
			try {
				signBillDao.addTabackOrderForXFBySingle(billMap);
				signBillDao.addSignBillForEMSBySingle(billMap, BillStatus.UPLOADED.getValue());
			} catch (CannotGetJdbcConnectionException ce) {
				logger.error("网络异常，数据库连接失败。", ce);
				isCanConnection = false;
				break;
			} catch (Exception e) {
				logger.error("逐条上传签收件数据到信丰的数据库出现异常，写入揽件历史表，标记为错误。", e);
				signBillDao.addSignBillForEMSBySingle(billMap, BillStatus.ERROR.getValue());
			} finally {
				// 删除签收件临时表的数据前，要先检查数据库连接是否正常
				if (isCanConnection) {
					// 删除签收件临时表中的数据
					List<Map<String, Object>> signBills = new ArrayList<Map<String, Object>>();
					signBills.add(billMap);
					signBillDao.deleteSignBillForEMS(signBillData);
				}
			}
		}
	}

	public void uploadTransitBillByLine(List<Map<String, Object>> transitBillData) {
		logger.info("开始逐条上传扫描件数据");
		Integer dataCount = transitBillData.size();
		// 信丰oracle数据库连接是否正常
		boolean isCanConnection = true;
		for (int i = 0; i < dataCount; i++) {
			Map<String, Object> billMap = transitBillData.get(i);
			try {
				transitBillDao.addTaBarScanForXFBySingle(billMap);
				transitBillDao.addTransitBillForEMSBySingle(billMap, BillStatus.UPLOADED.getValue());
			} catch (CannotGetJdbcConnectionException ce) {
				logger.error("网络异常，数据库连接失败。", ce);
				isCanConnection = false;
				break;
			} catch (Exception e) {
				logger.error("逐条上传扫描件数据到信丰的数据库出现异常，写入扫描件历史表，标记为错误。", e);
				transitBillDao.addTransitBillForEMSBySingle(billMap, BillStatus.ERROR.getValue());
			} finally {
				// 删除扫描临时表的数据前，要先检查数据库连接是否正常
				if (isCanConnection) {
					// 删除揽件数据
					List<Map<String, Object>> transitBill = new ArrayList<Map<String, Object>>();
					transitBill.add(billMap);
					transitBillDao.deleteTransitBillForEMS(transitBillData);
				}
			}
		}
	}

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.upload;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * 上传信丰数据
 * 
 * @author infi.wang
 */
public interface IUploadDataService {

	/**
	 * 
	 * 查询揽件数据
	 *
	 * @return 揽件数据
	 * @throws SQLException
	 */
	public List<Map<String, Object>> findCollectBill() throws Exception;

	/**
	 * 
	 * 查询签收件数据
	 *
	 * @return 签收件数据
	 * @throws Exception
	 */
	public List<Map<String, Object>> findSignBill() throws Exception;

	/**
	 * 
	 * 查询扫描件数据
	 *
	 * @return 扫描件数据
	 */
	public List<Map<String, Object>> findTransitBill() throws Exception;

	/**
	 * 
	 * 批量上传揽件数据
	 * 
	 * @param collectBillData 揽件数据
	 * 
	 * @throws Exception 异常抛出
	 */
	public void uploadCollectBillByBatch(List<Map<String, Object>> collectBillData) throws Exception;

	/**
	 * 
	 * 批量上签收件数据
	 * 
	 * @param signBillData 签收数据
	 * 
	 * @throws Exception 异常抛出
	 */
	public void uploadSignBillByBatch(List<Map<String, Object>> signBillData) throws Exception;

	/**
	 * 
	 * 批量上扫描件数据
	 * 
	 * @param transitBillData 扫描数据
	 * 
	 * @throws Exception 异常抛出
	 */
	public void uploadTransitBillByBatch(List<Map<String, Object>> transitBillData) throws Exception;

	/**
	 * 
	 * 逐行上传揽件数据
	 * 
	 * @param collectBillData 揽件数据
	 *
	 */
	public void uploadCollectBillByLine(List<Map<String, Object>> collectBillData);

	/**
	 * 
	 * 逐行上签收件数据
	 * 
	 * @param signBillData 签收件数据
	 *
	 */
	public void uploadSignBillByLine(List<Map<String, Object>> signBillData);

	/**
	 * 
	 * 逐行上扫描件数据
	 * 
	 * @param transitBillData 扫描件数据
	 *
	 */
	public void uploadTransitBillByLine(List<Map<String, Object>> transitBillData);
}

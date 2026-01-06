/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pdascan;

import java.util.List;

/**
 * 签收表服务接口
 * 
 * @author Summer.Wu
 */
public interface ITtPdaSignScanService {
	/**
	 * 新增签收纪录
	 *
	 * @param ttPdaSignScan -签收实体类
	 */
	public void insertPdaSignScan(TtPdaSignScan ttPdaSignScan);

	/**
	 *
	 * 批量保存签收件数据
	 *
	 * @param bills
	 */
	public void saveSignBills(List<TtPdaSignScan> bills);

}

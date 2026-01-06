/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.express.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ttms.ITtmsMarker;
import com.chenlai.cloud.ttms.express.entity.CollectBill;

/**
 * 揽件扫码Dao
 *
 * @author jerry.chen
 */
public interface ICollectBillDao extends ITtmsMarker {

	public void saveCollectBill(@Param("list") List<CollectBill> collectBills);

	public List<CollectBill> findPdaCollectScanByEntity(CollectBill collectScan);
}

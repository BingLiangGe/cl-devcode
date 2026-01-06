/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 物料发放Dao
 * 
 * @author Elvis.cai
 */
public interface IMaterialReleaseDao extends ITbmsMarker {
	public void insert(Object entity);

	List<Map<String, Object>> findMaStockById(Object entity);

	void updateMaStockById(Object entity);

	void insertMaterialStock(Object entity);

	List<Map<String, Object>> findMaReceiptByBranch(Object entity);

	/**
	 * 
	 * 入库登记单号查询
	 *
	 * @param entity
	 * @return
	 */
	List<Map<String, Object>> findMaReceiptBillNumber(Object entity);

	/**
	 * 
	 * 物料发放单号查询
	 *
	 * @param entity
	 * @return
	 */
	List<Map<String, Object>> findMaReleaseBillNumber(Object entity);

	// 以下新建
	List<MaterialRelease> findMaRelease(MaterialRelease materialRelease);

	void updateMaRelease(Object entity);

	void deleteMaRelease(@Param(value = "tenantId") Integer tenantId, @Param(value = "releaseNo") String releaseNo,
			@Param(value = "operateBranch") String operateBranch);

	void insertMaReceipts(Object entity);
}

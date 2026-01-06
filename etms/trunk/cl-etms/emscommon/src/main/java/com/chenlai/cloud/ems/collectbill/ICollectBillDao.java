/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.collectbill;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 揽件签收Mapper
 * 
 * @auther infi.wang
 */
public interface ICollectBillDao extends IMybatisDao {

	/**
	 * 
	 * 揽件数据保存
	 *
	 * @param collectBill 揽件对象
	 */
	public void addCollectBill(CollectBill collectBill);

	/**
	 * 依据导出状态查询揽件
	 *
	 * @param status 导出状态 0：未导出，1：导出异常，2： 导出重复
	 * @return List<CollectBill>
	 */
	public List<CollectBill> getCollectBillByStatus(@Param("tenantId") int tenantId, @Param("status") int status);

	public List<CollectBill> getCollectBillByStatusForStatic(@Param("tenantId") int tenantId, @Param("status") int status);

	public List<CollectBill> getCollectBillByStatusForStaticForException(@Param("tenantId") int tenantId, @Param("status") int status);

	public List<CollectBill> getCollectBillByStatusForInsert(@Param("tenantId") int tenantId, @Param("status") int status);

	public List<CollectBill> getCollectBillByBillCodeAndStatusAndTenantId(@Param("tenantId") int tenantId, @Param("status") int status,
			@Param("billCode") String billcode);

	public List<CollectBill> getCollectBillErrorByBillCodeAndStatusAndTenantId(@Param("tenantId") int tenantId, @Param("status") int status,
			@Param("billCode") String billcode);

	/**
	 * 更新导出状态
	 *
	 * @param billCode 运单号
	 * @param status 导出状态
	 * @param comments 成功信息Or错误信息
	 */
	public void updateCollectBillStatus(@Param("tenantId") int tenantId, @Param("billCode") String billCode, @Param("status") int status,
			@Param("comments") String comments);

	/**
	 * 删除CollectBillErrorStatus表中的数据
	 *
	 */
	public void deleteCollectBillErrorByStatus(@Param("tenantId") int tenantId, @Param("billCode") String billCode, @Param("status") int status,
			@Param("comments") String comments);

	/**
	 * 插入CollectBillHistory表
	 * 
	 * @author demo
	 */
	public void insertCollectBillHistoryStatus(CollectBill collectBill);

	/**
	 * 删除CollectBillStatus表中的数据
	 */
	public void deleteCollectBillStatus(@Param("tenantId") int tenantId, @Param("billCode") String billCode);

	public void deleteCollectBillStatusForError(@Param("tenantId") int tenantId, @Param("billCode") String billCode);

	/**
	 * 插入CollectBillErrorHistory表
	 * 
	 * @author demo
	 */
	public void insertCollectBillErrorStatus(CollectBill collectBill);

	/**
	 * 获取重复揽件记录
	 *
	 * @return List<CollectBill>
	 */
	public List<CollectBill> getRepeatCollectBill(int tenantId);

	/**
	 * 
	 * 批量插入.
	 *
	 * @param collectionBills
	 */
	public void colInsertBatch(List<CollectBill> collectionBills);

	/**
	 * 
	 * 删除collectbill_history表记录
	 *
	 */
	public void delCollectBillHistory();
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.collectbill;

import java.util.List;

/**
 * 揽件签收服务
 * 
 * @auther infi.wang
 */
public interface ICollectBillService {
	/**
	 * 
	 * 揽件数据保存
	 *
	 * @param collectBills
	 *            揽件集合对象
	 */
	public void addCollectBillList(List<CollectBill> collectBills);
	
	/**
	 * 依据导出状态查询揽件
	 *
	 * @param status
	 * 			导出状态 0：未导出，1：导出异常，2： 导出重复
	 * @return List<CollectBill>
	 */
	public List<CollectBill> getCollectBillByStatus(int tenantId,int status);
	public List<CollectBill> getCollectBillByStatusForStatic(int tenantId,int status);
	public List<CollectBill> getCollectBillByStatusForException(int tenantId,int status);
	public List<CollectBill> getCollectBillByStatusForInsert(int tenantId,int status);
	public List<CollectBill> getCollectBillByBillCodeAndStatusAndTenantId(int tenantId,int status,String billcode);
	public List<CollectBill> getCollectBillErrorByBillCodeAndStatusAndTenantId(int tenantId,int status,String billcode);
	
	/**
	 * 更新导出状态
	 *
	 * @param billCode
	 * 			运单号
	 * @param status
	 * 			导出状态
	 * @param comments
	 * 			成功信息Or错误信息
	 */
	public void updateCollectBillStatus(int tenantId,String billCode,int status,String comments);
	/**
	 * 删除CollectErrorStatus表中的数据
	 */
	public void deleteCollectBillErrorStatus(int tenantId,String billCode,int status,String comments);
	
	/**
	 * 插入CollectBillHistory表
	 * @author demo
	 */
	public void insertCollectBillHistoryStatus(CollectBill collectBill);
	/**
	 * 删除CollectBillStatus表中的数据
	 */
	public void deleteCollectBillStatus(int tenantId,String billCode,int status,String comments);
	public void deleteCollectBillStatusForError(int tenantId,String billCode,int status,String comments);
	/**
	 * 插入SignBillErrorStatus表
	 * @author demo
	 */
	public void insertCollectBillErrorStatus(CollectBill collectBill);
	
	
	public void insertAndDeleteCollectBill(List<CollectBill> collectBills);
	public void deleteAndInsertCollectBill(List<CollectBill> collectBills);
	
	/**
	 * 获取重复揽件记录
	 *
	 * @return List<CollectBill>
	 */
	public List<CollectBill> getRepeatCollectBill(int tenantId);
	
	/**
	 * 批量插入数据 
	 * TODO.
	 *
	 * @param collectionBills
	 */
	public void colInsertBatch(List<CollectBill> collectionBills);
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.collectbill;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 揽件存储实现类
 * 
 * @auther infi.wang
 */
@Service("collectBillService")
public class CollectBillServiceImpl implements ICollectBillService {

	/**
	 * 揽件mapper对象
	 */
	@Autowired
	private ICollectBillDao collectBillDao;

	/**
	 * 揽件保存时间
	 * 
	 * @param collectBills 揽件对象
	 */

	public void addCollectBillList(List<CollectBill> collectBills) {
		for (CollectBill collectBill : collectBills) {
			// 清空id,防止PAD传入重复值
			collectBill.setCollectBillId(null);
			collectBillDao.addCollectBill(collectBill);
		}
	}

	public List<CollectBill> getCollectBillByStatus(int tenantId, int status) {
		return collectBillDao.getCollectBillByStatus(tenantId, status);
	}

	public List<CollectBill> getCollectBillByStatusForStatic(int tenantId, int status) {
		return collectBillDao.getCollectBillByStatusForStatic(tenantId, status);
	}

	public List<CollectBill> getCollectBillByStatusForException(int tenantId, int status) {
		return collectBillDao.getCollectBillByStatusForStaticForException(tenantId, status);
	}

	public List<CollectBill> getCollectBillByStatusForInsert(int tenantId, int status) {
		return collectBillDao.getCollectBillByStatusForInsert(tenantId, status);
	}

	public List<CollectBill> getCollectBillByBillCodeAndStatusAndTenantId(int tenantId, int status, String billcode) {
		return collectBillDao.getCollectBillByBillCodeAndStatusAndTenantId(tenantId, status, billcode);
	}

	public List<CollectBill> getCollectBillErrorByBillCodeAndStatusAndTenantId(int tenantId, int status, String billcode) {
		return collectBillDao.getCollectBillErrorByBillCodeAndStatusAndTenantId(tenantId, status, billcode);
	}

	/**
	 * 更新导出状态
	 *
	 * @param billCode 运单号
	 * @param status 导出状态
	 * @param comments 成功信息Or错误信息
	 */
	public void updateCollectBillStatus(int tenantId, String billCode, int status, String comments) {
		collectBillDao.updateCollectBillStatus(tenantId, billCode, status, comments);
	}

	/**
	 * 删除CollectErrorStatus表中的数据
	 */

	public void deleteCollectBillErrorStatus(int tenantId, String billCode, int status, String comments) {
		collectBillDao.deleteCollectBillErrorByStatus(tenantId, billCode, status, comments);
	}

	/**
	 * 插入CollectBillHistory表
	 * 
	 * @author demo
	 */

	public void insertCollectBillHistoryStatus(CollectBill collectBill) {
		collectBillDao.insertCollectBillHistoryStatus(collectBill);

	}

	/**
	 * 删除CollectBillStatus表中的数据
	 */

	public void deleteCollectBillStatus(int tenantId, String billCode, int status, String comments) {
		collectBillDao.deleteCollectBillStatus(tenantId, billCode);
	}

	public void deleteCollectBillStatusForError(int tenantId, String billCode, int status, String comments) {
		collectBillDao.deleteCollectBillStatusForError(tenantId, billCode);

	}

	/**
	 * 插入CollectBillErrorHistory表
	 * 
	 * @author demo
	 */

	public void insertCollectBillErrorStatus(CollectBill collectBill) {
		collectBillDao.insertCollectBillErrorStatus(collectBill);

	}

	/**
	 * 获取重复揽件记录
	 *
	 * @return List<CollectBill>
	 */
	public List<CollectBill> getRepeatCollectBill(int tenantId) {
		return collectBillDao.getRepeatCollectBill(tenantId);
	}

	/**
	 * 批量插入
	 */

	public void colInsertBatch(List<CollectBill> collectionBills) {
		collectBillDao.colInsertBatch(collectionBills);
	}

	public void insertAndDeleteCollectBill(List<CollectBill> collectBills) {
		int i = 0;
		for (CollectBill collectBill : collectBills) {

			collectBillDao.deleteCollectBillStatus(collectBill.getTenantId(), collectBill.getBillCode()); // 成功!删除collectbill表中status=0的记录(0代表未上传)
			if (i == 0) {
				collectBill.setStatus(1);
				collectBillDao.insertCollectBillHistoryStatus(collectBill); // 成功!插入history表中
			}
			i = i + 1;
		}

	}

	public void deleteAndInsertCollectBill(List<CollectBill> collectBills) {
		for (CollectBill collectBill : collectBills) {
			collectBillDao.deleteCollectBillStatusForError(collectBill.getTenantId(), collectBill.getBillCode());
			collectBill.setStatus(1);
			collectBillDao.insertCollectBillHistoryStatus(collectBill); // 失败!插入history表中
		}

	}

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.transitbill;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 扫描表接口服务实现类
 * 
 * @auther infi.wang
 */
@Service("transitBillService")
public class TransitBillServiceImpl implements ITransitBillService {

	@Autowired
	private ITransitBillDao transitBillDao;

	public void saveTransitBill(List<TransitBill> transitBills) {

		transitBillDao.transitInsertBatch(transitBills);

	}

	/**
	 * 插入TransitBillHistory表
	 * 
	 * @author demo
	 */

	public void insertTransitBillHistoryStatus(TransitBill transitBill) {
		transitBillDao.insertTransitBillHistoryStatus(transitBill);

	}

	/**
	 * 删除TransitBillStatus数据
	 * 
	 * @author demo
	 */

	public void deleteTransitBillStatus(int tenantId, String billCode, int status, String comments) {
		transitBillDao.deleteTransitBillStatus(tenantId, billCode);
	}

	public void deleteTransitBillStatusForError(int tenantId, String billCode, int status, String comments) {
		transitBillDao.deleteTransitBillStatusForError(tenantId, billCode);

	}

	/**
	 * 插入TransitBillErrorHistory表
	 * 
	 * @author demo
	 */

	public void insertTransitBillErrorStatus(TransitBill transitBill) {
		transitBillDao.insertTransitBillErrorStatus(transitBill);

	}

	public List<TransitBill> getTransitBillByStatus(int tenantId, int status) {
		return transitBillDao.getTransitBillByStatus(tenantId, status);
	}

	public List<TransitBill> getTransitBillByStatusForInsert(int tenantId, int status) {
		return transitBillDao.getTransitBillByStatusForInsert(tenantId, status);
	}

	public List<TransitBill> getTransitBillByStatusForStatic(int tenantId, int status) {
		return transitBillDao.getTransitBillByStatusForStatic(tenantId, status);
	}

	public List<TransitBill> getTransitBillByBillCodeAndStatusAndTenantId(int tenantId, int status, String billcode) {
		return transitBillDao.getTransitBillByBillCodeAndStatusAndTenantId(tenantId, status, billcode);
	}

	public List<TransitBill> getTransitBillErrorByBillCodeAndStatusAndTenantId(int tenantId, int status, String billcode) {
		return transitBillDao.getTransitBillErrorByBillCodeAndStatusAndTenantId(tenantId, status, billcode);
	}

	public List<TransitBill> getTransitBillByStatusForException(int tenantId, int status) {
		return transitBillDao.getTransitBillByStatusForStaticForException(tenantId, status);
	}

	public List<TransitBill> getRepeatTransitBill(int tenantId) {
		return transitBillDao.getRepeatTransitBill(tenantId);
	}

	public void updateTransitBillStatus(int tenantId, String billCode, int status, String comments) {
		transitBillDao.updateTransitBillStatus(tenantId, billCode, status, comments);
	}

	public void deleteTransitBillErrorStatus(int tenantId, String billCode, int status, String comments) {
		transitBillDao.deleteTransitBillErrorStatus(tenantId, billCode, status, comments);
	}

	public void insertAndDeleteTransitBill(List<TransitBill> transitBills) {
		int i = 0;
		for (TransitBill transitBill : transitBills) {

			transitBillDao.deleteTransitBillStatus(transitBill.getTenantId(), transitBill.getBillCode()); // 成功!删除collectbill表中status=0的记录(0代表未上传)
			if (i == 0) {
				transitBill.setStatus(1);
				transitBillDao.insertTransitBillHistoryStatus(transitBill); // 成功!插入history表中
			}
			i = i + 1;
		}

	}

	public void deleteAndInsertTransitBill(List<TransitBill> transitBills) {
		for (TransitBill transitBill : transitBills) {
			transitBillDao.deleteTransitBillStatusForError(transitBill.getTenantId(), transitBill.getBillCode());
			transitBill.setStatus(1);
			transitBillDao.insertTransitBillHistoryStatus(transitBill); // 失败!插入history表中
		}

	}

}

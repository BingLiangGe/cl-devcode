/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.signbill;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 签收Service实现类
 * 
 * @auther swing.luo
 */
@Service("signBillService")
public class SignBillServiceImpl implements ISignBillService {

	@Autowired
	private ISignBillDao signBillDao;

	public void saveSignBills(List<SignBill> signs) {
		if (signs == null || signs.isEmpty()) {
			return;
		}
		for (SignBill sign : signs) {
			// 清空id,防止PAD传入重复值
			sign.setSignBillId(null);
			signBillDao.saveSignBill(sign);
		}
	}

	public List<SignBill> getSignBillByStatus(int tenantId, int status) {
		return signBillDao.getSignBillByStatus(tenantId, status);
	}

	public List<SignBill> getSignBillByStatusForInsert(int tenantId, int status) {
		return signBillDao.getSignBillByStatusForInsert(tenantId, status);
	}

	public List<SignBill> getSignBillByStatusForStatic(int tenantId, int status) {
		return signBillDao.getSignBillByStatusForStatic(tenantId, status);
	}

	public List<SignBill> getSignBillByStatusForException(int tenantId, int status) {
		return signBillDao.getSignBillByStatusForStaticForException(tenantId, status);
	}

	public List<SignBill> getSignBillByBillCodeAndStatusAndTenantId(int tenantId, int status, String billcode) {

		return signBillDao.getSignBillByBillCodeAndStatusAndTenantId(tenantId, status, billcode);
	}

	public List<SignBill> getSignBillErrorByBillCodeAndStatusAndTenantId(int tenantId, int status, String code) {

		return signBillDao.getSignBillErrorByBillCodeAndStatusAndTenantId(tenantId, status, code);
	}

	public void updateSignBillStatus(int tenantId, String billCode, int status, String comments) {
		signBillDao.updateSignBillStatus(tenantId, billCode, status, comments);
	}

	/**
	 * 插入SignBillHistory表
	 * 
	 * @author demo
	 */

	public void insertSignBillHistoryStatus(SignBill signBill) {
		signBillDao.insertSignBillHistoryStatus(signBill);
	}

	/**
	 * 删除SignBillStatus数据
	 * 
	 * @author demo
	 */

	public void deleteSignBillStatus(int tenantId, String billCode, int status, String comments) {
		signBillDao.deleteSignBillStatus(tenantId, billCode);
	}

	public void deleteSignBillStatusForError(int tenantId, String billCode, int status, String comments) {
		signBillDao.deleteSignBillStatusForError(tenantId, billCode);
	}

	/**
	 * 插入SignBillErrorHistory表
	 * 
	 * @author demo
	 */
	public void insertSignBillErrorStatus(SignBill signBill) {
		signBillDao.insertSignBillErrorStatus(signBill);
	}

	public void deleteSignBillErrorStatus(int tenantId, String billCode, int status, String comments) {
		signBillDao.deleteSignBillErrorStatus(tenantId, billCode, status, comments);
	}

	/**
	 * 查询重复签收记录
	 *
	 * @return List<SignBill>
	 */

	public List<SignBill> getRepeatSignBill(int tenantId) {
		return signBillDao.getRepeatSignBill(tenantId);
	}

	/*
	 * 增加批量插入
	 */
	public void signBillInsertBatch(List<SignBill> signBills) {
		signBillDao.signBillInsertBatch(signBills);

	}

	public void insertAndDeleteSignBill(List<SignBill> signBills) {
		int i = 0;
		for (SignBill signBill : signBills) {

			signBillDao.deleteSignBillStatus(signBill.getTenantId(), signBill.getBillCode()); // 成功!删除signbill表中status=0的记录(0代表未上传)
			if (i == 0) {
				signBill.setStatus(1);
				signBillDao.insertSignBillHistoryStatus(signBill); // 成功!插入history表中
			}
			i = i + 1;
		}
	}

	public void deleteAndInsertSignBill(List<SignBill> signBills) {
		for (SignBill signBill : signBills) {
			signBillDao.deleteSignBillStatusForError(signBill.getTenantId(), signBill.getBillCode());
			signBill.setStatus(1);
			signBillDao.insertSignBillHistoryStatus(signBill); // 失败!插入history表中
		}

	}

	// /**
	// * 根据tenantId和status查询用户信息
	// */
	//
	// public List<SignBill> findSignBillStatus(int tenantId, int status) {
	// signBillDao.findSignBillStatus(tenantId,status);
	// return null;
	// }

}

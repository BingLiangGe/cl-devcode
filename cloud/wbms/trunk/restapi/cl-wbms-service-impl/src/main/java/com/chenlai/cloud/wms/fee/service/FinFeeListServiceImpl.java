/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.fee.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.wms.fee.dao.IFinFeeListDao;
import com.chenlai.cloud.wms.fee.entity.FinFeeList;

/**
 * 财务查询服务实现
 * 
 * @author gavinzhou
 */
@Service
public class FinFeeListServiceImpl implements IFinFeeListService {

	@Autowired
	private IFinFeeListDao finFeeListDao;

	@Override
	public List<FinFeeList> findFinFeeByCustomerId(Integer tenantId, String branchCode, Integer customerId) {
		if (tenantId == null) {
			return null;
		}
		return finFeeListDao.findFinFeeByCustomerId(tenantId, branchCode, customerId);
	}

	@Override
	public List<FinFeeList> findFeeByTenantId(Integer tenantId) {
		List<FinFeeList> result = new ArrayList<FinFeeList>();
		if (tenantId != null) {
			result = finFeeListDao.findFeeByTenantId(tenantId);
		}
		return result;
	}

	@Override
	public void insert(FinFeeList feeList) {
		finFeeListDao.insert(feeList);
	}

	@Override
	public boolean save(List<FinFeeList> feeList) {
		// 入库的数据
		if (feeList == null || feeList.size() == 0) {
			return false;
		}

		// 拆分需要新增、更新及删除的数据
		List<FinFeeList> insertList = new ArrayList<FinFeeList>();
		List<FinFeeList> updateList = new ArrayList<FinFeeList>();
		List<FinFeeList> deleteList = new ArrayList<FinFeeList>();
		for (FinFeeList fee : feeList) {
			if (fee.inserted()) {
				insertList.add(fee);
			} else if (fee.updated()) {
				updateList.add(fee);
			} else if (fee.deleted()) {
				deleteList.add(fee);
			}
		}

		Integer j = 0;
		// 调用新增方法
		for (FinFeeList info : insertList) {
			Integer count = 0;
			if (j == 0) {
				count = findFeeListByCustomerIdCount(info.getTenantId(), info.getBranchCode(), info.getCustomerId());
			}
			if (count > 1) {
				// w8001：货主已存在，请重新选择！
				throw new CLException("w8001");
			}
			insert(info);
			j++;
		}

		Integer i = 0;
		// 更新方法
		for (FinFeeList info : updateList) {
			if (i == 0) {
				delete(info.getTenantId(), info.getBranchCode(), info.getCustomerId());
			}
			insert(info);
			i++;
		}

		// 调用删除方法
		for (FinFeeList info : deleteList) {
			delete(info.getTenantId(), info.getBranchCode(), info.getCustomerId());
		}
		return true;
	}

	@Override
	public boolean delete(Integer tenantId, String branchCode, Integer customerId) {
		finFeeListDao.delete(tenantId, branchCode, customerId);
		return true;
	}

	@Override
	public Integer findFeeListByCustomerIdCount(Integer tenantId, String branchCode, Integer customerId) {
		return finFeeListDao.findFeeListByCustomerIdCount(tenantId, branchCode, customerId);
	}
}

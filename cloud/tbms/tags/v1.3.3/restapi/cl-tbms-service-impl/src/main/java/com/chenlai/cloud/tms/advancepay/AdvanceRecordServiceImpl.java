/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 预付款台账实现类
 * 
 * @author Summer.Wu
 */
@Service("advanceRecordService")
public class AdvanceRecordServiceImpl implements IAdvanceRecordService {
	@Autowired
	private IAdvanceRecordDao advanceRecordDao;

	@Autowired
	private IAdvanceAccountDao advanceAccountDao;

	@Override
	public void save(AdvanceRecord advanceRecord) {
		advanceRecordDao.save(advanceRecord);
	}

	@Override
	public void saveAdvanceRecord(AdvanceRecord advanceRecord) {
		// 查询网点是否开通了预付款服务
		if (!branchIsOpenAccount(advanceRecord)) {
			throw new CLException("t20201");
		}
		// 查找财务中心
		String center = this.findCenter(advanceRecord.getTenantId(), advanceRecord.getBranchCode());
		advanceRecord.setCenter(center != null ? center : advanceRecord.getBranchCode());
		// 保存台账
		this.save(advanceRecord);
		// 更新账户余额
		advanceAccountDao.updateCurrentBalance(advanceRecord);
	}

	/**
	 * 查找财务中心（如果本网点就是财务中心则返回本网点code）
	 *
	 * @param tenantId
	 * @param branchCode
	 * @return
	 */
	private String findCenter(Integer tenantId, String branchCode) {
		Branch branch = advanceRecordDao.findCenter(tenantId, branchCode);
		if (branch == null) {
			return null;
		}
		if (branch.getIsSettlementCenter() == 1) {
			return branch.getBranchCode();
		} else {
			return branch.getSettlementCenter();
		}
	}

	/**
	 * 查询网点是否开通了预付款服务
	 *
	 * @param advanceRecord
	 * @return
	 */
	private boolean branchIsOpenAccount(AdvanceRecord advanceRecord) {
		AdvanceAccount advanceAccount = new AdvanceAccount();
		advanceAccount.setTenantId(advanceRecord.getTenantId());
		advanceAccount.setBranchCode(advanceRecord.getBranchCode());
		advanceAccount.setAccountState("1");
		List<AdvanceAccount> advanceAccouts = advanceAccountDao.findAdvanceAccount(advanceAccount);
		if (CollectionUtils.isEmpty(advanceAccouts)) {
			return false;
		}
		if (advanceAccouts.size() > 0) {
			return true;
		}
		return false;
	}
}

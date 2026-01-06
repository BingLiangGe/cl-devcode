/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 预付款账户管理
 * 
 * @author Elvis.cai
 */
@Service("advanceAccountService")
public class AdvanceAccountServiceImpl implements IAdvanceAccountService {

	@Autowired
	private IAdvanceAccountDao advanceAccountDao;

	/**
	 * 主界面查询
	 */
	@Override
	public List<AdvanceAccount> findAdvanceAccount(AdvanceAccount advanceAccount) {
		List<AdvanceAccount> result = null;
		try {
			result = advanceAccountDao.findAdvanceAccount(advanceAccount);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	/**
	 * 新增数据
	 */
	@Override
	public boolean save(Integer tenantId, List<? extends IDynamicEntity> main) {
		boolean flag = false;
		try {
			for (int i = 0, len = main.size(); i < len; i++) {
				@SuppressWarnings("rawtypes")
				Map branchMap = main.get(i);
				// 网点数据集
				@SuppressWarnings("unchecked")
				List<String> brancodeList = (List<String>) branchMap.get("branchCode");
				main.get(i).setValue("tenantId", tenantId);
				main.get(i).setValue("currentBalance", 0);
				main.get(i).setValue("accountState", 1);
				// 根据网点不同添加不同的数据
				for (int j = 0; j < brancodeList.size(); j++) {
					main.get(i).setValue("branchCode", brancodeList.get(j));
					advanceAccountDao.saveAdvanceAccount(main.get(i));
				}
			}
			flag = true;
		} catch (Exception e) {
			flag = false;
			e.printStackTrace();
		}
		return flag;
	}

	/**
	 * 修改数据
	 */
	@Override
	public boolean update(Integer tatentId, List<? extends IDynamicEntity> main) {
		boolean flag = false;
		try {
			advanceAccountDao.updateAdvanceAccount(main.get(0));
			flag = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	/**
	 * 修改启用停用状态
	 */
	@Override
	public boolean shutAccountState(AdvanceAccount advanceAccount) {
		boolean flag = false;
		try {
			advanceAccountDao.shutAccountState(advanceAccount);
			flag = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public List<Branch> getAdvanceAccountBranch(String branchCode, Integer tenantId) {
		return advanceAccountDao.getAdvanceAccountBranch(branchCode, tenantId);
	}
}

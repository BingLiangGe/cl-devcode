/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * TODO
 * 
 * @author chenlai0030
 */
@Service("advanceAccountService")
public class AdvanceAccountServiceImpl implements IAdvanceAccountService {

	@Autowired
	private IAdvanceAccountDao advanceAccountDao;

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

	@Override
	public boolean save(Integer tenantId, List<? extends IDynamicEntity> main) {
		boolean flag = false;
		try {
			for (int i = 0, len = main.size(); i < len; i++) {
				main.get(i).setValue("tenantId", tenantId);
				main.get(i).setValue("currentBalance", 0);
				main.get(i).setValue("accountState", 1);
				advanceAccountDao.saveAdvanceAccount(main.get(i));
			}
			flag = true;
		} catch (Exception e) {
			flag = false;
			e.printStackTrace();
		}
		return flag;
	}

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
}

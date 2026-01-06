/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * TODO
 * 
 * @author chenlai0030
 * @param <IAdvanceAccountService>
 */
public interface IAdvanceAccountService {
	List<AdvanceAccount> findAdvanceAccount(AdvanceAccount advanceAccount);

	boolean save(Integer tanantId, List<? extends IDynamicEntity> main);

	boolean update(Integer tatentId, List<? extends IDynamicEntity> main);

	boolean shutAccountState(AdvanceAccount advanceAccount);
}

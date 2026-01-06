/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.advancepay;

import java.util.List;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * TODO
 * 
 * @author chenlai0030
 */
public interface IAdvanceAccountDao extends ITbmsMarker {
	List<AdvanceAccount> findAdvanceAccount(AdvanceAccount advanceAccount);

	public void saveAdvanceAccount(Object entity);

	public void updateAdvanceAccount(Object entity);

	public void shutAccountState(AdvanceAccount advanceAccount);

	public void updateCurrentBalance(AdvanceRecord advanceRecord);

}

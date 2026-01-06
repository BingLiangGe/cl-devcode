/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 干线费应付确认的数据持久层接口
 *
 * @author arvin.yang
 */
public interface IFinRoutePayableConfirmDao extends ITbmsMarker {

	/**
	 *
	 * 从配载单中获取所有待确认的干线费用
	 *
	 * @return
	 */
	// public List<FinRoutePayableConfirm> findFinRoutePayment(@Param("branchCode") String branchCode, @Param("tenantId") Integer tenantId);
	public List<FinRoutePayableConfirm> findFinRoutePayment(Map<String, Object> params);

	/**
	 *
	 * 干线费应付确认新增记录
	 *
	 * @param routePayable
	 */
	public void insertFinRoutePayment(FinRoutePayableConfirm routePayable);
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 干线费应付确认明细的数据持久层接口
 *
 * @author arvin.yang
 */
public interface IFinRoutePayableDetailDao extends ITbmsMarker {

	/**
	 *
	 * 从配载单中获取所有待确认的干线费用明细
	 *
	 * @param depaturebranch
	 * @param receivebranch
	 * @param tenantId
	 * @return
	 */
	// public List<FinRoutePayableDetail> findFinRoutePaymentDetail(@Param("depatureBranch") String depatureBranch,
	// @Param("receiveBranch") String receiveBranch, @Param("tenantId") Integer tenantId);
	public List<FinRoutePayableDetail> findFinRoutePaymentDetail(Map<String, Object> params);

	/**
	 *
	 * 干线费应付确认明细新增记录
	 *
	 * @param finRoutePayableDetail
	 */
	public void insertFinRoutePaymentDetail(FinRoutePayableDetail finRoutePayableDetail);

}

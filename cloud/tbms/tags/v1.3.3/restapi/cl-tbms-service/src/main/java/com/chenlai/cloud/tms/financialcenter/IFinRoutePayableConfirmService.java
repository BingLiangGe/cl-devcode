/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter;

import java.util.List;
import java.util.Map;

/**
 * 干线费应付确认的业务逻辑接口
 *
 * @author arvin.yang
 */
public interface IFinRoutePayableConfirmService {

	/**
	 *
	 * 获取应付干线费的业务方法接口
	 *
	 * @param branchCode
	 * @param tenantId
	 * @return
	 */
	// public List<FinRoutePayableConfirm> findFinRoutePayment(String branchCode, Integer tenantId);
	public List<FinRoutePayableConfirm> findFinRoutePayment(Map<String, Object> params);

	/**
	 *
	 * 确认干线应付费用，将数据保存到数据中
	 *
	 * @param insertRows
	 * @param userId 确认用户
	 * @param createTime 确认时间
	 */
	// public void insertFinRoutePayment(List<FinRoutePayableConfirm> insertRows, Integer userId, String createTime);
	public void insertFinRoutePayment(List<FinRoutePayableConfirm> insertRows, Map<String, Object> params);

	/**
	 *
	 * 干线费用确认明细数据查询
	 *
	 * @param depaturebranch 起始网点
	 * @param receivebranch 接受网点中心
	 * @return
	 */
	// public List<FinRoutePayableDetail> findFinRoutePayableDetail(String depaturebranch, String receivebranch, Integer tenantId);
	public List<FinRoutePayableDetail> findFinRoutePayableDetail(Map<String, Object> params);

	/**
	 *
	 * 干线费应付确认明细新增记录
	 *
	 * @param finRoutePayableDetail
	 */
	public void insertFinRoutePaymentDetail(FinRoutePayableDetail finRoutePayableDetail);

}

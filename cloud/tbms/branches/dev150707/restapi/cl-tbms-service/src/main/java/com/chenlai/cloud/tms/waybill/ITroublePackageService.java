/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.List;

import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * 问题件登记Service接口
 *
 * @author Lance.Lin
 */
public interface ITroublePackageService {
	/**
	 * 问题件登记查询
	 *
	 * @param troublePackage 对象参数的传入
	 * @return List<TroublePackage> 返回一个集合
	 */
	public List<TroublePackage> findTroublePackage(TroublePackage troublePackage) throws Exception;

	/**
	 *
	 * 删、改
	 *
	 * @param troublePackageList 操作的集合
	 */
	public boolean save(List<TroublePackage> troublePackageList, UserSession sessionUser) throws Exception;

	/**
	 * 根据租户ID与运单号添加问题件
	 *
	 * @param troublePackage 传入参数对象
	 */
	public void insert(TroublePackage troublePackage) throws Exception;

	/**
	 * 根据租户ID和运单号判断运单列表的运单号是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单号
	 * @return
	 */
	public boolean existsWayBill(Integer tenantId, String wayBillNo) throws Exception;
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 装车图案动态实体
 * 
 * @author infi.wang
 */
public class StowageLoadingMapDynamic extends DynamicEntity {

	private static final long serialVersionUID = 5427850846811693857L;

	/**
	 * 获取装车图案ID
	 *
	 * @return loadingMapId 装车图案ID
	 */
	public Integer getLoadingMapId() {
		return getValue("loadingMapId");
	}

	/**
	 * 设置装车图案ID
	 *
	 * @param loadingMapId 装车图案ID
	 */
	public void setLoadingMapId(Integer loadingMapId) {
		this.setValue("loadingMapId", loadingMapId);
	}

	/**
	 * 获取租户ID
	 *
	 * @return tenantId 租户ID
	 */
	public Integer getTenantId() {
		return getValue("tenantId");
	}

	/**
	 * 设置租户ID
	 *
	 * @param tenantId 租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.setValue("tenantId", tenantId);
	}

	/**
	 * 获取配载单号
	 *
	 * @return stowageNo 配载单号
	 */
	public String getStowageNo() {
		return getValue("stowageNo");
	}

	/**
	 * 设置配载单号
	 *
	 * @param stowageNo 配载单号
	 */
	public void setStowageNo(String stowageNo) {
		this.setValue("stowageNo", stowageNo);
	}

	/**
	 * 获取图案附件
	 *
	 * @return loadingMapAttach 图案附件
	 */
	public String getLoadingMapAttach() {
		return getValue("loadingMapAttach");
	}

	/**
	 * 设置图案附件
	 *
	 * @param loadingMapAttach 图案附件
	 */
	public void setLoadingMapAttach(String loadingMapAttach) {
		this.setValue("loadingMapAttach", loadingMapAttach);
	}
}

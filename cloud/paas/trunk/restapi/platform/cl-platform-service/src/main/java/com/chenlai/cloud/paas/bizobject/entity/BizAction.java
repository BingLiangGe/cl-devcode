/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 业务动作实体对象
 * 
 * @author swing.luo
 */
public class BizAction extends AbstractStaticEntity {

	private static final long serialVersionUID = -2622108669356175478L;

	private String boCode;

	private String actionCode;

	private String actionName;

	private String remark;

	private String productCode;

	/**
	 * 获取boCode#业务对象编码
	 *
	 * @return boCode boCode#业务对象编码
	 */
	public String getBoCode() {
		return boCode;
	}

	/**
	 * 设置boCode#业务对象编码
	 *
	 * @param boCode boCode#业务对象编码
	 */
	public void setBoCode(String boCode) {
		this.boCode = boCode;
	}

	/**
	 * 获取actionCode#动作编码
	 *
	 * @return actionCode actionCode#动作编码
	 */
	public String getActionCode() {
		return actionCode;
	}

	/**
	 * 设置actionCode#动作编码
	 *
	 * @param actionCode actionCode#动作编码
	 */
	public void setActionCode(String actionCode) {
		this.actionCode = actionCode;
	}

	/**
	 * 获取actionName#动作名称
	 *
	 * @return actionName actionName#动作名称
	 */
	public String getActionName() {
		return actionName;
	}

	/**
	 * 设置actionName#动作名称
	 *
	 * @param actionName actionName#动作名称
	 */
	public void setActionName(String actionName) {
		this.actionName = actionName;
	}

	/**
	 * 获取remark#说明
	 *
	 * @return remark remark#说明
	 */
	public String getRemark() {
		return remark;
	}

	/**
	 * 设置remark#说明
	 *
	 * @param remark remark#说明
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * 获取产品代码
	 *
	 * @return productCode 产品代码
	 */
	public String getProductCode() {
		return productCode;
	}

	/**
	 * 设置产品代码
	 * 
	 * @param productCode 产品代码
	 */
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizlog.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 操作日志实体对象
 * 
 * @author vincent.deng
 */
public class BizLog extends AbstractStaticEntity {
	private static final long serialVersionUID = 7254585498707554826L;

	// 动作
	public static final String ACTION_UPDATE = "U"; // 修改

	public static final String ACTION_DELETE = "D"; // 删除

	private Integer tenantId;

	private Integer logId;

	private String boCode;

	private String action;

	private String keyField;

	private String keyValue;

	private Integer operatorId;

	private String operator;

	private Date operateTime;

	private String productCode;

	private List<BizLogDetail> bizlogdetailList;

	/**
	 * 获取[logId]
	 *
	 * @return logId [logId]
	 */
	public Integer getLogId() {
		return logId;
	}

	/**
	 * 设置[logId]
	 * 
	 * @param logId [logId]
	 */
	public void setLogId(Integer logId) {
		this.logId = logId;
	}

	/**
	 * 获取[bizlogdetailList] 日志详情
	 *
	 * @return bizlogdetailList [bizlogdetailList] 日志详情
	 */
	public List<BizLogDetail> getBizlogdetailList() {
		return bizlogdetailList;
	}

	/**
	 * 设置[bizlogdetailList]
	 * 
	 * @param bizlogdetailList [bizlogdetailList]
	 */
	public void setBizlogdetailList(List<BizLogDetail> bizlogdetailList) {
		this.bizlogdetailList = bizlogdetailList;
	}

	/**
	 * 获取action# 操作动作
	 *
	 * @return action action# 操作动作
	 */
	public String getAction() {
		return action;
	}

	/**
	 * 设置action#操作动作
	 *
	 * @param action action#操作动作
	 */
	public void setAction(String action) {
		this.action = action;
	}

	/**
	 * 获取keyField# 操作对象主键
	 *
	 * @return keyField keyField 操作对象主键
	 */
	public String getKeyField() {
		return keyField;
	}

	/**
	 * 设置keyField# 操作对象主键
	 *
	 * @param keyField keyField#操作对象主键
	 */
	public void setKeyField(String keyField) {
		this.keyField = keyField;
	}

	/**
	 * 获取keyValue#操作对象主键值
	 *
	 * @return keyValue keyValue#操作对象主键值
	 */
	public String getKeyValue() {
		return keyValue;
	}

	/**
	 * 设置[keyValue] 操作对象主键值
	 * 
	 * @param keyValue [keyValue] 操作对象主键值
	 */
	public void setKeyValue(String keyValue) {
		this.keyValue = keyValue;
	}

	/**
	 * 获取operatorId# 操作人id
	 *
	 * @return operatorId operatorId#操作人id
	 */
	public Integer getOperatorId() {
		return operatorId;
	}

	/**
	 * 设置[operatorId]操作人id
	 * 
	 * @param operatorId [operatorId]操作人id
	 */
	public void setOperatorId(Integer operatorId) {
		this.operatorId = operatorId;
	}

	/**
	 * 获取operator#操作人 名称
	 *
	 * @return operator operator#操作人 名称
	 */
	public String getOperator() {
		return operator;
	}

	/**
	 * 设置[operator] 操作人 名称
	 * 
	 * @param operator [operator] 操作人 名称
	 */
	public void setOperator(String operator) {
		this.operator = operator;
	}

	/**
	 * 获取operateTime#操作时间
	 *
	 * @return operateTime operateTime#操作时间
	 */
	public Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 设置[operateTime] 操作时间
	 * 
	 * @param operateTime [operateTime] 操作时间
	 */
	public void setOperateTime(Date operateTime) {
		this.operateTime = operateTime;
	}

	/**
	 * 获取tenantId#租户ID
	 *
	 * @return tenantId tenantId#租户ID
	 */
	public Integer getTenantId() {
		return tenantId;
	}

	/**
	 * 设置tenantId#租户ID
	 *
	 * @param tenantId tenantId#租户ID
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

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

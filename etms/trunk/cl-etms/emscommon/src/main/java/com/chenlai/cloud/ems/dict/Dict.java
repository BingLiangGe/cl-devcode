/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dict;

import java.util.Date;

import com.alibaba.fastjson.annotation.JSONField;
import com.chenlai.cloud.ems.basicdata.BasicCacheBiz;

/**
 * 字典表
 * 
 * @auther infi.wang 2014-12-19
 */
public class Dict extends BasicCacheBiz {
	/**
	 * 自增长的唯一主键
	 */
	private Integer dictId;

	/**
	 * 公司编号
	 */
	private Integer tenantId;

	/**
	 * 字典编号
	 */
	private String dictCode;

	/**
	 * 字典名称
	 */
	private String dictName;

	/**
	 * 字典描述
	 */
	private String remark;

	/**
	 * 机构名称
	 */
	private String tenantName;

	/**
	 * 字典明细编号
	 */
	private String itemCode;

	/**
	 * 字典明细内容
	 */
	private String itemValue;

	/**
	 * 同步时间
	 */
	private Date synTime;

	/**
	 * 删除标识
	 */
	private Integer deleteFlag;

	/**
	 * 更新时间
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private Date updateTime;

	public Integer getDictId() {
		return dictId;
	}

	public void setDictId(Integer dictId) {
		this.dictId = dictId;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getDictCode() {
		return dictCode;
	}

	public void setDictCode(String dictCode) {
		this.dictCode = dictCode;
	}

	public String getDictName() {
		return dictName;
	}

	public void setDictName(String dictName) {
		this.dictName = dictName;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getTenantName() {
		return tenantName;
	}

	public void setTenantName(String tenantName) {
		this.tenantName = tenantName;
	}

	public String getItemCode() {
		return itemCode;
	}

	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	public String getItemValue() {
		return itemValue;
	}

	public void setItemValue(String itemValue) {
		this.itemValue = itemValue;
	}

	public Date getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	@Override
	public String toString() {
		return "Dict [dictId=" + dictId + ", tenantId=" + tenantId + ", dictCode=" + dictCode + ", dictName=" + dictName + ", remark=" + remark
				+ ", tenantName=" + tenantName + ", itemCode=" + itemCode + ", itemValue=" + itemValue + ", updateTime=" + updateTime + "]";
	}

	public Date getSynTime() {
		return synTime;
	}

	public void setSynTime(Date synTime) {
		this.synTime = synTime;
	}

	public Integer getDeleteFlag() {
		return deleteFlag;
	}

	public void setDeleteFlag(Integer deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

}

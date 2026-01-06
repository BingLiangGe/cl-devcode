/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dict;

import java.util.Date;

import com.alibaba.fastjson.annotation.JSONField;
import com.chenlai.cloud.ems.basicdata.BasicCacheBiz;

/**
 * 字典明细表
 * 
 * @auther infi.wang 2014-12-19
 */
public class DictItem extends BasicCacheBiz {
	/**
	 * 自增长的唯一主键
	 */
	private Integer dicitemId;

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
	 * 字典明细编号
	 */
	private String itemCode;

	/**
	 * 字典明细内容
	 */
	private String itemValue;

	/**
	 * 字典明细描述
	 */
	private String remark;

	/**
	 * 更新时间
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private String updateTime;

	/**
	 * 公司名称
	 */
	private String tenantName;

	/**
	 * 同步时间
	 */
	private Date synTime;

	/**
	 * 删除标识
	 */
	private Integer deleteFlag;

	/**
	 * 主类型
	 */
	private String mainType;

	public String getMainType() {
		return mainType;
	}

	public void setMainType(String mainType) {
		this.mainType = mainType;
	}

	public Integer getDicitemId() {
		return dicitemId;
	}

	public void setDicitemId(Integer dicitemId) {
		this.dicitemId = dicitemId;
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

	public String getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(String updateTime) {
		this.updateTime = updateTime;
	}

	@Override
	public Date getSynTime() {
		return synTime;
	}

	@Override
	public void setSynTime(Date synTime) {
		this.synTime = synTime;
	}

	@Override
	public Integer getDeleteFlag() {
		return deleteFlag;
	}

	@Override
	public void setDeleteFlag(Integer deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

}

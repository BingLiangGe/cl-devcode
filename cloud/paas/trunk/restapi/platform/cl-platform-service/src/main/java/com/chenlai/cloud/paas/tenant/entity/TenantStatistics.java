/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.tenant.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 租户统计实体类
 *
 * @author Tenny.Peng
 */
public class TenantStatistics extends AbstractStaticEntity{

	private static final long serialVersionUID = -2581504608150119123L;

	private String name;
	
	private Integer value;

	
	/**
	 * 租户统计类型枚举值
	 * 
	 * @author tenny.peng
	 */
	public enum StatisticalType {

		/**
		 * 统计类型
		 */
		TYPE_PROVINCE(1, "省份"), TYPE_PRODUCT(2, "产品");

		private int value;

		private String name;

		private StatisticalType(int value, String name) {
			this.value = value;
			this.name = name;
		}

		public int getValue() {
			return value;
		}

		public String getName() {
			return name;
		}
	}
	
	/**
	 * 获取分类项
	 * 
	 * @return name 分类项
	 */
	public String getName() {
		return name;
	}

	/**
	 * 设置分类项
	 * 
	 * @param name 分类项
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * 获取租户数量
	 * 
	 * @return value 租户数量
	 */
	public Integer getValue() {
		return value;
	}

	/**
	 * 设置租户数量
	 * 
	 * @param value 租户数量
	 */
	public void setValue(Integer value) {
		this.value = value;
	}

}

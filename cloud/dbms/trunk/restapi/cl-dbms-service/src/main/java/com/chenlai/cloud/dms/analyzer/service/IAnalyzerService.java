/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.analyzer.service;

import com.chenlai.cloud.dms.addkeyword.entity.AddKeyword;

/**
 * 解析省市区Service
 * 
 * @author swing.luo
 */
public interface IAnalyzerService {

	/**
	 * 
	 * 解析地址，返回匹配的关键字
	 *
	 * @param tenantId
	 * @param address 地址 格式： 广东省深圳市南山区深南大道9998号万利达科技大厦
	 * @return
	 */
	public AddKeyword find(Integer tenantId, String address);

	/**
	 * 
	 * 解析地址，返回匹配的关键字
	 *
	 * @param tenantId
	 * @param province 省份：广东
	 * @param city 城市：深圳
	 * @param distric 区：南山
	 * @param address 街道地址：深南大道9998号万利达科技大厦
	 * @return
	 */
	public AddKeyword find(Integer tenantId, String province, String city, String distric, String address);

}

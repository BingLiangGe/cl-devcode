/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.addkeyword.service;

import java.util.List;

import com.chenlai.cloud.dms.addkeyword.entity.AddKeyword;

/**
 * 地址关键字库
 * 
 * @author swing.luo
 */
public interface IAddKeywordService {

	/**
	 * 
	 * 根据城市编号 查询关键字地址
	 *
	 * @param cityCode
	 * @return
	 */
	public List<AddKeyword> getListByCity(Integer tenantId, String cityCode);

	/**
	 * 
	 * 根据县，区，地级市编号查询关键字
	 *
	 * @param districCode
	 * @return
	 */
	public List<AddKeyword> getListByDistrict(Integer tenantId, String districCode);

	/**
	 * 
	 * 查询地址关键字
	 *
	 * @param queryParam
	 * @return
	 */
	public List<AddKeyword> queryList(AddKeyword queryParam);

	/**
	 * 
	 * 批量新增关键字信息
	 *
	 * @param cityCode
	 * @return
	 */
	public void saveBatch(List<AddKeyword> addKeywordList);

	/**
	 * 
	 * jslet批量保存方法 ，含增删改
	 *
	 * @param addKeywordList
	 */
	public void saveList(List<AddKeyword> addKeywordList);
}

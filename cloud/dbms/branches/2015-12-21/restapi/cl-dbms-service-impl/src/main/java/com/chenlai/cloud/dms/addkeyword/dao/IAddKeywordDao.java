/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.addkeyword.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.dms.addkeyword.entity.AddKeyword;

/**
 * 地址关键字库
 * 
 * @author swing.luo
 */
public interface IAddKeywordDao extends IDbmsMarker {

	/**
	 * 
	 * 根据城市编号 查询关键字地址
	 *
	 * @param cityCode
	 * @return
	 */
	public List<AddKeyword> getListByCity(@Param("tenantId") Integer tenantId, @Param("cityCode") String cityCode);

	/**
	 * 
	 * 根据县，区，地级市编号查询关键字
	 *
	 * @param districCode
	 * @return
	 */
	public List<AddKeyword> getListByDistrict(@Param("tenantId") Integer tenantId, @Param("districtCode") String districtCode);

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
	 * 根据城市编号 查询关键字地址
	 *
	 * @param cityCode
	 * @return
	 */
	public void saveBatch(@Param("list") List<AddKeyword> addKeywordList);

	/**
	 * 
	 * 修改关键字信息
	 *
	 * @param addKeyword
	 * @return
	 */
	public void update(AddKeyword addKeyword);

	/**
	 * 
	 * 删除
	 *
	 * @param addKeyword
	 * @return
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("keyIds") List<Integer> keyIds);

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dstarea;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 区域DAO接口
 * 
 * @author gavinzhou
 */
public interface IOrcaleDstAreaDao extends IMybatisDao {
	/**
	 * 
	 * 查询表中是否有数据
	 * 
	 *
	 * @return
	 */
	public Integer queryByDstAreaId();

	/**
	 * 
	 * 根据ID批量删除数据
	 *
	 * @param ids
	 */
	public void deleteByDstAreaIds(@Param("ids") List<Integer> ids);

	/**
	 * 
	 * 批量添加或更新数据
	 *
	 * @param dstAreas
	 */
	public void saveOrUpdateDstAreas(@Param("dstAreas") List<OrcaleDstArea> dstAreas);

	/**
	 * 获取最后同步时间
	 *
	 * @return
	 */
	public String queryDstSynTime();
}

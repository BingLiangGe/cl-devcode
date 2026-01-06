/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pettycashbook;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 备用金登记表Dao接口
 *
 * @author Jerry.chen
 */
public interface IPettyCashBookDao extends ITbmsMarker {

	/**
	 * 登记备用金
	 *
	 * @param pettyCashBook
	 */
	public void save(PettyCashBook pettyCashBook);

	/**
	 * 查找备用金
	 *
	 * @param pettyCashBook
	 * @return List<PettyCashBook>
	 */
	public List<PettyCashBook> find(PettyCashBook pettyCashBook);

	/**
	 * 统计直营网点余额
	 *
	 * @param pettyCashBook
	 * @return java.lang.Integer
	 */
	public Integer findBalance(PettyCashBook pettyCashBook);

	/**
	 * 查询统计结果
	 *
	 * @param pettyCashBook
	 * @return List<PettyCashBook>
	 */
	public List<PettyCashBook> findStatistics(PettyCashBook pettyCashBook);

	/**
	 * 根据branchCode查询中心网点
	 *
	 * @param branchCode
	 * @return center
	 */
	public String findCenter(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);
}

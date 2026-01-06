/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.proceduresfee.dao;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.dms.IDbmsMarker;

/**
 * 手续费计算
 * 
 * @author lancn.lin
 */
public interface IProceduresFeeDao extends IDbmsMarker {
	/**
	 * 
	 * 根据费用编号查询手续费
	 *
	 * @param simpleCriteria 查询的map集合参数
	 * @return
	 */
	public List<Map<String, Object>> findFeeByFeeCode(Map<String, Object> simpleCriteria);
}

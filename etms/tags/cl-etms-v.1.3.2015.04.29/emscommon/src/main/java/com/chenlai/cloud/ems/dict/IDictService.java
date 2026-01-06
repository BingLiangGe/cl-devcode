/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dict;

import java.util.List;

/**
 * 字典管理接口
 * 
 * @auther infi.wang
 */
public interface IDictService {
	/**
	 * 
	 * 根据查询条件获取字典列表
	 *
	 * @param dict
	 *            查询条件
	 * @return 字典列表
	 */
	public List<Dict> getDictsByWhere(Dict dict);
	/**
	 * 
	 * 根据机构编号和字典编号条件获取字典明细列表
	 *
	 * @param dict
	 *            查询条件
	 * @return 字典明细列表
	 */
	public List<DictItem> getDictsItemByWhere(DictItem dictitem);
}

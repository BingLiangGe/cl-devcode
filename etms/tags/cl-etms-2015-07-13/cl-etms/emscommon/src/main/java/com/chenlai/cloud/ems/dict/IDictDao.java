/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dict;

import java.util.List;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 字典管理mapper
 * 
 * @auther infi.wang
 */
public interface IDictDao extends IMybatisDao {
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

	/**
	 * 
	 * 根据机构编号查询.
	 *
	 * @param dictitemQuery
	 * @return
	 */
	public List<DictItem> getDictsItemByTenantId(DictItem dictitemQuery);

	/**
	 * 
	 * 根据机构编号查询.
	 *
	 * @param dictQuery
	 * @return
	 */
	public List<Dict> getDictsByTenantId(Dict dictQuery);
}

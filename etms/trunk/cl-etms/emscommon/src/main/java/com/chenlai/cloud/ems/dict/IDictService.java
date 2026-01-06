/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dict;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.ems.user.User;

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
	 * @param dict 查询条件
	 * @return 字典列表
	 */
	public List<Dict> getDictsByWhere(Dict dict);

	/**
	 * 
	 * 根据机构编号和字典编号条件获取字典明细列表
	 *
	 * @param dict 查询条件
	 * @return 字典明细列表
	 */
	public List<DictItem> getDictsItemByWhere(DictItem dictitem);

	/**
	 * 获取更新的数据
	 *
	 * @param tenantId
	 * @param synTime 同步这个时间后的数据, 为空则查所有的
	 * @return 变更的记录
	 * @author swing.luo
	 */
	public List<User> getDictUpdateRecords(Integer tenantId, Date synTime);

	/**
	 * 获取更新的数据
	 *
	 * @param tenantId
	 * @param synTime 同步这个时间后的数据, 为空则查所有的
	 * @return 变更的记录
	 * @author swing.luo
	 */
	public List<User> getDictItemUpdateRecords(Integer tenantId, Date synTime);
}

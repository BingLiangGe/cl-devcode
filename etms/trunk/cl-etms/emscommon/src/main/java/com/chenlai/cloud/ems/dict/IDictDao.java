/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dict;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;
import com.chenlai.cloud.ems.user.User;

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

	/**
	 * 
	 * 删除全表数据
	 *
	 */
	public void deleteDictAllData();

	/**
	 * 
	 * 批量添加数据
	 *
	 * @param dicts
	 */
	public void addDicts(@Param("dicts") List<Dict> dicts);

	/**
	 * 
	 * 删除全表数据
	 *
	 */
	public void deleteDictItemData();

	/**
	 * 
	 * 批量添加数据
	 *
	 * @param dictItems
	 */
	public void addDictItems(@Param("dictItems") List<DictItem> dictItems);

	/**
	 * 获取更新的数据
	 *
	 * @param tenantId
	 * @param synTime 同步这个时间后的数据, 为空则查所有的
	 * @return 变更的记录
	 * @author swing.luo
	 */
	public List<User> getDictUpdateRecords(@Param("tenantId") Integer tenantId, @Param("synTime") Date synTime);

	/**
	 * 获取更新的数据
	 *
	 * @param tenantId
	 * @param synTime 同步这个时间后的数据, 为空则查所有的
	 * @return 变更的记录
	 * @author swing.luo
	 */
	public List<User> getDictItemUpdateRecords(@Param("tenantId") Integer tenantId, @Param("synTime") Date synTime);

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

import java.sql.SQLException;
import java.util.List;

/**
 * 业务对象接口
 * 
 * @auther piano.pi
 */
public interface IBizObjectService {

	/**
	 * 
	 * 查询所有数据.
	 *
	 * @param tenantId 租户ID
	 * @param boId 业务对象ID(主键)
	 * @return
	 * @throws SQLException
	 */
	List<BizRecord> findAll(Integer tenantId, int boId) throws SQLException;

	/**
	 * 
	 * 未实现.
	 *
	 * @param tenantId 租户ID
	 * @param boId 业务对象ID(主键)
	 * @param keyWord
	 * @return
	 */
	BizRecord findById(Integer tenantId, int boId, String keyWord);

	/**
	 * 
	 * 添加数据操作.
	 *
	 * @param tenantId 租户ID
	 * @param boId 业务对象ID(主键)
	 * @param records
	 * @return
	 * @throws SQLException
	 */
	List<BizRecord> insertBizObject(Integer tenantId, int boId, List<BizRecord> records) throws SQLException;

	/**
	 * 
	 * 更新数据操作.
	 *
	 * @param tenantId 租户ID
	 * @param boId 业务对象ID(主键)
	 * @param records
	 * @return
	 * @throws SQLException
	 */
	List<BizRecord> updateBizObject(Integer tenantId, int boId, List<BizRecord> records) throws SQLException;

	/**
	 * 
	 * 删除数据操作.
	 *
	 * @param tenantId 租户ID
	 * @param boId 业务对象ID(主键)
	 * @param records
	 * @return
	 * @throws SQLException
	 */
	List<BizRecord> deleteBizObject(Integer tenantId, int boId, List<BizRecord> records) throws SQLException;
}

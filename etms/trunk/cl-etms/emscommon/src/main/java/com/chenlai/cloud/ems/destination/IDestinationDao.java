/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.destination;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;
import com.chenlai.cloud.ems.user.User;

/**
 * 目的地DAO接口
 * 
 * @auther piano.pi
 */
public interface IDestinationDao extends IMybatisDao {

	/**
	 * 
	 * 根据目的地名称或者机构查询所有目的地.
	 *
	 * @param destinationName
	 * @param tenantId
	 * @return
	 */
	public List<Destination> findAllDestinationsByDestinationNameAndTenantId(@Param("destinationName") String destinationName,
			@Param("tenantId") Integer tenantId);

	/**
	 * 
	 * 根据destinationcode批量删除数据
	 *
	 * @param ids
	 */
	public void deleteDestinationByCodes(@Param("codes") List<String> codes);

	/**
	 * 
	 * 添加或修改数据
	 * 
	 * @param destinations
	 */
	public void saveOrUpdateDestinations(Map<String, Object> destinations);

	/**
	 * 
	 * 查询表中是否有数据
	 *
	 * @return
	 */
	public Integer queryByDestinationcode();

	/**
	 * 获取最后同步时间 TODO.
	 *
	 * @return
	 */
	public String getDestLastSynTime();

	/**
	 * 获取更新的数据
	 *
	 * @param tenantId
	 * @param synTime 同步这个时间后的数据, 为空则查所有的
	 * @return 变更的记录
	 * @author swing.luo
	 */
	public List<User> getDestinationUpdateRecords(@Param("tenantId") Integer tenantId, @Param("synTime") Date synTime);

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.destination;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 *  目的地DAO接口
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
	public List<Destination> findAllDestinationsByDestinationNameAndTenantId(@Param("destinationName")String destinationName,@Param("tenantId")Integer tenantId);

}


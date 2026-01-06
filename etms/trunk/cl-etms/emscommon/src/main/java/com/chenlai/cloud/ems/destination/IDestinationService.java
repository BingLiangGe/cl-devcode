/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.destination;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.ems.user.User;

/**
 * 目的地Service接口
 * 
 * @auther piano.pi
 */
public interface IDestinationService {

	/**
	 * 
	 * 通过目的地名称或者机构查询目的地.
	 *
	 * @param destinationName
	 * @param tenantId
	 * @return
	 */
	public List<Destination> findDestinationsForView(String destinationName, Integer tenantId);

	/**
	 * 获取更新的数据
	 *
	 * @param tenantId
	 * @param synTime 同步这个时间后的数据, 为空则查所有的
	 * @return 变更的记录
	 * @author swing.luo
	 */
	public List<User> getDestinationUpdateRecords(Integer tenantId, Date synTime);
}

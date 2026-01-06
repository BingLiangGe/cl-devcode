/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.destination;

import java.util.List;

/**
 *  目的地Service接口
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
	public List<Destination> findDestinationsForView(String destinationName,Integer tenantId);
}


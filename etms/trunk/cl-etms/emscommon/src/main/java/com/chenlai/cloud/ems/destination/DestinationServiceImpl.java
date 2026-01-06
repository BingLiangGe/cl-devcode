/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.destination;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.user.User;
import com.chenlai.cloud.ems.util.ParamUtils;

/**
 * 目的地Service实现类
 * 
 * @auther piano.pi
 */
@Service
public class DestinationServiceImpl implements IDestinationService {

	@Autowired
	private IDestinationDao destinationDao;

	public List<Destination> findDestinationsForView(String destinationName, Integer tenantId) {
		return destinationDao.findAllDestinationsByDestinationNameAndTenantId(ParamUtils.replaceSQLParam(destinationName), tenantId);
	}

	public List<User> getDestinationUpdateRecords(Integer tenantId, Date synTime) {
		return destinationDao.getDestinationUpdateRecords(tenantId, synTime);
	}

}

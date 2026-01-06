/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.position;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 职位service实现
 * 
 * @author Terry.Zhong
 */
@Service("positionService")
public class PositionServiceImpl implements IPositionService {
	@Autowired
	private IPositionDao positionDao;

	@Override
	public int exists(Integer tenantId, String branchCode, Integer positionId, String positionCode, String positionName, Integer deptId) {
		return positionDao.findPositionCount(tenantId, branchCode, positionId, positionCode, positionName, deptId);
	}
}

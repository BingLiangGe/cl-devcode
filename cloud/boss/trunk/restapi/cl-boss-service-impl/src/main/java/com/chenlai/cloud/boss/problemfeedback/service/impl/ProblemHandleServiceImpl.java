/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.problemfeedback.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.boss.problemfeedback.dao.IProblemHandleDao;
import com.chenlai.cloud.boss.problemfeedback.entity.ProblemHandle;
import com.chenlai.cloud.boss.problemfeedback.service.IProblemHandleService;

/**
 * problemHandleService实现
 * 
 * @author tenny.peng
 */
@Service("problemHandleService")
public class ProblemHandleServiceImpl implements IProblemHandleService {
	@Autowired
	private IProblemHandleDao problemHandleDao;

	@Override
	public void addProblemHandle(ProblemHandle problemHandle) {
		problemHandleDao.addProblemHandle(problemHandle);
	}

	@Override
	public List<ProblemHandle> queryProblemHandle(Map<String, Object> param) {
		return problemHandleDao.queryProblemHandle(param);
	}
}

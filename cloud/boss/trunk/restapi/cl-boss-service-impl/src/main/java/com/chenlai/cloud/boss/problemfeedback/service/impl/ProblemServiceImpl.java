/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.problemfeedback.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.boss.problemfeedback.dao.IProblemDao;
import com.chenlai.cloud.boss.problemfeedback.entity.Problem;
import com.chenlai.cloud.boss.problemfeedback.service.IProblemService;

/**
 * problemService实现
 * 
 * @author tenny.peng
 */
@Service("problemService")
public class ProblemServiceImpl implements IProblemService {
	@Autowired
	private IProblemDao problemDao;

	@Override
	public void addProblem(Problem problem) {
		problemDao.addProblem(problem);
	}
	
	@Override
	public void updateProblem(Problem problem) {
		problemDao.updateProblem(problem);
	}
	
	@Override
	public void deleteProblem(Problem problem) {
		problemDao.deleteProblem(problem);
	}

	@Override
	public List<Problem> queryProblem(Map<String, Object> param) {
		return problemDao.queryProblem(param);
	}

}

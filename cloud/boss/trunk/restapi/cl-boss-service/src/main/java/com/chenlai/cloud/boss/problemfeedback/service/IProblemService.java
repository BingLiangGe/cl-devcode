/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.problemfeedback.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.boss.problemfeedback.entity.Problem;

/**
 * 问题service接口
 *
 * @author tenny.peng
 */
public interface IProblemService {

	/**
	 * 
	 * 保存Problem
	 * 
	 * @param Problem
	 * @return
	 */
	public void addProblem(Problem problem);
	
	/**
	 * 更新Problem
	 * 
	 * @param problem
	 */
	public void updateProblem(Problem problem);
	
	/**
	 * 删除Problem
	 * 
	 * @param problem
	 */
	public void deleteProblem(Problem problem);

	/**
	 * 查询Problem
	 * 
	 * @param param
	 * @return
	 */
	public List<Problem> queryProblem(Map<String, Object> param);
	
}

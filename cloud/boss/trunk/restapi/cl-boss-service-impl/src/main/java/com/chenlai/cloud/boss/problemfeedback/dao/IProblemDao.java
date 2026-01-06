/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.problemfeedback.dao;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.boss.IBossMarker;
import com.chenlai.cloud.boss.problemfeedback.entity.Problem;

/**
 * 问题Dao接口
 *
 * @author tenny.peng
 */
public interface IProblemDao extends IBossMarker {

	/**
	 * 
	 * 保存Problem
	 * 
	 * @param problem
	 * @return
	 */
	public void addProblem(Problem problem);
	
	/**
	 * 
	 * 保存Problem
	 * 
	 * @param problem
	 * @return
	 */
	public void updateProblem(Problem problem);
	
	/**
	 * 
	 * 删除Problem
	 * 
	 * @param problem
	 * @return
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

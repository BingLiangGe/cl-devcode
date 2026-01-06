/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.problemfeedback.service;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.boss.problemfeedback.entity.ProblemHandle;

/**
 * 问题处理service接口
 *
 * @author tenny.peng
 */
public interface IProblemHandleService {

	/**
	 * 
	 * 保存ProblemHandle
	 * 
	 * @param ProblemHandle
	 * @return
	 */
	public void addProblemHandle(ProblemHandle problemHandle);
	
	/**
	 * 查询ProblemHandle
	 * 
	 * @param param
	 * @return
	 */
	public List<ProblemHandle> queryProblemHandle(Map<String, Object> param);

	

}

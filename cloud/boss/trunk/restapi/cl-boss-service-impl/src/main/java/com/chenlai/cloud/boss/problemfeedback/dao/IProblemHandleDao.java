/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.problemfeedback.dao;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.boss.IBossMarker;
import com.chenlai.cloud.boss.problemfeedback.entity.ProblemHandle;

/**
 * 问题处理Dao接口
 *
 * @author tenny.peng
 */
public interface IProblemHandleDao extends IBossMarker {

	/**
	 * 
	 * 保存ProblemHandle
	 * 
	 * @param problemHandle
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

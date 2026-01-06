/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.problemfeedback;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.boss.problemfeedback.entity.Problem;
import com.chenlai.cloud.boss.problemfeedback.entity.ProblemHandle;
import com.chenlai.cloud.boss.problemfeedback.service.IProblemHandleService;
import com.chenlai.cloud.boss.problemfeedback.service.IProblemService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 问题处理控制器
 *
 * @author Tenny.Peng
 *
 */
@RestController
@RequestMapping("/problemhandle")
public class ProblemHandleController {
	/**
	 * 日志读写器
	 */
	private static Logger logger = LoggerFactory.getLogger(ProblemHandleController.class);

	@Autowired
	private IProblemHandleService problemHandleService;
	@Autowired
	private IProblemService problemService;

	/**
	 * 保存问题反馈信息
	 * 
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/saveproblemhandle", method = RequestMethod.POST)
	public StaticExchangeEntity<ProblemHandle> saveProblem(@RequestBody StaticExchangeEntity<ProblemHandle> condition) {
		try {
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer userId = userSession.getUserId();
			
			List<ProblemHandle> problemHandleList = condition.getMain();
			if (problemHandleList != null && problemHandleList.size() > 0) {
				condition.setErrorMessage("保存成功!");
				Problem problem = new Problem();
				for(ProblemHandle problemHandle : problemHandleList){
					problemHandle.setHandler(userId);
					problemHandle.setHandleTime(new Date());
					problemHandleService.addProblemHandle(problemHandle);
					//更新问题状态和当前处理人
					problem.setQuestionId(problemHandle.getQuestionId());
					if(problemHandle.getNextHandler() == null){
						problem.setCurrHandler(userId);
					}else{
						problem.setCurrHandler(problemHandle.getNextHandler());
					}
					if(problemHandle.getHandleMethod() == ProblemHandle.ProblemHandleMethod.HANDLED.getValue()){
						problem.setState(Problem.ProblemState.PROCESSED.getValue());
					}else{
						problem.setState(Problem.ProblemState.PROCESSING.getValue());
					}
					problemService.updateProblem(problem);
				}
			}else{
				condition.setErrorMessage("问题处理信息有误!");
			}
			return condition;
		} catch (CLException e) {
			logger.error("保存问题处理信息出错:", e);
			e.printStackTrace();
			return null;
		}
	}
	
	/**
	 * 查询问题信息
	 *
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/queryproblemHandle", method = RequestMethod.POST)
	public StaticExchangeEntity<ProblemHandle> queryHandle(@RequestBody StaticExchangeEntity<ProblemHandle> condition) {
		try{
			StaticExchangeEntity<ProblemHandle> result = new StaticExchangeEntity<ProblemHandle>();
			Map<String, Object> criteria = condition.getSimpleCriteria();
			List<ProblemHandle> problemHandles = problemHandleService.queryProblemHandle(criteria);
			result.setMain(problemHandles);
			return result;
		} catch (CLException e) {
			logger.error("查询问题处理信息出错:", e);
			e.printStackTrace();
			return null;
		}
	}
	
}

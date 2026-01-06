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
import com.chenlai.cloud.boss.problemfeedback.service.IProblemService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 问题反馈控制器
 *
 * @author Tenny.Peng
 *
 */
@RestController
@RequestMapping("/problemfeedback")
public class ProblemController {
	/**
	 * 日志读写器
	 */
	private static Logger logger = LoggerFactory.getLogger(ProblemController.class);

	@Autowired
	private IProblemService problemService;

	/**
	 * 保存问题反馈信息
	 * 
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/saveproblem", method = RequestMethod.POST)
	public StaticExchangeEntity<Problem> saveProblem(@RequestBody StaticExchangeEntity<Problem> condition) {
		try {
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer userId = userSession.getUserId();
			
			List<Problem> problemList = condition.getMain();
			if (problemList != null && problemList.size() > 0) {
				condition.setErrorMessage("保存成功!");
				for(Problem problem : problemList){
					if(null == problem.getQuestionId()){
						//新增
						problem.setBooker(userId);
						problem.setBookTime(new Date());
						problem.setState(Problem.ProblemState.PENDING.getValue());
						problemService.addProblem(problem);
					}else{
						//更新
						problemService.updateProblem(problem);
					}
				}
			}else{
				condition.setErrorMessage("问题反馈信息有误!");
			}
			return condition;
		} catch (CLException e) {
			logger.error("保存问题反馈信息出错:", e);
			e.printStackTrace();
			return null;
		}
	}
	
	/**
	 * 删除问题
	 * 
	 * @param condition
	 * @return
	 */
	@RequestMapping(value = "/deleteproblem", method = RequestMethod.POST)
	public StaticExchangeEntity<Problem> deleteProblem(@RequestBody StaticExchangeEntity<Problem> condition){
		try{
			List<Problem> problemList = condition.getMain();
			if (problemList != null && problemList.size() > 0) {
				condition.setErrorMessage("删除成功!");
				for(Problem problem : problemList){
					problemService.deleteProblem(problem);
				}
			}else{
				condition.setErrorMessage("没有数据可删除!");
			}
			return condition;
		} catch (CLException e) {
			logger.error("删除问题出错:", e);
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
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/queryproblem", method = RequestMethod.POST)
	public StaticExchangeEntity<Problem> queryProblem(@RequestBody StaticExchangeEntity<Problem> condition) {
		try{
			StaticExchangeEntity<Problem> result = new StaticExchangeEntity<Problem>();
			Map<String, Object> criteria = condition.getSimpleCriteria();
			if(criteria != null){
				List<String> bookTime = (List<String>) criteria.get("bookTime");
				if (bookTime != null && bookTime.size() > 0) {
					criteria.put("startTime", DateUtil.parseISODate(bookTime.get(0)));
					if(bookTime.size() > 1){
						criteria.put("endTime", DateUtil.parseISODate(bookTime.get(1)));
					}
				}
			}
			List<Problem> problems = problemService.queryProblem(criteria);
			result.setMain(problems);
			return result;
		} catch (CLException e) {
			logger.error("查询问题信息出错:", e);
			e.printStackTrace();
			return null;
		}
	}
}

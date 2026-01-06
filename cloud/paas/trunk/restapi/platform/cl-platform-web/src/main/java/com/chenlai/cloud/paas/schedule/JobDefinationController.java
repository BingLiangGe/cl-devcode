/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.schedule;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.schedule.entity.JobDefination;
import com.chenlai.cloud.paas.schedule.service.IJobDefinationService;
import com.chenlai.cloud.paas.solution.service.ISolutionService;

/**
 * 任务定义控制器
 * 
 * @author gavinzhou
 */
@RestController
public class JobDefinationController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IJobDefinationService scheduleService;

	@Autowired
	private ISolutionService solutionService;

	/**
	 * 
	 * 获取指定产品的任务列表
	 *
	 * @return
	 */
	@RequestMapping(value = "/query/tasks", method = RequestMethod.POST)
	public StaticExchangeEntity<JobDefination> queryTasks(@RequestBody StaticExchangeEntity<JobDefination> condition) {
		if (log.isInfoEnabled()) {
			log.info("查询任务列表，参数" + condition.toString());
		}

		// 查询条件对象
		JobDefination task = new JobDefination();

		// 租户ID
		Integer tenantId = null;
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			tenantId = (Integer) map.get("tenantId");
			task.setTaskName((String) map.get("taskName"));
			task.setTaskObject((String) map.get("taskObject"));
		}

		// 添加产品编码的查询条件
		UserSession userSession = UserSessionContext.getSessionContext();
		if (tenantId == null) {
			tenantId = userSession.getTenantId();
		}

		// 查询租户能访问的产品
		List<String> productCodes = solutionService.findProduct(tenantId);
		if (productCodes == null || productCodes.isEmpty()) {
			return condition;
		}
		task.setProductCodes(productCodes);

		// 查询数据
		List<JobDefination> tasks = scheduleService.findTaskList(task);
		condition.setMain(tasks);
		return condition;
	}

	/**
	 * 
	 * 保存、修改、删除任务
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/save/task", method = RequestMethod.POST)
	public StaticExchangeEntity<JobDefination> saveOrUpdateTask(@RequestBody StaticExchangeEntity<JobDefination> entity) {
		List<JobDefination> tasks = entity.getMain();
		if (tasks.isEmpty()) {
			log.info(MessageHelper.getMessage("schedule_0001"));
			entity.setErrorCode("schedule_0001");
			entity.setErrorMessage(MessageHelper.getMessage("schedule_0001"));
			return entity;
		}
		return scheduleService.operationDispense(tasks, entity);
	}
}

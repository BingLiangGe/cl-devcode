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
import com.chenlai.cloud.paas.schedule.entity.JobSchedule;
import com.chenlai.cloud.paas.schedule.service.IJobDefinationService;
import com.chenlai.cloud.paas.schedule.service.IJobScheduleService;

/**
 * 任务调度控制器
 * 
 * @author gavinzhou
 */
@RestController
public class JobScheduleController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IJobScheduleService jobScheduleService;

	@Autowired
	private IJobDefinationService jobDefinationService;

	@RequestMapping(value = "/query/jobschedule", method = RequestMethod.POST)
	public StaticExchangeEntity<JobSchedule> querySchedule(@RequestBody StaticExchangeEntity<JobSchedule> condition) {
		if (log.isInfoEnabled()) {
			log.info("查询任务列表，参数" + condition.toString());
		}

		// 取得用户会话信息
		UserSession userSession = UserSessionContext.getSessionContext();

		// 查询参数
		JobSchedule jobSchedule = new JobSchedule();
		Integer tenantId = null;
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			tenantId = (Integer) map.get("tenantId");
		}
		if (tenantId == null) {
			tenantId = userSession.getTenantId();
		}
		jobSchedule.setTenantId(tenantId);

		// 查询数据
		List<JobSchedule> jobSchedules = jobScheduleService.findJobSchedules(jobSchedule, userSession.getProductCodes());
		condition.setMain(jobSchedules);
		return condition;
	}

	@RequestMapping(value = "/save/jobschedule", method = RequestMethod.POST)
	public StaticExchangeEntity<JobSchedule> saveOrUpdateSchedule(@RequestBody StaticExchangeEntity<JobSchedule> entity) {
		List<JobSchedule> jobSchedules = entity.getMain();
		if (jobSchedules.isEmpty()) {
			log.info(MessageHelper.getMessage("schedule_0001"));
			entity.setErrorCode("schedule_0001");
			entity.setErrorMessage(MessageHelper.getMessage("schedule_0001"));
			return entity;
		}
		return jobScheduleService.operationDispense(jobSchedules, entity);
	}

	/**
	 * 
	 * 立即启动服务
	 *
	 * @param scheduleId 任务调度ID
	 */
	@RequestMapping(value = "/startup/server", method = RequestMethod.POST)
	public void startUpServer(String scheduleId) {
		if (scheduleId != null) {

		}
	}
}

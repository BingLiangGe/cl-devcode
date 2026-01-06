/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.schedule.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.quartz.CronExpression;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.schedule.dao.IJobDefinationDao;
import com.chenlai.cloud.paas.schedule.dao.IJobScheduleDao;
import com.chenlai.cloud.paas.schedule.entity.JobDefination;
import com.chenlai.cloud.paas.schedule.entity.JobSchedule;
import com.taobao.pamirs.schedule.ConsoleManager;
import com.taobao.pamirs.schedule.strategy.ScheduleStrategy;
import com.taobao.pamirs.schedule.strategy.ScheduleStrategy.Kind;
import com.taobao.pamirs.schedule.taskmanager.ScheduleTaskType;

/**
 * 任务调度服务实现
 * 
 * @author gavinzhou
 */
@Service
public class JobScheduleServiceImpl implements IJobScheduleService {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	// 任务类型常量
	private final String SCHEDULE = "Schedule";

	private final String JAVA = "Java";

	private final String BEAN = "Bean";

	public final static String STS_RESUME = "resume";

	/**
	 * 暂停状态
	 */
	private final Integer STOP_STATUS = 0;

	/**
	 * 失效状态
	 */
	private final Integer INVALID_STATUS = 2;

	@Autowired
	private IJobScheduleDao jobScheduleDao;

	@Autowired
	private IJobDefinationDao jobDefinationDao;

	@Override
	public List<JobSchedule> findJobSchedules(JobSchedule jobSchedule, List<String> productCodes) {
		return jobScheduleDao.findJobSchedules(jobSchedule.getTenantId(), productCodes);
	}

	@Override
	public void addJobSchedule(JobSchedule jobSchedule) {
		if (jobSchedule != null) {
			jobScheduleDao.addJobSchedule(jobSchedule);
		}

	}

	@Override
	public void upJobSchedule(JobSchedule jobSchedule) {
		if (jobSchedule != null) {
			boolean isStop = false;
			if (STOP_STATUS == jobSchedule.getStatus()) {
				isStop = true;
			}
			// 修改zookeeper中的数据
			JobDefination jobDefination = jobDefinationDao.findTaskById(jobSchedule.getTaskId());
			// 策略名称
			String strategyName = jobDefination.getStrategyName() + "-" + jobSchedule.getTenantId();
			try {
				ScheduleStrategy zkscheduleStrategy = ConsoleManager.getScheduleStrategyManager().loadStrategy(strategyName);
				if (zkscheduleStrategy != null) {
					// 如果zookeeper中存在策略和任务，则修改
					if (isStop) {
						ConsoleManager.getScheduleStrategyManager().pause(strategyName);
						createOrUpStrategy(packScheduleStrategy(jobSchedule, jobDefination), isStop);
						createOrUpTask(packTask(jobSchedule, jobDefination));
					} else if (!isStop) {
						// 执行开始时间、结束执行时间、休眠时间的修改，需要先把策略暂停，再修改zookeeper中的数据，最后启动才会生效
						ConsoleManager.getScheduleStrategyManager().pause(strategyName);
						createOrUpStrategy(packScheduleStrategy(jobSchedule, jobDefination), isStop);
						createOrUpTask(packTask(jobSchedule, jobDefination));
						ConsoleManager.getScheduleStrategyManager().resume(strategyName);
					}
				} else {
					// 不存在则创建
					ScheduleStrategy newscheduleStrategy = packScheduleStrategy(jobSchedule, jobDefination);
					createOrUpStrategy(newscheduleStrategy, isStop);
					createOrUpTask(packTask(jobSchedule, jobDefination));
				}
				jobScheduleDao.upJobSchedule(jobSchedule);
			} catch (Exception e) {
				log.error("策略" + jobDefination.getStrategyName() + "停止失败！", e);
			}
		}
	}

	@Override
	public boolean delJobScheduleById(JobSchedule jobSchedule) {
		boolean delResult = true;
		if (jobSchedule != null) {
			// 删除zookeeper中的数据
			JobDefination jobDefination = jobDefinationDao.findTaskById(jobSchedule.getTaskId());
			try {
				ConsoleManager.getScheduleStrategyManager().deleteMachineStrategy(jobDefination.getStrategyName() + "-" + jobSchedule.getTenantId());
				ConsoleManager.getScheduleDataManager().deleteTaskType(jobDefination.getTaskName() + "-" + jobSchedule.getTenantId());
				// 删除本地记录
				jobScheduleDao.delJobScheduleById(jobSchedule.getScheduleId());
			} catch (Exception e) {
				delResult = false;
				log.error("Zookeeper数据删除失败!", e);
			}
		}
		return delResult;
	}

	@Override
	public StaticExchangeEntity<JobSchedule> operationDispense(List<JobSchedule> jobSchedules, StaticExchangeEntity<JobSchedule> result) {
		if (null != jobSchedules && !jobSchedules.isEmpty()) {
			List<JobSchedule> addList = new ArrayList<JobSchedule>();
			List<JobSchedule> upList = new ArrayList<JobSchedule>();
			List<JobSchedule> delList = new ArrayList<JobSchedule>();
			for (int i = 0; i < jobSchedules.size(); i++) {
				JobSchedule jobSchedule = jobSchedules.get(i);
				if (jobSchedule.inserted()) {
					addList.add(jobSchedule);
					continue;
				}
				if (jobSchedule.updated()) {
					upList.add(jobSchedule);
					continue;
				}
				if (jobSchedule.deleted()) {
					delList.add(jobSchedule);
					continue;
				}
			}
			// 添加
			for (JobSchedule jobSchedule : addList) {
				JobSchedule schedule = jobScheduleDao.findByTaskIdAndTenantId(jobSchedule.getTaskId(), jobSchedule.getTenantId(), null);
				if (schedule == null) {
					if (!checkCron(jobSchedule)) {
						result.setErrorCode("schedule_0005");
						result.setErrorMessage(MessageHelper.getMessage("schedule_0005"));
					} else {
						addJobSchedule(jobSchedule);
						boolean isStop = false;
						if (STOP_STATUS == jobSchedule.getStatus()) {
							isStop = true;
						}
						// 在zookeeper中创建策略
						JobDefination jobDefination = jobDefinationDao.findTaskById(jobSchedule.getTaskId());
						createOrUpStrategy(packScheduleStrategy(jobSchedule, jobDefination), isStop);
						// 在zookeeper中创建任务
						createOrUpTask(packTask(jobSchedule, jobDefination));
					}
				} else {
					result.setErrorCode("schedule_0003");
					result.setErrorMessage(MessageHelper.getMessage("schedule_0003", new Object[] { schedule.getTaskId(), schedule.getTenantId() }));
				}
			}
			// 修改
			for (JobSchedule jobSchedule : upList) {
				JobSchedule schedule = jobScheduleDao.findByTaskIdAndTenantId(jobSchedule.getTaskId(), jobSchedule.getTenantId(),
						jobSchedule.getScheduleId());
				if (schedule == null) {
					if (!checkCron(jobSchedule)) {
						result.setErrorCode("schedule_0005");
						result.setErrorMessage(MessageHelper.getMessage("schedule_0005"));
					} else {
						upJobSchedule(jobSchedule);
					}
				} else {
					result.setErrorCode("schedule_0003");
					result.setErrorMessage(MessageHelper.getMessage("schedule_0003", new Object[] { schedule.getTaskId(), schedule.getTenantId() }));
				}
			}
			// 删除
			for (JobSchedule jobSchedule : delList) {
				boolean delResult = delJobScheduleById(jobSchedule);
				if (!delResult) {
					result.setErrorCode("schedule_0006");
					result.setErrorMessage(MessageHelper.getMessage("schedule_0006"));
				}
			}
		}
		return result;
	}

	/**
	 * 
	 * 校验cron表达是否合法
	 *
	 * @param jobSchedule
	 * @return false：不合法 true：合法
	 */
	private boolean checkCron(JobSchedule jobSchedule) {
		boolean checkResult = true;
		// 校验cron表达式是否合法
		checkResult = CronExpression.isValidExpression(jobSchedule.getStartTimeStr());
		if (checkResult && !StringUtils.isEmpty(jobSchedule.getEndTimeStr())) {
			checkResult = CronExpression.isValidExpression(jobSchedule.getEndTimeStr());
		}
		return checkResult;
	}

	public ScheduleTaskType packTask(JobSchedule jobSchedule, JobDefination jobDefination) {
		ScheduleTaskType taskType = new ScheduleTaskType();
		taskType.setBaseTaskType(jobDefination.getTaskName() + "-" + jobSchedule.getTenantId());// 任务名称
		taskType.setDealBeanName(jobDefination.getTaskObject());// 任务处理的SpringBean
		taskType.setHeartBeatRate(10000L);// 心跳频率(秒)
		taskType.setJudgeDeadInterval(60000L);// 假定服务死亡间隔(秒)
		taskType.setThreadNumber(1);// 暂定一个线程
		taskType.setProcessorType("SLEEP");// SLEEP 和 NOTSLEEP
		taskType.setFetchDataNumber(0);// 每次获取数据量
		taskType.setExecuteNumber(1);// 每次执行数量
		taskType.setSleepTimeNoData(30000);// 没有数据时休眠时长(毫秒)
		// 每次处理完数据后休眠时间(秒)
		taskType.setSleepTimeInterval(jobSchedule.getSleepTime() == null ? 0 : jobSchedule.getSleepTime() * 1000);
		// 执行开始时间
		taskType.setPermitRunStartTime(jobSchedule.getStartTimeStr());
		// 执行结束时间
		taskType.setPermitRunEndTime(jobSchedule.getEndTimeStr());
		// 自定义参数
		// taskType.setTaskParameter(jobSchedule.getCustomparam());
		taskType.setTaskItems(ScheduleTaskType.splitTaskItem("1"));// 任务项
		taskType.setTaskParameter(jobSchedule.getTenantId() + "");// 设置租户ID
		taskType.setSts(STS_RESUME);
		return taskType;
	}

	/**
	 * 
	 * 在zookeeper中创建任务
	 *
	 * @param jobSchedule
	 */
	private void createOrUpTask(ScheduleTaskType taskType) {
		try {
			ConsoleManager.getScheduleDataManager().updateBaseTaskType(taskType);
			log.info("任务" + taskType.getBaseTaskType() + "创建成功！");
		} catch (Exception e) {
			log.error("任务" + taskType.getBaseTaskType() + "创建失败！", e);
		}
	}

	/**
	 * 
	 * 封装策略数据
	 *
	 * @param jobSchedule
	 * @return
	 */
	private ScheduleStrategy packScheduleStrategy(JobSchedule jobSchedule, JobDefination jobDefination) {
		ScheduleStrategy scheduleStrategy = new ScheduleStrategy();
		scheduleStrategy.setStrategyName(jobDefination.getStrategyName() + "-" + jobSchedule.getTenantId());
		scheduleStrategy.setKind(convertTaskType(jobDefination.getTaskType()));
		scheduleStrategy.setTaskName(jobDefination.getTaskName() + "-" + jobSchedule.getTenantId() + "$" + jobSchedule.getScheduleId());
		scheduleStrategy.setNumOfSingleServer(1);
		scheduleStrategy.setAssignNum(1);
		scheduleStrategy.setTaskParameter("");
		scheduleStrategy.setIPList(new String[] { "127.0.0.1" });// 表示可在任何机器上运行
		return scheduleStrategy;
	}

	/**
	 * 
	 * 在zookeeper中创建策略,如存在，就修改
	 *
	 * @param scheduleStrategy 策略数据
	 * @param isStop 是否需要停止 true：停止 false：启动
	 */
	private void createOrUpStrategy(ScheduleStrategy scheduleStrategy, boolean isStop) {

		try {
			ConsoleManager.getScheduleStrategyManager().updateScheduleStrategy(scheduleStrategy);
			log.info("策略" + scheduleStrategy.getStrategyName() + "创建成功！");
		} catch (Exception e) {
			log.error("策略" + scheduleStrategy.getStrategyName() + "创建失败！", e);
		}
		if (isStop) {
			// 暂停任务
			try {
				ConsoleManager.getScheduleStrategyManager().pause(scheduleStrategy.getStrategyName());
				log.info("策略" + scheduleStrategy.getStrategyName() + "停止成功！");
			} catch (Exception e) {
				log.error("策略" + scheduleStrategy.getStrategyName() + "停止失败！", e);
			}
		}
	}

	/**
	 * 
	 * 根据任务类型转换成对应的Kind的枚举对象,默认返回Schedule类型
	 *
	 * @param taskType
	 * @return
	 */
	private Kind convertTaskType(String taskType) {
		if (StringUtils.isEmpty(taskType)) {
			return Kind.Schedule;
		}
		if (SCHEDULE.equals(taskType)) {
			return Kind.Schedule;
		} else if (JAVA.equals(taskType)) {
			return Kind.Java;
		} else if (BEAN.equals(taskType)) {
			return Kind.Bean;
		}
		return Kind.Schedule;
	}

	@Override
	public List<JobSchedule> findJobScheduleByTaskId(Integer taskId) {
		List<JobSchedule> jobSchedules = new ArrayList<JobSchedule>();
		if (taskId != null) {
			jobSchedules = jobScheduleDao.findJobScheduleByTaskId(taskId);
		}
		return jobSchedules;
	}

	@Override
	public void upJobScheduleByTaskId(JobSchedule schedule, JobDefination jobDefination) {
		if (schedule != null && jobDefination != null) {
			// 删除zookeeper中的数据
			try {
				ConsoleManager.getScheduleStrategyManager().deleteMachineStrategy(jobDefination.getStrategyName() + "-" + schedule.getTenantId());
				ConsoleManager.getScheduleDataManager().deleteTaskType(jobDefination.getTaskName() + "-" + schedule.getTenantId());
			} catch (Exception e) {
				log.error("Zookeeper数据删除失败!", e);
			}
			// 任务调度状态改为失效
			jobScheduleDao.upStatusById(schedule.getScheduleId(), INVALID_STATUS);
		}
	}

	@Override
	public JobSchedule findJobScheduleById(Integer scheduleId) {
		JobSchedule jobSchedule = new JobSchedule();
		if (scheduleId != null) {
			jobSchedule = jobScheduleDao.findJobScheduleById(scheduleId);
		}
		return jobSchedule;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.task;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.chenlai.cloud.dms.analyzer.service.IAnalyzerService;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.taobao.pamirs.schedule.IScheduleTaskDealSingle;
import com.taobao.pamirs.schedule.TaskItemDefine;

/**
 * 订单分拣定时任务
 * 
 * @author swing.luo
 */
@Component("sortOrderTask")
public class SortOrderTask implements IScheduleTaskDealSingle<Order> {

	@Autowired
	private IOrderService orderService;

	@Autowired
	private IAnalyzerService analyzerService;

	@Override
	public Comparator<Order> getComparator() {
		return null;
	}

	@Override
	public List<Order> selectTasks(String tenantId, String taskId, int arg2, List<TaskItemDefine> arg3, int arg4) throws Exception {
		// 查询待分拣的订单
		return orderService.findUnsortOrder(Integer.valueOf(tenantId));
	}

	@Override
	public boolean execute(Order order, String taskId) throws Exception {
		orderService.systemSortOrder(order);
		return true;
	}

}

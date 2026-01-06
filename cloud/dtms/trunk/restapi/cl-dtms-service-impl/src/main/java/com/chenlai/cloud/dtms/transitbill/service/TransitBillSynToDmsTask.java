/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.transitbill.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dtms.transitbill.entity.Transitbill;
import com.taobao.pamirs.schedule.IScheduleTaskDealSingle;
import com.taobao.pamirs.schedule.TaskItemDefine;

/**
 * 定时把收件、到件、派件的扫描数据同步到DMS
 * 
 * @author gavinzhou
 */
@Service("transitBillSynToDmsTask")
public class TransitBillSynToDmsTask implements IScheduleTaskDealSingle<Map<String, List<Transitbill>>> {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private ITransitBillService transitBillService;

	@Override
	public List<Map<String, List<Transitbill>>> selectTasks(String taskParameter, String ownSign, int taskItemNum, List<TaskItemDefine> taskItemList,
			int eachFetchDataNum) throws Exception {
		Integer tenantId = Integer.parseInt(taskParameter);
		// 获取dtms库中的transitbill表中的数据
		List<Map<String, List<Transitbill>>> lists = new ArrayList<Map<String, List<Transitbill>>>();
		List<Transitbill> transitbills = transitBillService.findTransitBills(tenantId);
		if (transitbills != null && !transitbills.isEmpty()) {
			Map<String, List<Transitbill>> map = new HashMap<String, List<Transitbill>>();
			map.put("transitbills", transitbills);
			lists.add(map);
		}
		return lists;
	}

	@Override
	public Comparator<Map<String, List<Transitbill>>> getComparator() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean execute(Map<String, List<Transitbill>> task, String ownSign) throws Exception {
		try {
			// 把数据写入到dms
			List<Transitbill> transitBills = task.get("transitbills");
			transitBillService.synDataAndUpLocalData(transitBills);
		} catch (Exception e) {
			log.error("定时同步Transitbill数据异常！", e);
			return false;
		}
		return true;
	}
}

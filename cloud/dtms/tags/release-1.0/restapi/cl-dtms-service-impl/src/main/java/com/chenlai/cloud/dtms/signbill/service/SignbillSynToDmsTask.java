/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dtms.signbill.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dtms.signbill.dao.ISignbillDao;
import com.chenlai.cloud.dtms.signbill.entity.PdaSignBill;
import com.taobao.pamirs.schedule.IScheduleTaskDealSingle;
import com.taobao.pamirs.schedule.TaskItemDefine;

/**
 * 定时把dtms的签收扫描数据同步到dbms
 * 
 * @author gavinzhou
 */
@Service("signbillSynToDmsTask")
public class SignbillSynToDmsTask implements IScheduleTaskDealSingle<Map<String, List<PdaSignBill>>> {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private ISignbillDao signbillDao;

	@Autowired
	private ISignBillService signBillService;

	@Override
	public List<Map<String, List<PdaSignBill>>> selectTasks(String taskParameter, String ownSign, int taskItemNum, List<TaskItemDefine> taskItemList,
			int eachFetchDataNum) throws Exception {
		Integer tenantId = Integer.parseInt(taskParameter);
		// 获取dtms库中的签收数据
		List<PdaSignBill> signbills = signBillService.findSignbills(tenantId);
		List<Map<String, List<PdaSignBill>>> result = new ArrayList<Map<String, List<PdaSignBill>>>();
		if (signbills != null && !signbills.isEmpty()) {
			Map<String, List<PdaSignBill>> maps = new HashMap<String, List<PdaSignBill>>();
			maps.put("signbills", signbills);
			result.add(maps);
		}
		return result;
	}

	@Override
	public Comparator<Map<String, List<PdaSignBill>>> getComparator() {
		return null;
	}

	@Override
	public boolean execute(Map<String, List<PdaSignBill>> task, String ownSign) throws Exception {
		try {
			List<PdaSignBill> signbills = task.get("signbills");
			signBillService.synDataToDms(signbills);
		} catch (Exception e) {
			log.error("定时同步signbill表中数据异常！", e);
			return false;
		}
		return true;
	}

}

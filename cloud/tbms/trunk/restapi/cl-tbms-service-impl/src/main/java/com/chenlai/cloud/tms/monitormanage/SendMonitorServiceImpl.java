/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 发货监控
 * 
 * @author Evlis.cai
 */
@Service("sendMonitorService")
public class SendMonitorServiceImpl implements ISendMonitorService {

	@Autowired
	private ISendMonitorDao sendMonitorDao;

	/**
	 * 获取发货数据
	 */
	@Override
	public List<StowageMonitorDetail> findStowageMonitor(StowageMonitorDetail stowageMonitor) {
		List<StowageMonitorDetail> result = null;
		try {
			result = sendMonitorDao.findSendMonitor(stowageMonitor);

			for (int i = 0; i < result.size(); i++) {
				int stowageamount = 0;
				int stowageTransit = 0;
				int transitamount = 0;
				int transitnotstowage = 0;
				if (result.get(i).getStowageAmount() != null) {
					stowageamount = result.get(i).getStowageAmount();
				} else {
					result.get(i).setStowageAmount(0);
				}
				if (result.get(i).getStowageNotTransit() != null) {
					stowageTransit = result.get(i).getStowageNotTransit();
				} else {
					result.get(i).setStowageNotTransit(0);
				}

				if (result.get(i).getTransitAmount() != null) {
					transitamount = result.get(i).getTransitAmount();
				} else {
					result.get(i).setTransitAmount(0);
				}
				if (result.get(i).getTransitNotStowage() != null) {
					transitnotstowage = result.get(i).getTransitNotStowage();
				} else {
					result.get(i).setTransitNotStowage(0);
				}
				result.get(i).setStowageNotTransit(stowageamount - stowageTransit);
				result.get(i).setTransitNotStowage(transitamount - transitnotstowage);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	/**
	 * 获取已配载数据
	 */
	@Override
	public List<StowageMonitorDetail> findStowageDetail(StowageMonitorDetail stowageMonitorDetail) {
		// TODO Auto-generated method stub
		List<StowageMonitorDetail> result = null;
		try {
			result = sendMonitorDao.findStowageDetail(stowageMonitorDetail);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	/**
	 * 获取已扫描数据
	 */
	@Override
	public List<IDynamicEntity> findTransitDetail(Integer tenantId, Map<String, Object> simpleCriteria) {
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		if (simpleCriteria != null) {
			simpleCriteria.put("tenantId", tenantId);
			result = sendMonitorDao.stowageTransitDetail(simpleCriteria);
		}
		return result;
	}

	/**
	 * 获取已配载未扫描
	 */
	@Override
	public List<StowageMonitorDetail> findStowageNoTransit(Integer tenantId, Map<String, Object> simpleCriteria) {
		List<IDynamicEntity> transitDS = new ArrayList<IDynamicEntity>();// 已扫描数据
		List<StowageMonitorDetail> StowageDS = null;// 已配载数据
		List<StowageMonitorDetail> result = new ArrayList<StowageMonitorDetail>();// 保存已配载未扫描数据
		StowageMonitorDetail stowageMonitorDetail = new StowageMonitorDetail();
		if (simpleCriteria != null) {
			simpleCriteria.put("tenantId", tenantId);
			stowageMonitorDetail.setTenantId(tenantId);
			stowageMonitorDetail.setDepatureBranch((String) simpleCriteria.get("depatureBranch"));
			stowageMonitorDetail.setStowageNo(simpleCriteria.get("stowageNo").toString());
			transitDS = sendMonitorDao.stowageTransitDetail(simpleCriteria);
			StowageDS = sendMonitorDao.findStowageDetail(stowageMonitorDetail);
			int stowageCount = StowageDS.size();
			for (int i = 0; i < stowageCount; i++) {
				if (StowageDS.get(i).getWayBillNo() == null) {
					continue;
				}
				boolean flag = true;
				String waybillno = StowageDS.get(i).getWayBillNo();// 已配载单号
				@SuppressWarnings("rawtypes")
				Map tempMap = null;
				for (int j = 0; j < transitDS.size(); j++) {
					tempMap = transitDS.get(j);
					String orderno = tempMap.get("orderNo").toString();// 已扫描单号
					if (waybillno.equals(orderno)) {
						flag = false;
					}
				}
				if (flag) {
					result.add(StowageDS.get(i));// 保存已配置未扫描数据
				}
			}
		}
		return result;
	}

	/**
	 * 已扫描未配载
	 */
	@Override
	public List<IDynamicEntity> findTransitNotStowageDetail(Integer tenantId, Map<String, Object> simpleCriteria) {
		List<IDynamicEntity> transitDS = new ArrayList<IDynamicEntity>();// 已扫描数据
		List<StowageMonitorDetail> StowageDS = null;// 已配载数据
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();// 已扫描未配载
		StowageMonitorDetail stowageMonitorDetail = new StowageMonitorDetail();
		if (simpleCriteria != null) {
			simpleCriteria.put("tenantId", tenantId);
			stowageMonitorDetail.setTenantId(tenantId);
			stowageMonitorDetail.setDepatureBranch((String) simpleCriteria.get("depatureBranch"));
			stowageMonitorDetail.setStowageNo(simpleCriteria.get("stowageNo").toString());
			transitDS = sendMonitorDao.stowageTransitDetail(simpleCriteria);
			StowageDS = sendMonitorDao.findStowageDetail(stowageMonitorDetail);
			@SuppressWarnings("rawtypes")
			Map tempMap = null;
			int transitCount = transitDS.size();
			for (int i = 0; i < transitCount; i++) {
				tempMap = transitDS.get(i);
				if (tempMap.get("orderNo").toString() == null) {
					continue;
				}
				boolean flag = true;
				String orderno = tempMap.get("orderNo").toString();// 已扫描单号
				for (int j = 0; j < StowageDS.size(); j++) {
					String waybillno = StowageDS.get(j).getWayBillNo();// 已配载单号
					if (orderno.equals(waybillno)) {
						flag = false;
					}
				}
				if (flag) {
					IDynamicEntity entity = new DynamicEntity();
					entity.setValue("staffCode", tempMap.get("staffCode").toString());
					entity.setValue("orderNo", tempMap.get("orderNo").toString());
					if (tempMap.get("operateTime") != null) {
						entity.setValue("operateTime", tempMap.get("operateTime").toString());
					}
					entity.setValue("truckNo", tempMap.get("truckNo").toString());
					entity.setValue("scanType", tempMap.get("scanType").toString());
					entity.setValue("branchCode", tempMap.get("branchCode").toString());
					result.add(entity);
				}
			}
		}
		return result;
	}
}

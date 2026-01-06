/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 到货监控
 * 
 * @author Elvis.cai
 */
@Service("arriveMonitorService")
public class ArriveMonitorServiceImpl implements IArriveMonitorService {

	@Autowired
	private ISendMonitorDao MonitorDao;

	/**
	 * 获取到货数据
	 */
	@Override
	public List<StowageMonitorDetail> findStowageMonitor(StowageMonitorDetail stowageMonitor) {

		List<StowageMonitorDetail> results = new ArrayList<StowageMonitorDetail>();
		// 到货网点不变
		String tempbranchcode = stowageMonitor.getTargetBranch();
		List<String> tarBranchList = stowageMonitor.getTargetBranchs();// 目的网点集
		try {
			// 根据到货网点循环查询到货数据
			for (int j = 0; j < tarBranchList.size(); j++) {
				List<StowageMonitorDetail> result = null;
				stowageMonitor.setTargetBranch(tarBranchList.get(j));
				stowageMonitor.setViaBranch("," + tarBranchList.get(j) + ",");
				tempbranchcode = tarBranchList.get(j);
				result = MonitorDao.findArriveMonitor(stowageMonitor);
				if (result == null || result.size() == 0) {
					continue;
				}
				for (int i = 0; i < result.size(); i++) {
					// 到货网点设为查询的到货网点
					if (StringUtils.isNotEmpty(tempbranchcode)) {
						result.get(i).setTargetBranch(tempbranchcode);
					}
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
					if (result.get(i) == null) {
						continue;
					}
					results.add(result.get(i));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return results;
	}

	/**
	 * 已扫描未配载
	 */
	@Override
	public List<IDynamicEntity> findArriveTransitNotStowageDetail(Integer tenantId, Map<String, Object> simpleCriteria) {
		List<IDynamicEntity> transitDS = new ArrayList<IDynamicEntity>();// 已扫描数据
		List<StowageMonitorDetail> StowageDS = null;// 已配载数据
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();// 已扫描未配载
		StowageMonitorDetail stowageMonitorDetail = new StowageMonitorDetail();
		if (simpleCriteria != null) {
			transitDS = findArriveTransitDetail(tenantId, simpleCriteria);
			stowageMonitorDetail.setTenantId(tenantId);
			stowageMonitorDetail.setTargetBranch(simpleCriteria.get("targetBranch").toString());
			stowageMonitorDetail.setViaBranch("," + simpleCriteria.get("targetBranch").toString() + ",");
			stowageMonitorDetail.setStowageNo(simpleCriteria.get("stowageNo").toString());
			StowageDS = MonitorDao.findArriveStowageDetail(stowageMonitorDetail);
			@SuppressWarnings("rawtypes")
			Map tempMap = null;
			for (int i = 0; i < transitDS.size(); i++) {
				tempMap = transitDS.get(i);
				if (tempMap.get("orderNo").toString() == null) {
					transitDS.remove(i);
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

	/**
	 * 已扫描数据
	 */
	@Override
	public List<IDynamicEntity> findArriveTransitDetail(Integer tenantId, Map<String, Object> simpleCriteria) {
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		if (simpleCriteria != null) {
			simpleCriteria.put("tenantId", tenantId);
			simpleCriteria.put("viaBranch", "," + simpleCriteria.get("targetBranch").toString() + ",");
			result = MonitorDao.arriveTransitDetail(simpleCriteria);
		}
		return result;
	}

	/**
	 * 已装载未扫描数据
	 */
	@Override
	public List<StowageMonitorDetail> findArriveStowageNoTransit(Integer tenantId, Map<String, Object> simpleCriteria) {
		List<IDynamicEntity> transitDS = new ArrayList<IDynamicEntity>();// 已扫描数据
		List<StowageMonitorDetail> StowageDS = null;// 已配载数据
		List<StowageMonitorDetail> result = new ArrayList<StowageMonitorDetail>();// 保存已装载未扫描数据
		StowageMonitorDetail stowageMonitorDetail = new StowageMonitorDetail();
		if (simpleCriteria != null) {
			transitDS = findArriveTransitDetail(tenantId, simpleCriteria);
			stowageMonitorDetail.setTenantId(tenantId);
			stowageMonitorDetail.setTargetBranch(simpleCriteria.get("targetBranch").toString());
			stowageMonitorDetail.setViaBranch("," + simpleCriteria.get("targetBranch").toString() + ",");
			stowageMonitorDetail.setStowageNo(simpleCriteria.get("stowageNo").toString());
			StowageDS = MonitorDao.findArriveStowageDetail(stowageMonitorDetail);
			for (int i = 0; i < StowageDS.size(); i++) {
				if (StowageDS.get(i).getWayBillNo() == null) {
					continue;
				}
				String waybillno = StowageDS.get(i).getWayBillNo();// 已配载单号
				@SuppressWarnings("rawtypes")
				Map tempMap = null;
				boolean flag = true;
				for (int j = 0; j < transitDS.size(); j++) {
					tempMap = transitDS.get(j);
					String orderno = tempMap.get("orderNo").toString();// 已扫描单号
					if (waybillno.equals(orderno)) {
						flag = false;
					}
				}
				if (flag) {
					result.add(StowageDS.get(i));
				}
			}
		}
		return result;
	}
}

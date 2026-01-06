/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.vehiclearrive;

import java.util.Date;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 车辆到达service实现
 * 
 * @author Henry.liu
 */
@Service("vehicleArriveService")
public class VehicleArriveServiceImpl implements IVehicleArriveService {

	@Autowired
	private IVehicleArriveDao vehicleArriveDao;

	@Autowired
	private IBranchService branchService;

	@Override
	public void insertVehicleArrive(VehicleArriveDetail vehicleArrive) {
		vehicleArriveDao.insertVehicleArrive(vehicleArrive);
	}

	@Override
	public void updateVehicleArrive(VehicleArriveDetail vehicleArrive) {
		vehicleArriveDao.updateVehicleArrive(vehicleArrive);
	}

	@Override
	public VehicleArriveDetail findById(Integer id, Integer tenantId) {
		return vehicleArriveDao.findById(id, tenantId);
	}

	@Override
	public void confirmVehicleArrive(Integer tenantId, Integer vehicleArriveId, Date arrivalTime, Integer arrivalState, String userName) {
		VehicleArriveDetail vehicleArriveDetail = this.findById(vehicleArriveId, tenantId);
		vehicleArriveDetail.setArrivalTime(arrivalTime);
		vehicleArriveDetail.setArrivalState(arrivalState);
		vehicleArriveDetail.setOperator(userName);
		Date currentTime = new Date();
		vehicleArriveDetail.setOperateTime(currentTime);
		vehicleArriveDao.updateVehicleArrive(vehicleArriveDetail);
	}

	@Override
	public List<VehicleArriveDetail> findVehicleArriveDetail(VehicleArriveDetail arriveDetail) {
		List<VehicleArriveDetail> arriveDetails = vehicleArriveDao.findVehicleArriveDetail(arriveDetail);
		// 根据输入的配载单号顺序排序
		if (arriveDetails != null && arriveDetails.size() > 0) {
			if (arriveDetail.getStowageNos() != null && arriveDetail.getStowageNos().size() > 0) {
				IdentityHashMap<String, VehicleArriveDetail> arriveDetailMap = new IdentityHashMap<String, VehicleArriveDetail>();
				for (VehicleArriveDetail detail : arriveDetails) {
					arriveDetailMap.put(new String(detail.getStowageNo()), detail);
				}

				// 清空List，重新排序后再依次放入
				arriveDetails.clear();

				Iterator<String> iterator = null;
				for (String stowageNo : arriveDetail.getStowageNos()) {
					iterator = arriveDetailMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (stowageNo.equals(key)) {
							arriveDetails.add(arriveDetailMap.get(key));
						}
					}
				}
			}
		}
		return arriveDetails;
	}

	@Override
	public DynamicExchangeEntity findForecastVehicelArrival(Map<String, Object> params) {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		List<IDynamicEntity> result = vehicleArriveDao.findForecastVehicelArrival(params);
		entity.setMain(result);
		return entity;
	}

	@Override
	public DynamicExchangeEntity findWayBillGoods(Map<String, Object> params) {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();
		List<IDynamicEntity> result = vehicleArriveDao.findWayBillGoods(params);
		entity.setMain(result);
		return entity;
	}

	@Override
	public void deleteByStowageNo(Integer tenantId, String stowageNo) {
		vehicleArriveDao.deleteByStowageNo(tenantId, stowageNo);
	}

	@Override
	public boolean validateArriveByStowageNo(Integer tenantId, String stowageNo) {
		int count = vehicleArriveDao.validateArriveByStowageNo(tenantId, stowageNo);
		if (count > 0) { // 说明做过车辆到达
			return true;
		}
		return false;
	}

}

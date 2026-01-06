/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.arrive.vehiclearrive;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 车辆到达控制器
 *
 * @author Henry.liu
 */
@RestController
@RequestMapping("/vehiclearrive")
public class VehicleArriveController {

	private static Logger log = LoggerFactory.getLogger(VehicleArriveController.class);

	@Autowired
	private IVehicleArriveService vehicleArriveService;

	/**
	 * 车辆到达状态 1.已到达 0 未到达
	 */
	public static final Integer VEHICLE_ARRIVE_STATUS = 1;

	/**
	 * 车辆到达，查询车辆配载信息 (update by jerry.chen 2015/3/18)
	 *
	 * @param entities - VehicleArriveDetail静态实体类
	 * @param request - HttpServletRequest请求对象
	 * 
	 * @return VehicleArriveDetail静态实体
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<VehicleArriveDetail> queryStowage(@RequestBody StaticExchangeEntity<VehicleArriveDetail> entities) {

		if (log.isInfoEnabled()) {
			log.info("查询车辆配载信息");
		}

		Map<String, Object> criteria = entities.getSimpleCriteria();
		if (entities == null || criteria == null) {
			throw new CLException("t0002");// 参数错误
		}
		// @@check sessionUser的定义和使用要挨着 - Tony
		VehicleArriveDetail vehicleArriveDetail = new VehicleArriveDetail();

		String stowageNos = (String) criteria.get("stowageNo");
		String vehicleNo = (String) criteria.get("vehicleNo");
		String arrivalState = (String) criteria.get("arrivalState");
		@SuppressWarnings("unchecked")
		List<String> timeList = (List<String>) criteria.get("timeQuery");
		String timeQueryType = (String) criteria.get("timeQueryType");

		if (log.isInfoEnabled()) {
			log.info("查询车辆配载信息参数: stowageNos = " + stowageNos + " vehicleNo = " + vehicleNo + " arrivalState = " + arrivalState + " timeList = "
					+ timeList + " timeQueryType = " + timeQueryType);
		}

		if (StringUtils.isNotBlank(stowageNos)) {
			String stowageNosArr[] = stowageNos.split("\n");
			List<String> conditionStowageNos = new ArrayList<String>();
			for (String stowageNo : stowageNosArr) {
				if (!conditionStowageNos.contains(stowageNo)) {
					conditionStowageNos.add(stowageNo);
				}
			}
			vehicleArriveDetail.setStowageNos(conditionStowageNos);
		} else {
			vehicleArriveDetail.setVehicleNo(vehicleNo);
			vehicleArriveDetail.setTimeType(timeQueryType);
			// arrivalState : null:全部 ,0: 未到达, 1: 已到达
			if (StringUtils.isNotBlank(arrivalState)) {
				vehicleArriveDetail.setArrivalState(Integer.valueOf(arrivalState));
			}
			if (timeList != null && timeList.size() > 1) {
				vehicleArriveDetail.setEtdStart(DateUtil.parseISODate(timeList.get(0)));
				vehicleArriveDetail.setEtdEnd(DateUtil.parseISODate(timeList.get(1)));
			}
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		vehicleArriveDetail.setTenantId(userSession.getTenantId());
		vehicleArriveDetail.setBranchCode(userSession.getBranchCode());

		List<VehicleArriveDetail> vehicleArriveDetails = vehicleArriveService.findVehicleArriveDetail(vehicleArriveDetail);
		entities.setMain(vehicleArriveDetails);
		return entities;
	}

	/**
	 * 车辆到达状态确认(update by jerry.chen 2015/3/18)
	 *
	 * @param entities - VehicleArriveDetail静态实体类
	 * @param request - HttpServletRequest请求对象
	 *
	 * @return VehicleArriveDetail静态实体
	 */
	@RequestMapping(value = "/confirm", method = RequestMethod.POST)
	public StaticExchangeEntity<VehicleArriveDetail> confirmVehicleArrive(@RequestBody StaticExchangeEntity<VehicleArriveDetail> entities) {

		if (log.isInfoEnabled()) {
			log.info("车辆到达状态确认");
		}

		if (entities == null || entities.getMain() == null || entities.getMain().size() == 0) {
			throw new CLException("t0002");// 参数错误
		}

		VehicleArriveDetail vehicleArrive = entities.getMain().get(0);
		Integer vehicleArriveId = vehicleArrive.getVehicleArrivalId();

		if (vehicleArriveId == null) {
			throw new CLException("t3011");// 无此车辆信息!
		}

		Date arrivalTime = vehicleArrive.getArrivalTime();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		vehicleArriveService.confirmVehicleArrive(tenantId, vehicleArriveId, arrivalTime, VEHICLE_ARRIVE_STATUS, userSession.getUserName());
		vehicleArrive.setArrivalState(VEHICLE_ARRIVE_STATUS);// 将修改状态返回到客户端

		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		entities.setExtraInfo(success);
		return entities;
	}

}

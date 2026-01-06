/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.goodstrack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 货物信息跟踪service实现类
 * 
 * @author wolf.lang
 */
@Service("goodsTrackService")
public class GoodsTrackServiceImpl implements IGoodsTrackService {

	@Autowired
	private IGoodsTrackDao goodsTrackDao;

	@Override
	public List<IDynamicEntity> findGoodsTrack(String vehicleNo, Date startTrackTime, Date endTrackTime, Integer tenantId) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("vehicleNo", vehicleNo);
		params.put("startTrackTime", startTrackTime);
		params.put("endTrackTime", endTrackTime);
		params.put("tenantId", tenantId);
		return goodsTrackDao.findGoodsTrack(params);
	}

	@Override
	public boolean updateGoodsTrack(List<? extends IDynamicEntity> tableDataList) {
		try {
			if (tableDataList != null && tableDataList.size() > 0) {
				for (int i = 0, len = tableDataList.size(); i < len; i++) {
					goodsTrackDao.updateGoodsTrack(tableDataList.get(i));
				}
			}
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	@Override
	public List<String> findVehicleno(Integer tenantId, String branchCode) {
		return goodsTrackDao.findVehicleno(tenantId, branchCode);
	}

	@Override
	public List<IDynamicEntity> findCurrentState(Integer tenantId, String[] wayBillNosArr) {
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		DynamicEntity entity = null;
		if (wayBillNosArr != null) {
			for (int i = 0, len = wayBillNosArr.length; i < len; i++) {
				entity = new DynamicEntity();
				String waybillno = wayBillNosArr[i];

				Date endDate = null; // 进行货物跟踪查询的时候作为条件

				// 查看签收表，如果其中有记录就将记录放入entity,然后跳过后面的查询
				List<Map<String, Object>> signedState = goodsTrackDao.findSignedState(tenantId, waybillno);
				if (CollectionUtils.isNotEmpty(signedState)) {
					Map<String, Object> map = signedState.get(0);// 一个waybillno只可能有一条记录，所以get(0)
					String signedpeople = (String) map.get("signedpeople");
					Object signdate = map.get("signdate");
					if (signdate != null) {
						endDate = DateUtil.parseISODate(signdate.toString());
					}
					entity.setValue("waybillno", map.get("waybillno"));
					entity.setValue("currenttime", endDate);
					entity.setValue("currentstate", "快件已签收，签收人<font color='blue'>" + signedpeople + " </font>");

					result.add(entity);
					continue;
				}

				// 查询送货表(派件)
				List<Map<String, Object>> deliveryState = goodsTrackDao.findDeliveryState(tenantId, waybillno);
				if (CollectionUtils.isNotEmpty(deliveryState)) {
					Map<String, Object> map = deliveryState.get(0);
					Object deliverytime = map.get("deliverytime");
					if (deliverytime != null) {
						endDate = DateUtil.parseISODate(deliverytime.toString());
					}
					String driver = (String) map.get("driver");
					String drivertel = (String) map.get("drivertel");

					entity.setValue("waybillno", map.get("waybillno"));
					entity.setValue("currenttime", endDate);
					entity.setValue("currentstate", "正在派件 ，派件人<font color='blue'>" + driver + "</font>，联系电话" + drivertel);

					result.add(entity);
					continue;
				}

				// 查看货物到达表，看货物是否已经到达
				List<Map<String, Object>> goodsArrivalState = goodsTrackDao.findGoodsArrivalState(tenantId, waybillno);
				if (CollectionUtils.isNotEmpty(goodsArrivalState)) { // 有记录，就取第一个记录。因为sql是按降序排列的，所以第一个就是最新的记录
					Map<String, Object> map = goodsArrivalState.get(0);
					String branchName = (String) map.get("branchname");
					Object operatetime = map.get("operatetime");
					if (operatetime != null) {
						endDate = DateUtil.parseISODate(operatetime.toString());
					}
					entity.setValue("waybillno", map.get("waybillno"));
					entity.setValue("currenttime", endDate);
					entity.setValue("currentstate", "快件已到达  <font color='blue'>" + branchName + "</font>");

					result.add(entity);
					continue;
				}

				Date startDate = null;
				// 查询配载信息
				List<Map<String, Object>> stowageInfo = goodsTrackDao.findStowageInfo(tenantId, waybillno);
				if (CollectionUtils.isNotEmpty(stowageInfo)) {
					Map<String, Object> map = stowageInfo.get(0); // 取第一个生成的配载信息
					// 先查询货物跟踪的信息
					String vehicleno = (String) map.get("vehicleno");
					Object etd = map.get("etd");
					if (etd != null) {
						startDate = DateUtil.parseISODate(etd.toString());
					}
					Map<String, Object> params = new HashMap<String, Object>();
					params.put("vehicleNo", vehicleno);
					params.put("startTrackTime", startDate);
					params.put("endTrackTime", endDate);
					params.put("tenantId", tenantId);
					List<IDynamicEntity> goodsTrack = goodsTrackDao.findGoodsTrack(params);
					if (CollectionUtils.isNotEmpty(goodsTrack)) {
						// IDynamicEntity goodsTrackEntity = goodsTrack.get(0);
						Map<String, Object> goodsTrackEntity = goodsTrack.get(0);
						entity.setValue("waybillno", map.get("waybillno"));
						Object tracktime = goodsTrackEntity.get("tracktime");
						if (tracktime != null) {
							entity.setValue("currenttime", DateUtil.parseISODate(tracktime.toString()));
						}
						entity.setValue("currentstate", "快件在途中，当前位置为 <font color='blue'>" + goodsTrackEntity.get("location").toString() + "</font>");

						result.add(entity);
						continue;
					}

					// 如果以上情况都不成立，就说明货物还没被运输
					String targetbranchname = (String) map.get("targetbranchname");

					String msg = "快件离开 <font color='blue'>" + map.get("branchname").toString() + "</font>	下一站 <font color='blue'>" + targetbranchname
							+ "</font>";
					entity.setValue("waybillno", map.get("waybillno"));
					entity.setValue("currenttime", startDate);// 发车时间
					entity.setValue("currentstate", msg);
					result.add(entity);
				}
			}
		}
		return result;
	}

	@Override
	public List<IDynamicEntity> findStateDetail(Integer tenantId, String waybillno) {
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		DynamicEntity entity = null;
		Date endDate = null; // 进行货物跟踪查询的时候作为条件

		// 查看签收表，如果其中有记录就将记录放入entity
		List<Map<String, Object>> signedState = goodsTrackDao.findSignedState(tenantId, waybillno);
		if (CollectionUtils.isNotEmpty(signedState)) {
			entity = new DynamicEntity();
			Map<String, Object> map = signedState.get(0);// 一个waybillno只可能有一条记录，所以get(0)
			String signedpeople = (String) map.get("signedpeople");
			Object signdate = map.get("signdate");
			if (signdate != null) {
				endDate = DateUtil.parseISODate(signdate.toString());
			}
			entity.setValue("time", endDate);
			entity.setValue("waybillnostate", "快件已签收，签收人<font color='blue'>" + signedpeople + " </font>");

			result.add(entity);
		}

		// 查询送货表(派件)
		List<Map<String, Object>> deliveryState = goodsTrackDao.findDeliveryState(tenantId, waybillno);
		if (CollectionUtils.isNotEmpty(deliveryState)) {
			entity = new DynamicEntity();
			Map<String, Object> map = deliveryState.get(0);
			Object deliverytime = map.get("deliverytime");
			if (deliverytime != null) {
				endDate = DateUtil.parseISODate(deliverytime.toString());
			}
			String driver = (String) map.get("driver");
			String drivertel = (String) map.get("drivertel");

			entity.setValue("time", endDate);
			entity.setValue("waybillnostate", "正在派件 ，派件人<font color='blue'>" + driver + "</font>，联系电话<font color='blue'>" + drivertel + "</font>");

			result.add(entity);
		}

		// 查看货物到达表，得到货物达到的记录信息
		List<Map<String, Object>> goodsArrivalState = goodsTrackDao.findGoodsArrivalState(tenantId, waybillno);
		if (CollectionUtils.isNotEmpty(goodsArrivalState)) {
			for (int i = 0, len = goodsArrivalState.size(); i < len; i++) {
				entity = new DynamicEntity();
				Map<String, Object> map = goodsArrivalState.get(i);
				String branchName = (String) map.get("branchname");
				Object operatetime = map.get("operatetime");
				if (operatetime != null) {
					endDate = DateUtil.parseISODate(operatetime.toString());
				}
				entity.setValue("time", endDate);
				entity.setValue("waybillnostate", "快件已到达 <font color='blue'>" + branchName + "</font>");

				result.add(entity);
			}
		}

		Date startDate = null;
		// 查询配载信息
		List<Map<String, Object>> stowageInfo = goodsTrackDao.findStowageInfo(tenantId, waybillno);
		if (CollectionUtils.isNotEmpty(stowageInfo)) {
			for (int i = 0, len = stowageInfo.size(); i < len; i++) {
				Map<String, Object> map = stowageInfo.get(i); // 取第一个生成的配载信息

				// 先查询货物跟踪的信息
				String vehicleno = (String) map.get("vehicleno");
				Object etd = map.get("etd");
				if (etd != null) {
					startDate = DateUtil.parseISODate(etd.toString());
				}
				Map<String, Object> params = new HashMap<String, Object>();
				params.put("vehicleNo", vehicleno);
				params.put("startTrackTime", startDate);
				params.put("endTrackTime", endDate);
				params.put("tenantId", tenantId);
				List<IDynamicEntity> goodsTrack = goodsTrackDao.findGoodsTrack(params);
				if (CollectionUtils.isNotEmpty(goodsTrack)) {
					for (int j = 0, len1 = goodsTrack.size(); j < len1; j++) {
						entity = new DynamicEntity();
						Map<String, Object> goodsTrackEntity = goodsTrack.get(j);

						Object tracktime = goodsTrackEntity.get("tracktime");
						if (tracktime != null) {
							entity.setValue("time", DateUtil.parseISODate(tracktime.toString()));
						}
						entity.setValue("waybillnostate", "快件在途中，当前位置为 <font color='blue'>" + goodsTrackEntity.get("location").toString() + "</font>");

						result.add(entity);
					}
				}
				// 配载单的信息
				entity = new DynamicEntity();
				String targetbranchname = (String) map.get("targetbranchname");

				String msg = "快件离开 <font color='blue'>" + map.get("branchname").toString() + "</font>	下一站 <font color='blue'>" + targetbranchname
						+ "</font>";

				entity.setValue("time", startDate);// 发车时间
				entity.setValue("waybillnostate", msg);
				result.add(entity);
			}
		}

		Collections.sort(result, new TrackTimeComparator());
		return result;
	}

	@Override
	public List<IDynamicEntity> findvehicleNo(int arrivalState, String branchCode, Integer tenantId) {
		List<IDynamicEntity> entityList = goodsTrackDao.findvehicleno(arrivalState, branchCode, tenantId);
		return entityList;
	}
}

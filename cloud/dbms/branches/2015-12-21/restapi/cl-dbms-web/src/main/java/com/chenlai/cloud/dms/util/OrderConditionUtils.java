/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.chenlai.cloud.dms.analyzer.util.AreaHelper;
import com.chenlai.cloud.dms.order.entity.OrderCondition;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 订单查询条件处理工具类
 * 
 * @author swing.luo
 */
public class OrderConditionUtils {

	/**
	 * 
	 * 将前台传入才查询条件转换为OrderCondition对象
	 *
	 * @param criteriaMap
	 * @return
	 */
	@SuppressWarnings({ "unchecked" })
	public static OrderCondition converToCondition(Map<String, Object> criteriaMap) {
		OrderCondition orderParam = new OrderCondition();
		// 是否货款查询标识
		Integer collectQuery = (Integer) criteriaMap.get("collectQuery");
		if (collectQuery != null && collectQuery.equals(1)) {
			orderParam.setCollectQuery(true);
		}
		// 订单编号优先级最高
		String orderNos = (String) criteriaMap.get("orderNos");
		if (StringUtils.isNotBlank(orderNos)) {
			orderParam.setOrderNos(orderNos);
			List<String> orderNoList = new ArrayList<String>();
			String arrays[] = orderNos.split("\n");
			for (String orderNo : arrays) {
				orderNo = orderNo.trim();
				// 判断编号是否为空 或者List集合中是否存再重复
				if (orderNo.isEmpty() || orderNoList.contains(orderNo)) {
					continue;
				}
				orderNoList.add(orderNo);
			}
			orderParam.setOrderNoList(orderNoList);
		} else {
			orderParam.setSenderCustomerId((Integer) criteriaMap.get("senderCustomerId"));
			orderParam.setSortingBranch((String) criteriaMap.get("sortingBranch"));
			orderParam.setTimeType((Integer) criteriaMap.get("timeType"));
			// 省市区处理
			String province = (String) criteriaMap.get("province");
			String city = (String) criteriaMap.get("city");
			String district = (String) criteriaMap.get("district");
			if (StringUtils.isNotBlank(province)) {
				orderParam.setProvince(AreaHelper.removProvinceWord(province));
			}
			if (StringUtils.isNotBlank(city)) {
				orderParam.setCity(AreaHelper.removCityWord(city));
			}
			if (StringUtils.isNotBlank(district)) {
				orderParam.setDistrict(AreaHelper.removCityWord(district));
			}
			// 状态字段处理
			String state = (String) criteriaMap.get("state");
			if (StringUtils.isNotBlank(state)) {
				// 删除状态前面的0
				state = StringUtils.removeStart(state, NumberUtils.INTEGER_ZERO.toString());
				orderParam.setState(NumberUtils.toInt(state));
			}
			// 时间处理
			Object queryTimeParam = criteriaMap.get("queryTimes");
			if (queryTimeParam != null) {
				List<String> queryTimes = (List<String>) queryTimeParam;
				String startTime = queryTimes.get(0);
				orderParam.setStartTime(DateUtil.parseISODate(startTime));
				if (queryTimes.size() > 1) {
					String endTime = queryTimes.get(1);
					orderParam.setEndTime(DateUtil.parseISODate(endTime));
				}
			}
			Integer settlementState = (Integer) criteriaMap.get("settlementState");
			if (settlementState != null) {
				orderParam.setSettlementState(settlementState);
			}

			// 客户货款结算
			orderParam.setReceiverDestination((String) criteriaMap.get("receiverDestination"));
			orderParam.setDispatchBranch((String) criteriaMap.get("dispatchBranch"));
			orderParam.setSignState((Integer) criteriaMap.get("signState"));
			orderParam.setCollectState((Integer) criteriaMap.get("collectState"));

			// 货款参数
			Object paymentGoodsParam = criteriaMap.get("paymentGoods");
			if (paymentGoodsParam != null) {
				List<String> paymentGoodsList = (List<String>) paymentGoodsParam;
				Double paymentGoodsMin = Double.valueOf((String.valueOf(paymentGoodsList.get(0))));
				orderParam.setPaymentGoodsMin(paymentGoodsMin);
				if (paymentGoodsList.size() > 1) {
					Double paymentGoodsMax = Double.valueOf((String.valueOf(paymentGoodsList.get(1))));
					orderParam.setPaymentGoodsMax(paymentGoodsMax);
				}
			}
		}
		return orderParam;
	}
}

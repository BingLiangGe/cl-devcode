/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 
 * 签收监控 实现
 * 
 * @author wolf.lang
 */
@Service("signMonitorService")
public class SignMonitorServiceImpl implements ISignMonitorService {

	@Autowired
	private ISignMonitorDao signMonitorDao;

	@Override
	public List<IDynamicEntity> findSignInfo(Map<String, Object> simpleCriteria) {
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();

		if (simpleCriteria.containsKey("senderTime")) { // 寄件监控
			List<Map<String, Object>> signedInfo = signMonitorDao.findSignedInfo(simpleCriteria);
			List<Map<String, Object>> unSignInfo = signMonitorDao.findUnSignInfo(simpleCriteria);

			Map<String, List<String>> signedGroupByBranch = new HashMap<String, List<String>>(); // 将签收数据按寄件网点分组
			if (CollectionUtils.isEmpty(signedInfo)) {
				signedInfo = new ArrayList<Map<String, Object>>();
			}
			if (CollectionUtils.isEmpty(unSignInfo)) {
				unSignInfo = new ArrayList<Map<String, Object>>();
			}

			// 把签收数据按照寄件网点分组
			for (int i = 0, len = signedInfo.size(); i < len; i++) {
				Map<String, Object> map = signedInfo.get(i);
				String wayBillNo = (String) map.get("wayBillNo");
				String senderBranch = (String) map.get("senderBranch");
				if (signedGroupByBranch.containsKey(senderBranch)) {
					signedGroupByBranch.get(senderBranch).add(wayBillNo);
				} else {
					List<String> temp = new ArrayList<String>();
					temp.add(wayBillNo);
					signedGroupByBranch.put(senderBranch, temp);
				}
			}

			Map<String, List<String>> unSignedGroupByBranch = new HashMap<String, List<String>>(); // 将未签收数据按寄件网点分组
			// 把未签收数据按照寄件网点分组
			for (int i = 0, len = unSignInfo.size(); i < len; i++) {
				Map<String, Object> map = unSignInfo.get(i);
				String wayBillNo = (String) map.get("wayBillNo");
				String senderBranch = (String) map.get("senderBranch");
				if (unSignedGroupByBranch.containsKey(senderBranch)) {
					unSignedGroupByBranch.get(senderBranch).add(wayBillNo);
				} else {
					List<String> temp = new ArrayList<String>();
					temp.add(wayBillNo);
					unSignedGroupByBranch.put(senderBranch, temp);
				}
			}

			// 按照网点组装记录
			DynamicEntity entity = null;
			Set<String> signedKeySet = signedGroupByBranch.keySet();
			Set<String> unSignedKeySet = unSignedGroupByBranch.keySet();

			Set<String> keySet = new HashSet<String>();
			keySet.addAll(signedKeySet);
			keySet.addAll(unSignedKeySet);
			for (String branchCode : keySet) {
				entity = new DynamicEntity();
				entity.setValue("senderBranch", branchCode);

				// 处理已签收
				List<String> signedWaybillNo = new ArrayList<String>();
				int signed = 0;
				if (signedGroupByBranch.containsKey(branchCode)) {
					signedWaybillNo = signedGroupByBranch.get(branchCode); // 已签收的运单号List
					signed = signedWaybillNo.size(); // 已签收的运单数
				}
				entity.setValue("signed", signed);
				entity.setValue("signedWaybillNo", signedWaybillNo);

				// 处理未签收
				List<String> unSignedWaybillNo = new ArrayList<String>();
				int unsigned = 0;
				if (unSignedGroupByBranch.containsKey(branchCode)) {
					unSignedWaybillNo = unSignedGroupByBranch.get(branchCode); // 未签收的运单号List
					unsigned = unSignedWaybillNo.size(); // 未签收的运单数
				}
				entity.setValue("unsigned", unsigned);
				entity.setValue("unSignedWaybillNo", unSignedWaybillNo);

				// 处理总发件数
				List<String> senderTotalWaybillNo = new ArrayList<String>();
				senderTotalWaybillNo.addAll(signedWaybillNo);
				senderTotalWaybillNo.addAll(unSignedWaybillNo);
				int senderTotal = signed + unsigned;
				entity.setValue("senderTotal", senderTotal); // 寄件数
				entity.setValue("senderTotalWaybillNo", senderTotalWaybillNo); // 总运单数

				// 计算签收率、未签收率
				Double signedRate = Double.valueOf(new BigDecimal(signed).divide(new BigDecimal(senderTotal), 4, BigDecimal.ROUND_HALF_DOWN)
						.toString());
				Double unsignedRate = 1 - signedRate;
				DecimalFormat df = new DecimalFormat("####.##");
				entity.setValue("signedRate", df.format(signedRate * 100) + "%");
				entity.setValue("unsignedRate", df.format(unsignedRate * 100) + "%");

				result.add(entity);
			}
		} else if (simpleCriteria.containsKey("arrivedTime")) { // 派件监控
			List<Map<String, Object>> deliverInfo = signMonitorDao.findDeliverInfo(simpleCriteria);
			List<Map<String, Object>> unDeliverInfo = signMonitorDao.findUnDeliverInfo(simpleCriteria);

			Map<String, List<String>> signedGroupByBranch = new HashMap<String, List<String>>(); // 将签收数据按派件网点分组
			if (CollectionUtils.isEmpty(deliverInfo)) {
				deliverInfo = new ArrayList<Map<String, Object>>();
			}
			if (CollectionUtils.isEmpty(unDeliverInfo)) {
				unDeliverInfo = new ArrayList<Map<String, Object>>();
			}

			// 把签收数据按照派件网点分组
			for (int i = 0, len = deliverInfo.size(); i < len; i++) {
				Map<String, Object> map = deliverInfo.get(i);
				String wayBillNo = (String) map.get("wayBillNo");
				String deliverBranch = (String) map.get("deliverBranch");
				if (signedGroupByBranch.containsKey(deliverBranch)) {
					signedGroupByBranch.get(deliverBranch).add(wayBillNo);
				} else {
					List<String> temp = new ArrayList<String>();
					temp.add(wayBillNo);
					signedGroupByBranch.put(deliverBranch, temp);
				}
			}

			Map<String, List<String>> unSignedGroupByBranch = new HashMap<String, List<String>>(); // 将未签收数据按寄件网点分组
			// 把未签收数据按照派件网点分组
			for (int i = 0, len = unDeliverInfo.size(); i < len; i++) {
				Map<String, Object> map = unDeliverInfo.get(i);
				String wayBillNo = (String) map.get("wayBillNo");
				String deliverBranch = (String) map.get("deliverBranch");
				if (unSignedGroupByBranch.containsKey(deliverBranch)) {
					unSignedGroupByBranch.get(deliverBranch).add(wayBillNo);
				} else {
					List<String> temp = new ArrayList<String>();
					temp.add(wayBillNo);
					unSignedGroupByBranch.put(deliverBranch, temp);
				}
			}

			// 按照网点组装记录
			DynamicEntity entity = null;
			Set<String> signedKeySet = signedGroupByBranch.keySet();
			Set<String> unSignedKeySet = unSignedGroupByBranch.keySet();

			Set<String> keySet = new HashSet<String>();
			keySet.addAll(signedKeySet);
			keySet.addAll(unSignedKeySet);
			for (String branchCode : keySet) {
				entity = new DynamicEntity();
				entity.setValue("deliverBranch", branchCode);

				// 处理已签收
				List<String> signedWaybillNo = new ArrayList<String>();
				int signed = 0;
				if (signedGroupByBranch.containsKey(branchCode)) {
					signedWaybillNo = signedGroupByBranch.get(branchCode); // 已签收的运单号List
					signed = signedWaybillNo.size(); // 已签收的运单数
				}
				entity.setValue("signed", signed);
				entity.setValue("signedWaybillNo", signedWaybillNo);

				// 处理未签收
				List<String> unSignedWaybillNo = new ArrayList<String>();
				int unsigned = 0;
				if (unSignedGroupByBranch.containsKey(branchCode)) {
					unSignedWaybillNo = unSignedGroupByBranch.get(branchCode); // 未签收的运单号List
					unsigned = unSignedWaybillNo.size(); // 未签收的运单数
				}
				entity.setValue("unsigned", unsigned);
				entity.setValue("unSignedWaybillNo", unSignedWaybillNo);

				// 处理总发件数
				List<String> senderTotalWaybillNo = new ArrayList<String>();
				senderTotalWaybillNo.addAll(signedWaybillNo);
				senderTotalWaybillNo.addAll(unSignedWaybillNo);
				int senderTotal = signed + unsigned;
				entity.setValue("arrivedTotal", senderTotal); // 到货总数
				entity.setValue("arrivedTotalWaybillNo", senderTotalWaybillNo); // 到货总运单数

				// 计算签收率、未签收率
				Double signedRate = Double.valueOf(new BigDecimal(signed).divide(new BigDecimal(senderTotal), 4, BigDecimal.ROUND_HALF_DOWN)
						.toString());
				Double unsignedRate = 1 - signedRate;
				DecimalFormat df = new DecimalFormat("####.##");
				entity.setValue("signedRate", df.format(signedRate * 100) + "%");
				entity.setValue("unsignedRate", df.format(unsignedRate * 100) + "%");

				result.add(entity);
			}
		}
		return result;
	}

	@Override
	public List<IDynamicEntity> findWaybillInfo(Map<String, Object> simpleCriteria) {
		return signMonitorDao.findWaybillInfo(simpleCriteria);
	}

}

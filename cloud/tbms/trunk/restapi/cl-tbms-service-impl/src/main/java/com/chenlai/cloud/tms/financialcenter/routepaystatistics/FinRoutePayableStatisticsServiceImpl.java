/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.routepaystatistics;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.entity.ViewBizFieldMeta;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 干线费统计的业务实现类
 * 
 * @author arvin.yang
 */
@Service("finRoutePayableStatisticsService")
public class FinRoutePayableStatisticsServiceImpl implements IFinRoutePayableStatisticsService {

	@Autowired
	private IFinRoutePayableStatisticsDao finRoutePayableStatisticsDao;

	@Autowired
	private IFinRoutePayableStatisticsDetailDao finRoutePayableStatisticsDetailDao;

	@Override
	public Map<String, Object> findFinRoutePayableStatistics(Map<String, Object> params) {
		// 将jslet需要的数据模板，以及数据集合封装成map返回。
		Map<String, Object> resultsMap = new HashMap<String, Object>();

		// 调用dao层，获取干线费统计的原始数据
		List<FinRoutePayableStatistics> finRoutePayableStatisticsDbList = finRoutePayableStatisticsDao.findFinRoutePayableStatistics(params);

		// 将干线费原始数据进行重组和封装，将之改变为页面展示需要的数据格式。
		Map<String, DynamicEntity> map = new HashMap<String, DynamicEntity>();

		// 页面jslet的数据表格模板是动态生成的，后台根据原始数据动态生成数据模板，比如费用有很多种，比如：运费，手续费，车费等等。
		Map<String, ViewBizFieldMeta> fieldsMap = new HashMap<String, ViewBizFieldMeta>();
		// Double feeSum = 0D; // 记录求和数据
		BigDecimal feeSum = new BigDecimal(Double.toString(0D));
		for (FinRoutePayableStatistics finRoutePayableStatistics : finRoutePayableStatisticsDbList) {

			String createTime = finRoutePayableStatistics.getCreateTime();
			Integer feeId = finRoutePayableStatistics.getFeeId() == null ? -100 : finRoutePayableStatistics.getFeeId();
			String feeName = finRoutePayableStatistics.getFeeName();
			// Integer tenantId = finRoutePayableStatistics.getTenantId();
			Double total = finRoutePayableStatistics.getTotal() == null ? 0D : finRoutePayableStatistics.getTotal();

			// 封装数据
			DynamicEntity entity = map.get(createTime);
			if (entity == null) {
				entity = new DynamicEntity();
			}
			entity.put("createTime", createTime);
			// entity.put("tenantId", tenantId);
			entity.put("feeId_" + feeId, total);
			if (entity.get("feeSum") != null) {
				feeSum = new BigDecimal(entity.get("feeSum").toString());
			}
			feeSum = feeSum.add(new BigDecimal(total));
			entity.setValue("feeSum", feeSum.setScale(2, RoundingMode.HALF_UP));
			map.put(createTime, entity);
			feeSum = new BigDecimal(Double.toString(0D));

			// ===========================
			if (fieldsMap.get("createTime") == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("createTime");
				viewBizFieldMeta.setLabel("统计日期");
				viewBizFieldMeta.setType("S");
				viewBizFieldMeta.setVisible(true);
				viewBizFieldMeta.setDisplayOrder(1);
				viewBizFieldMeta.setDisabled(true);
				fieldsMap.put("createTime", viewBizFieldMeta);
			}
			if (fieldsMap.get("feeId_" + feeId) == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("feeId_" + feeId);
				viewBizFieldMeta.setLabel(feeName);
				viewBizFieldMeta.setType("N");
				if (feeId == -100) {
					viewBizFieldMeta.setVisible(false);
				} else {
					viewBizFieldMeta.setVisible(true);
				}
				viewBizFieldMeta.setDisplayOrder(2);
				viewBizFieldMeta.setDisabled(true);
				viewBizFieldMeta.setAggraded(true);
				viewBizFieldMeta.setScale(2);
				fieldsMap.put("feeId_" + feeId, viewBizFieldMeta);
			}
			if (fieldsMap.get("feeSum") == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("feeSum");
				viewBizFieldMeta.setLabel("支出金额合计(元)");
				viewBizFieldMeta.setType("N");
				viewBizFieldMeta.setVisible(true);
				viewBizFieldMeta.setDisplayOrder(111);
				viewBizFieldMeta.setDisabled(true);
				viewBizFieldMeta.setAggraded(true);
				viewBizFieldMeta.setScale(2);
				fieldsMap.put("feeSum", viewBizFieldMeta);
			}
			// ===========================
		}
		// 将map格式的数据转变为list格式的数据。
		List<DynamicEntity> returnList = new ArrayList<DynamicEntity>();
		Iterator<String> it = map.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next().toString();
			returnList.add(map.get(key));
		}
		resultsMap.put("returnList", returnList);// 展示的数据集合
		resultsMap.put("fieldsMap", fieldsMap); // 表格模板
		return resultsMap;
	}

	@Override
	public Map<String, Object> findFinRoutePayableStatisticsDetail(Map<String, Object> params) {
		// 将jslet需要的数据模板，以及数据集合封装成map返回。
		Map<String, Object> resultsMap = new HashMap<String, Object>();

		// 页面jslet的数据表格模板是动态生成的，后台根据原始数据动态生成数据模板，比如费用有很多种，比如：运费，手续费，车费等等。
		Map<String, Object> fieldsMap = new HashMap<String, Object>();
		// 将干线费原始数据进行重组和封装，将之改变为页面展示需要的数据格式。
		Map<String, DynamicEntity> map = new HashMap<String, DynamicEntity>();

		// 调用dao层，获取干线费统计的原始数据
		List<FinRoutePayableStatisticsDetail> finRoutePayableStatisticsDetailDbList = finRoutePayableStatisticsDetailDao
				.findFinRoutePayableStatisticsDetail(params);
		Double feeSum = 0D; // 记录求和数据
		for (FinRoutePayableStatisticsDetail finRoutePayableStatisticsDetail : finRoutePayableStatisticsDetailDbList) {

			String stowageNo = finRoutePayableStatisticsDetail.getStowageNo();
			Double amount = finRoutePayableStatisticsDetail.getAmount() == null ? 0D : finRoutePayableStatisticsDetail.getAmount();
			Integer feeId = finRoutePayableStatisticsDetail.getFeeId() == null ? -100 : finRoutePayableStatisticsDetail.getFeeId();
			String feeName = finRoutePayableStatisticsDetail.getFeeName();
			String createTime = finRoutePayableStatisticsDetail.getCreateTime();
			String branchCode = finRoutePayableStatisticsDetail.getBranchCode();
			String viaBranch = finRoutePayableStatisticsDetail.getViaBranch();
			String targetBranch = finRoutePayableStatisticsDetail.getTargetBranch();

			DynamicEntity entity = map.get(stowageNo);
			if (entity == null) {
				entity = new DynamicEntity();
			}

			entity.put("stowageNo", stowageNo);
			entity.put("branchCode", branchCode);
			entity.put("createTime", createTime);
			entity.put("viaBranch", viaBranch);
			entity.put("targetBranch", targetBranch);

			entity.put("feeId_" + feeId, amount);
			if (entity.get("feeSum") != null) {
				feeSum = (Double) entity.get("feeSum");
			}
			feeSum = feeSum + amount;
			entity.setValue("feeSum", new BigDecimal(feeSum).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
			map.put(stowageNo, entity);
			feeSum = 0D;

			// ===========================
			if (fieldsMap.get("stowageNo") == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("stowageNo");
				viewBizFieldMeta.setLabel("配载单号");
				viewBizFieldMeta.setType("S");
				viewBizFieldMeta.setVisible(true);
				viewBizFieldMeta.setDisplayOrder(1);
				viewBizFieldMeta.setDisabled(true);
				fieldsMap.put("stowageNo", viewBizFieldMeta);
			}
			if (fieldsMap.get("branchCode") == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("branchCode");
				viewBizFieldMeta.setLabel("发车网点");
				viewBizFieldMeta.setType("S");
				viewBizFieldMeta.setVisible(true);
				viewBizFieldMeta.setDisplayOrder(2);
				viewBizFieldMeta.setDisabled(true);
				viewBizFieldMeta.setLookupSource("dsBranch");
				fieldsMap.put("branchCode", viewBizFieldMeta);
			}
			if (fieldsMap.get("viaBranch") == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("viaBranch");
				viewBizFieldMeta.setLabel("途经网点");
				viewBizFieldMeta.setType("S");
				viewBizFieldMeta.setVisible(true);
				viewBizFieldMeta.setDisplayOrder(3);
				viewBizFieldMeta.setLookupSource("dsBranch");
				viewBizFieldMeta.setValueStyle(2);
				viewBizFieldMeta.setDisabled(true);

				fieldsMap.put("viaBranch", viewBizFieldMeta);
			}

			if (fieldsMap.get("targetBranch") == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("targetBranch");
				viewBizFieldMeta.setLabel("目的网点");
				viewBizFieldMeta.setType("S");
				viewBizFieldMeta.setVisible(true);
				viewBizFieldMeta.setDisplayOrder(4);
				viewBizFieldMeta.setLookupSource("dsBranch");
				viewBizFieldMeta.setValueStyle(2);
				viewBizFieldMeta.setDisabled(true);

				fieldsMap.put("targetBranch", viewBizFieldMeta);
			}

			if (fieldsMap.get("feeId_" + feeId) == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("feeId_" + feeId);
				viewBizFieldMeta.setLabel(feeName);
				viewBizFieldMeta.setType("N");
				if (feeId == -100) {
					viewBizFieldMeta.setVisible(false);
				} else {
					viewBizFieldMeta.setVisible(true);
				}
				viewBizFieldMeta.setDisplayOrder(5);
				viewBizFieldMeta.setDisabled(true);
				viewBizFieldMeta.setAggraded(true);
				viewBizFieldMeta.setScale(2);
				fieldsMap.put("feeId_" + feeId, viewBizFieldMeta);
			}
			if (fieldsMap.get("feeSum") == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("feeSum");
				viewBizFieldMeta.setLabel("支出金额合计(元)");
				viewBizFieldMeta.setType("N");
				viewBizFieldMeta.setVisible(true);
				viewBizFieldMeta.setDisplayOrder(111);
				viewBizFieldMeta.setDisabled(true);
				viewBizFieldMeta.setAggraded(true);
				viewBizFieldMeta.setScale(2);
				fieldsMap.put("feeSum", viewBizFieldMeta);
			}

			if (fieldsMap.get("createTime") == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("createTime");
				viewBizFieldMeta.setLabel("支付时间");
				viewBizFieldMeta.setType("S");
				viewBizFieldMeta.setVisible(true);
				viewBizFieldMeta.setDisplayOrder(112);
				viewBizFieldMeta.setDisabled(true);
				fieldsMap.put("createTime", viewBizFieldMeta);
			}
		}
		// 将map格式的数据转变为list格式的数据。
		List<DynamicEntity> returnList = new ArrayList<DynamicEntity>();
		Iterator<String> it = map.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next().toString();
			returnList.add(map.get(key));
		}

		resultsMap.put("returnList", returnList);// 展示的数据集合
		resultsMap.put("fieldsMap", fieldsMap); // 表格模板
		return resultsMap;
	}
}

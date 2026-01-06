/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.financialcenter.branchincome;

import java.text.DecimalFormat;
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
 * 网点营业收入统计的业务实现
 * 
 * @author arvin.yang
 */
@Service("branchIncomeStatisticsService")
public class BranchIncomeStatisticsServiceImpl implements IBranchIncomeStatisticsService {

	@Autowired
	private IBranchIncomeStatisticsDao branchIncomeStatisticsDao;

	@Override
	public Map<String, Object> findBranchIncomesStatistics(Map<String, Object> params) {
		DecimalFormat df = new DecimalFormat("######0.00");
		// 返回值对象
		Map<String, Object> resultsMap = new HashMap<String, Object>();
		// 统计系统默然运单的费用
		List<BranchCommonFeeIncome> commonFeeIncomelist = branchIncomeStatisticsDao.findBranchCommonFeeIncomes(params);
		// 重新封装数据集的对象
		Map<String, DynamicEntity> map = new HashMap<String, DynamicEntity>();
		// 保存模板的对象
		Map<String, Object> fieldsMap = new HashMap<String, Object>();

		for (BranchCommonFeeIncome branchCommonFeeIncome : commonFeeIncomelist) {
			String branchCode = branchCommonFeeIncome.getBranchCode();// 网点编号
			Double freight = branchCommonFeeIncome.getFreight() == null ? 0D : branchCommonFeeIncome.getFreight();// 运费
			Double insurance = branchCommonFeeIncome.getInsurance() == null ? 0D : branchCommonFeeIncome.getInsurance(); // 保费
			Integer tenantId = branchCommonFeeIncome.getTenantId();// 租户id

			DynamicEntity entity = map.get(branchCode);
			if (entity == null) {
				entity = new DynamicEntity();
			}
			// 封装前端端展示的数据集
			entity.put("branchCode", branchCode);
			entity.put("tenantId", tenantId);
			entity.put("freight", freight);
			entity.put("insurance", insurance);

			entity.put("FeeTotal", Double.valueOf(df.format(freight + insurance)));// update by wolf 2015-06-10
			map.put(branchCode, entity);

			fieldsMap = createPageViewModel(fieldsMap, 0);
		}

		// 对于用户自己定义的运单有关费用类型的处理
		List<BranchSpecialFeeIncome> branchSpecialFeeIncomeList = branchIncomeStatisticsDao.findBranchSpecialFeeIncomes(params);
		for (BranchSpecialFeeIncome branchSpecialFeeIncome : branchSpecialFeeIncomeList) {

			String branchCode = branchSpecialFeeIncome.getBranchCode();
			Integer feeId = branchSpecialFeeIncome.getFeeId() == null ? -100 : branchSpecialFeeIncome.getFeeId();// 费用类型的id号
			String feeName = branchSpecialFeeIncome.getFeeName(); // 费用类型的名称
			Double total = branchSpecialFeeIncome.getTotal() == null ? 0D : branchSpecialFeeIncome.getTotal();// 该种费用的收入和

			DynamicEntity entity = map.get(branchCode); // 从map获取branchCode的对象，如果找到了，则在他的基础上将这些自定义费用追加上去
			if (entity == null) {
				entity = new DynamicEntity();
			}
			// 封装前端端展示的数据集
			entity.put("branchCode", branchCode);
			entity.put("Fee" + feeId, total);

			Double FeeTotal = (Double) entity.get("FeeTotal");
			FeeTotal = FeeTotal == null ? 0D : FeeTotal;
			entity.put("FeeTotal", Double.valueOf(df.format(FeeTotal + total)));// update by wolf 2015-06-10
			map.put(branchCode, entity);

			// 保存前端展示模板结构
			if (fieldsMap.get("Fee" + feeId) == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("Fee" + feeId);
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
				fieldsMap.put("Fee" + feeId, viewBizFieldMeta);
			}

			// 加入合计列
			ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
			viewBizFieldMeta.setName("FeeTotal");
			viewBizFieldMeta.setLabel("合计");
			viewBizFieldMeta.setType("N");
			viewBizFieldMeta.setDisplayOrder(999);
			viewBizFieldMeta.setDisabled(true);
			viewBizFieldMeta.setAggraded(true);
			viewBizFieldMeta.setScale(2);
			fieldsMap.put("FeeTotal", viewBizFieldMeta);
		}

		// 将map格式的数据转变为list格式的数据。
		List<DynamicEntity> dataList = new ArrayList<DynamicEntity>();
		Iterator<String> it = map.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next().toString();
			dataList.add(map.get(key));
		}

		resultsMap.put("dataList", dataList);// 展示的数据集合
		resultsMap.put("fieldsMap", fieldsMap); // 表格模板

		return resultsMap;
	}

	@Override
	public Map<String, Object> findBranchIncomesStatisticsDetail(Map<String, Object> params) {
		DecimalFormat df = new DecimalFormat("######0.00");
		// 返回值对象
		Map<String, Object> resultsMap = new HashMap<String, Object>();
		// 统计系统默然运单的费用明细
		List<BranchCommonFeeIncome> commonFeeIncomelist = branchIncomeStatisticsDao.findDetailBranchCommonFeeIncomes(params);
		// 重新封装数据集的对象
		Map<String, DynamicEntity> map = new HashMap<String, DynamicEntity>();
		// 保存模板的对象
		Map<String, Object> fieldsMap = new HashMap<String, Object>();

		for (BranchCommonFeeIncome branchCommonFeeIncome : commonFeeIncomelist) {

			String branchCode = branchCommonFeeIncome.getBranchCode();
			String waybillNo = branchCommonFeeIncome.getWaybillNo();// 运单号
			Double freight = branchCommonFeeIncome.getFreight() == null ? 0D : branchCommonFeeIncome.getFreight();// 运费
			Double insurance = branchCommonFeeIncome.getInsurance() == null ? 0D : branchCommonFeeIncome.getInsurance(); // 保费
			Integer tenantId = branchCommonFeeIncome.getTenantId();// 租户id

			DynamicEntity entity = map.get(waybillNo);
			if (entity == null) {
				entity = new DynamicEntity();
			}
			// 封装前端端展示的数据集
			entity.put("waybillNo", waybillNo);
			entity.put("branchCode", branchCode);
			entity.put("tenantId", tenantId);
			entity.put("freight", freight);
			entity.put("insurance", insurance);

			entity.put("FeeTotal", Double.valueOf(df.format(freight + insurance)));// update by wolf 2015-05-28 bug1130
			map.put(waybillNo, entity);

			// 保存前端展示模板结构
			fieldsMap = createPageViewModel(fieldsMap, 1);
		}

		// 对于用户自己定义的运单有关费用类型的处理
		List<BranchSpecialFeeIncome> branchSpecialFeeIncomeList = branchIncomeStatisticsDao.findDetailBranchSpecialFeeIncomes(params);
		for (BranchSpecialFeeIncome branchSpecialFeeIncome : branchSpecialFeeIncomeList) {

			// String branchCode = branchSpecialFeeIncome.getBranchCode();
			String waybillNo = branchSpecialFeeIncome.getWaybillNo();// 运单号
			Integer feeId = branchSpecialFeeIncome.getFeeId() == null ? -100 : branchSpecialFeeIncome.getFeeId();// 费用类型的id号
			String feeName = branchSpecialFeeIncome.getFeeName(); // 费用类型的名称
			Double total = branchSpecialFeeIncome.getTotal() == null ? 0D : branchSpecialFeeIncome.getTotal();// 该种费用的收入和

			DynamicEntity entity = map.get(waybillNo); // 从map获取branchCode的对象，如果找到了，则在他的基础上将这些自定义费用追加上去
			if (entity == null) {
				entity = new DynamicEntity();
			}
			// 封装前端端展示的数据集
			entity.put("waybillNo", waybillNo);
			entity.put("Fee" + feeId, total);

			Double FeeTotal = (Double) entity.get("FeeTotal");
			FeeTotal = FeeTotal == null ? 0D : FeeTotal;
			entity.put("FeeTotal", Double.valueOf(df.format(FeeTotal + total)));// update by wolf 2015-05-28 bug1130
			map.put(waybillNo, entity);

			// 保存前端展示模板结构
			// fieldsMap.put("Fee" + feeId, feeName);
			if (fieldsMap.get("Fee" + feeId) == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("Fee" + feeId);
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
				fieldsMap.put("Fee" + feeId, viewBizFieldMeta);
			}
		}
		// 加入合计列
		ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
		viewBizFieldMeta.setName("FeeTotal");
		viewBizFieldMeta.setLabel("合计");
		viewBizFieldMeta.setType("N");
		viewBizFieldMeta.setDisplayOrder(999);
		viewBizFieldMeta.setDisabled(true);
		viewBizFieldMeta.setAggraded(true);
		viewBizFieldMeta.setScale(2);
		fieldsMap.put("FeeTotal", viewBizFieldMeta);

		// 将map格式的数据转变为list格式的数据。
		List<DynamicEntity> dataList = new ArrayList<DynamicEntity>();
		Iterator<String> it = map.keySet().iterator();
		while (it.hasNext()) {
			String key = it.next().toString();
			DynamicEntity entity = map.get(key);
			Double FeeTotal = (Double) entity.get("FeeTotal");
			FeeTotal = FeeTotal == null ? 0D : FeeTotal;
			if (FeeTotal != 0D) { // 去除所有费用为0 的记录
				dataList.add(entity);
			}
		}

		resultsMap.put("dataList", dataList);// 展示的数据集合
		resultsMap.put("fieldsMap", fieldsMap); // 表格模板

		return resultsMap;
	}

	/**
	 * 动态创建页面显示的数据表格的模板
	 * 
	 * @param fieldsMap
	 * @param type
	 * @return
	 */
	private Map<String, Object> createPageViewModel(Map<String, Object> fieldsMap, int type) {

		// 如果是明细的表格，那么还需要运单编号这个列
		if (type != 0) {
			if (fieldsMap.get("waybillNo") == null) {
				ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
				viewBizFieldMeta.setName("waybillNo");
				viewBizFieldMeta.setLabel("运单编号");
				viewBizFieldMeta.setType("S");
				viewBizFieldMeta.setVisible(true);
				viewBizFieldMeta.setDisplayOrder(1);
				viewBizFieldMeta.setDisabled(true);
				fieldsMap.put("waybillNo", viewBizFieldMeta);
			}
		}
		// 生成页面表格模板的列（jslet）
		if (fieldsMap.get("branchCode") == null) {
			ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
			viewBizFieldMeta.setName("branchCode");
			viewBizFieldMeta.setLabel("网点名称");
			viewBizFieldMeta.setType("S");
			viewBizFieldMeta.setVisible(true);
			viewBizFieldMeta.setDisplayOrder(1);
			viewBizFieldMeta.setDisabled(true);
			viewBizFieldMeta.setLookupSource("dsBranch");
			fieldsMap.put("branchCode", viewBizFieldMeta);
		}
		if (fieldsMap.get("tenantId") == null) {
			ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
			viewBizFieldMeta.setName("tenantId");
			viewBizFieldMeta.setLabel("租户ID");
			viewBizFieldMeta.setType("S");
			viewBizFieldMeta.setVisible(false);
			viewBizFieldMeta.setDisplayOrder(2);
			viewBizFieldMeta.setDisabled(true);
			fieldsMap.put("tenantId", viewBizFieldMeta);
		}
		if (fieldsMap.get("freight") == null) {
			ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
			viewBizFieldMeta.setName("freight");
			viewBizFieldMeta.setLabel("运费");
			viewBizFieldMeta.setType("N");
			viewBizFieldMeta.setVisible(true);
			viewBizFieldMeta.setDisplayOrder(3);
			viewBizFieldMeta.setDisabled(true);
			viewBizFieldMeta.setAggraded(true);
			viewBizFieldMeta.setScale(2);
			fieldsMap.put("freight", viewBizFieldMeta);
		}

		if (fieldsMap.get("insurance") == null) {
			ViewBizFieldMeta viewBizFieldMeta = new ViewBizFieldMeta();
			viewBizFieldMeta.setName("insurance");
			viewBizFieldMeta.setLabel("保费");
			viewBizFieldMeta.setType("N");
			viewBizFieldMeta.setVisible(true);
			viewBizFieldMeta.setDisplayOrder(4);
			viewBizFieldMeta.setDisabled(true);
			viewBizFieldMeta.setAggraded(true);
			viewBizFieldMeta.setScale(2);
			fieldsMap.put("insurance", viewBizFieldMeta);
		}
		return fieldsMap;
	}

}

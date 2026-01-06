/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 
 * 入库查询服务实现类
 * 
 * @author abin.ge
 */
@Service("materialReceiptsService")
public class MaterialReceiptsServiceImpl implements IMaterialReceiptsService {
	@Autowired
	private IMaterialReceiptsDao materialReceiptsDao;

	@Autowired
	private IMaterialReleaseDao materialReleaseDao;

	@SuppressWarnings("unchecked")
	@Override
	public List<CustomerMaterialReceipts> findMaterialReceipts(Integer tenantId, String branchCode, Map<String, Object> simpleCriteriaMap) {

		Integer materialId = null;
		Date startTime = null;
		Date endTime = null;
		Integer payState = null;
		String supplier = null;
		String operateBranch = null;
		List<String> receiptsNos = new ArrayList<String>();
		List<String> branchCodes = null;
		if (simpleCriteriaMap != null) {
			materialId = (Integer) simpleCriteriaMap.get("materialId");
			if (materialId != null) {
				materialId = NumberUtils.toInt(simpleCriteriaMap.get("materialId").toString());
			}
			if (simpleCriteriaMap.get("operateTime") != null) {
				List<String> operateTimeDates = (List<String>) simpleCriteriaMap.get("operateTime");
				if (operateTimeDates != null && operateTimeDates.size() > 0) {
					startTime = DateUtil.parseISODate(operateTimeDates.get(0));
					if (operateTimeDates.size() > 1) {
						endTime = DateUtil.parseISODate(operateTimeDates.get(1));
					}
				}
			}
			String receiptsNoStr = (String) simpleCriteriaMap.get("receiptsNo");
			if (StringUtils.isNotEmpty(receiptsNoStr)) {
				String[] receiptsNoArray = receiptsNoStr.split("\n");
				int codeSize = receiptsNoArray.length;
				for (int i = 0; i < codeSize; i++) {
					receiptsNos.add(receiptsNoArray[i].trim());
				}
			}
			if (simpleCriteriaMap.get("payState") != null) {
				payState = NumberUtils.toInt(simpleCriteriaMap.get("payState").toString());
			}
			if (simpleCriteriaMap.get("operateBranch") != null) {
				operateBranch = simpleCriteriaMap.get("operateBranch").toString();
			}
			if (simpleCriteriaMap.get("branchCodes") != null) {
				branchCodes = (List<String>) simpleCriteriaMap.get("branchCodes");
			}
			if (simpleCriteriaMap.get("supplier") != null) {
				supplier = simpleCriteriaMap.get("supplier").toString();
			}
		}
		return materialReceiptsDao.findMaterialReceipts(tenantId, branchCode, materialId, supplier, payState, operateBranch, startTime, endTime,
				receiptsNos, branchCodes);
	}

	@Override
	public String updateMaterialReceipts(CustomerMaterialReceipts customerMaterialReceipts, Integer oldQuantity) {
		String flag = "false_1";
		IDynamicEntity entity = new DynamicEntity();
		entity.setValue("receiptsNo", customerMaterialReceipts.getReceiptsNo());
		entity.setValue("startNo", customerMaterialReceipts.getStartNo());
		entity.setValue("endNo", customerMaterialReceipts.getEndNo());
		entity.setValue("materialId", customerMaterialReceipts.getMaterialId());

		// 检查单号是否重复
		String returnChe = checkBillNo(entity, customerMaterialReceipts.getTenantId());
		if (!returnChe.equals("false")) {
			return returnChe;
		}

		if (customerMaterialReceipts.getQuantity() == null) {
			customerMaterialReceipts.setQuantity(0);
		}

		// 修改物料库存
		IDynamicEntity params = new DynamicEntity();
		params.setValue("tenantId", customerMaterialReceipts.getTenantId());
		params.setValue("materialId", customerMaterialReceipts.getMaterialId());
		params.setValue("operateBranch", customerMaterialReceipts.getOperateBranch());

		List<Map<String, Object>> stockList = materialReleaseDao.findMaStockById(params);
		if (CollectionUtils.isNotEmpty(stockList)) {
			Map<String, Object> map = stockList.get(0);

			Integer newQuantity = customerMaterialReceipts.getQuantity();
			Integer curQuantity = (Integer) map.get("quantity");
			if (oldQuantity == null) {
				oldQuantity = 0;
			}
			if (newQuantity == null) {
				newQuantity = 0;
			}
			int upQuantity = curQuantity + newQuantity - oldQuantity;
			if (upQuantity < 0) {
				throw new CLException("t20301");
			}

			params.setValue("upQuantity", upQuantity);
			Integer version = (Integer) map.get("version");
			params.setValue("version", version + 1);
			params.setValue("updateTime", new Date());

			// 修改入库信息
			materialReceiptsDao.updateMaterialReceipts(customerMaterialReceipts);
			// 跟新库存
			materialReleaseDao.updateMaStockById(params);
		}
		flag = "true_1";
		return flag;
	}

	/**
	 * 
	 * TODO.检查单号是否重复
	 *
	 * @param main 动态对象
	 * @param tenantId 租户ID
	 * @return
	 */
	public String checkBillNo(IDynamicEntity main, Integer tenantId) {
		String receiptsNo = main.getValue("receiptsNo");
		if (StringUtils.isEmpty((String) main.getValue("startNo")) || StringUtils.isEmpty((String) main.getValue("endNo"))) {
			return "false";
		}
		String startNo = main.getValue("startNo").toString();// 起始单号
		String startStr = startNo.replaceAll("\\d+", "");// 获取字母部分
		String strtStrNu = startNo.replaceAll("\\D*", "");
		int startNu = 0;
		if (strtStrNu != null && strtStrNu.length() > 0) {
			startNu = Integer.parseInt(strtStrNu);// 获取数字部分
		}
		String endNo = main.getValue("endNo").toString();// 终止单号
		int endNu = Integer.parseInt(endNo.replaceAll("\\D*", ""));// 获取数字部分
		List<Map<String, Object>> result = null;
		main.setValue("tenantId", tenantId);
		result = materialReleaseDao.findMaReceiptBillNumber(main);
		int maxInt = 0;
		boolean flag = false;
		for (int j = 0; j < result.size(); j++) {
			@SuppressWarnings("rawtypes")
			Map maptemp = result.get(j);
			if (receiptsNo.equals(maptemp.get("receiptsno").toString())) {
				continue;
			}
			if (StringUtils.isEmpty((String) maptemp.get("startno"))) {
				continue;
			}
			String stno = maptemp.get("startno").toString();// 起始单号
			String enno = maptemp.get("endno").toString();// 终止单号
			String stnoStr = stno.replaceAll("\\d+", "");// 获取字母部分
			String stnoStrNu = stno.replaceAll("\\D*", "").toString();// 获取数字
			String ennoStrNu = enno.replaceAll("\\D*", "").toString();// 获取数字
			int stnoNu = Integer.parseInt(stnoStrNu);
			int ennoNu = Integer.parseInt(ennoStrNu);
			if (startStr.equalsIgnoreCase(stnoStr) && stnoNu <= startNu && startNu <= ennoNu) {
				flag = true;
			}
			if (startStr.equalsIgnoreCase(stnoStr) && stnoNu <= endNu && endNu <= ennoNu) {
				flag = true;
			}
			// 保存最大单号
			if (startStr.equalsIgnoreCase(stnoStr)) {
				if (ennoNu > maxInt) {
					maxInt = ennoNu;
				}
			}

		}
		if (flag) {
			maxInt = maxInt + 1;
			String maxEndNo = startStr + maxInt;
			return "repeat_" + maxEndNo;
		}
		return "false";
	}

	@Override
	public String deleteMaterialReceiptsInfo(CustomerMaterialReceipts customerMaterialReceipts) {
		// 修改物料库存
		IDynamicEntity params = new DynamicEntity();
		String flag = "false";
		params.setValue("tenantId", customerMaterialReceipts.getTenantId());
		params.setValue("materialId", customerMaterialReceipts.getMaterialId());
		params.setValue("operateBranch", customerMaterialReceipts.getOperateBranch());

		List<Map<String, Object>> stockList = materialReleaseDao.findMaStockById(params);
		if (CollectionUtils.isNotEmpty(stockList)) {
			Map<String, Object> map = stockList.get(0);
			Integer delQuantity = customerMaterialReceipts.getQuantity();
			Integer curQuantity = (Integer) map.get("quantity");

			int upQuantity = curQuantity - delQuantity;
			if (upQuantity < 0) {
				return flag;
			}
			params.setValue("upQuantity", upQuantity);
			Integer version = (Integer) map.get("version");
			params.setValue("version", version + 1);
			params.setValue("updateTime", new Date());

			// 删除入库记录
			materialReceiptsDao.deleteMaterialReceiptsInfo(customerMaterialReceipts);

			// 跟新库存
			materialReleaseDao.updateMaStockById(params);
			flag = "true";
		}
		return flag;
	}
}

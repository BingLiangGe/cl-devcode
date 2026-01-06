/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 入库登记
 * 
 * @author Elvis.cai
 */
@Service("materialReceiptsAddService")
public class MaterialReceiptsAddServiceImpl implements IMaterialReceiptsAddService {

	@Autowired
	private IMaterialReleaseDao materialReleaseDao;

	@Autowired
	private MaterialReleaseServiceImpl materialReleaseServiceImpl;

	@Override
	public String save(Integer tenantId, String branchCode, Integer userId, List<? extends IDynamicEntity> main) {
		String saveOk = "false";
		try {
			for (int i = 0, len = main.size(); i < len; i++) {
				// 检查单号是否重复
				String returnChe = checkBillNo(main.get(i), tenantId);
				if (!returnChe.equals("false")) {
					return returnChe;
				}
				main.get(i).setValue("tenantId", tenantId);
				main.get(i).setValue("branchCode", branchCode);
				main.get(i).setValue("operateBranch", branchCode);
				main.get(i).setValue("operator", userId);
				main.get(i).setValue("operateTime", new Date());

				materialReleaseDao.insertMaReceipts(main.get(i));
				updateMaStock(tenantId, branchCode, userId, main);
			}
			saveOk = "true_1";
		} catch (Exception e) {
			saveOk = "false_1";
			e.printStackTrace();
		}
		return saveOk;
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
		if (StringUtils.isEmpty((String) main.getValue("startNo")) || StringUtils.isEmpty(main.getValue("endNo").toString())) {
			return "false";
		}
		String startNo = main.getValue("startNo").toString();// 起始单号
		int noLength = startNo.length();
		String startStr = startNo.replaceAll("\\d+", "");// 获取字母部分
		String strtStrNu = startNo.replaceAll("\\D*", "");
		Long startNu = 0L;
		if (strtStrNu != null && strtStrNu.length() > 0) {
			startNu = Long.parseLong(strtStrNu);// 获取数字部分
		}
		String endNo = main.getValue("endNo").toString();// 终止单号
		Long endNu = Long.parseLong(endNo.replaceAll("\\D*", ""));// 获取数字部分
		List<Map<String, Object>> result = null;
		main.setValue("tenantId", tenantId);
		main.setValue("noLength", noLength);
		result = materialReleaseDao.findMaReceiptBillNumber(main);
		Long maxInt = 0L;
		boolean flag = false;
		for (int j = 0; j < result.size(); j++) {
			@SuppressWarnings("rawtypes")
			Map maptemp = result.get(j);
			if (StringUtils.isEmpty((String) maptemp.get("startno"))) {
				continue;
			}
			String stno = maptemp.get("startno").toString();// 起始单号
			String enno = maptemp.get("endno").toString();// 终止单号
			String stnoStr = stno.replaceAll("\\d+", "");// 获取字母部分
			String stnoStrNu = stno.replaceAll("\\D*", "").toString();// 获取数字
			String ennoStrNu = enno.replaceAll("\\D*", "").toString();// 获取数字
			Long stnoNu = Long.parseLong(stnoStrNu);
			Long ennoNu = Long.parseLong(ennoStrNu);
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
	public void updateMaStock(Integer tenantId, String branchCode, Integer userId, List<? extends IDynamicEntity> main) {
		int quantity = Integer.parseInt(main.get(0).getValue("quantity").toString());
		List<Map<String, Object>> centerStock = materialReleaseServiceImpl.findMaStockById(tenantId, branchCode, main);
		if (centerStock == null || centerStock.size() == 0) {
			// 库存无记录添加一条
			main.get(0).setValue("useofBranch", branchCode);
			main.get(0).setValue("version", 0);
			materialReleaseServiceImpl.addMaterialStock(tenantId, main);
		} else {
			Map<String, Object> centerStockMap = centerStock.get(0);
			int stockCenterQuantity = Integer.parseInt(centerStockMap.get("quantity").toString());
			// 版本加1
			int version = Integer.parseInt(centerStockMap.get("version").toString()) + 1;
			main.get(0).setValue("version", version);
			int addQuantity = stockCenterQuantity + quantity;
			materialReleaseServiceImpl.updateMaStockById(tenantId, addQuantity, branchCode, main);
		}
	}

	@Override
	public List<CustomerMaterialReceipts> findMaReceipts(CustomerMaterialReceipts materialReceipts) {
		List<CustomerMaterialReceipts> result = null;
		try {
			result = materialReleaseDao.findMaReceipts(materialReceipts);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

}

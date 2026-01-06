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
import org.springframework.web.bind.annotation.RequestBody;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;

/**
 * 物料发放
 * 
 * @author Elvis
 */
@Service("materialReleaseService")
public class MaterialReleaseServiceImpl implements IMaterialReleaseService {
	@Autowired
	private IMaterialReleaseDao materialReleaseDao;

	@Autowired
	private IBranchService branchService;

	// 编号规则
	@Autowired
	private ISequenceRuleService sequenceRuleService;

	// 新增发放记录
	@Override
	public String save(Integer tenantId, String branchCode, Integer userId, Date currentDate, List<? extends IDynamicEntity> main) {
		String saveOk = "false";
		try {
			DynamicEntity dynamicEntity = new DynamicEntity();
			dynamicEntity.setValue("branchCode", branchCode);
			dynamicEntity.setValue("systemDate", new Date());
			for (int i = 0, len = main.size(); i < len; i++) {
				main.get(i).setValue("tenantId", tenantId);
				main.get(i).setValue("operateBranch", branchCode);
				main.get(i).setValue("operator", userId);
				main.get(i).setValue("operateTime", currentDate);
				materialReleaseDao.insert(main.get(i));
			}
			saveOk = "true";
		} catch (Exception e) {
			saveOk = "false";
			e.printStackTrace();
		}

		return saveOk;
	}

	// 查找库存数量
	@Override
	public List<Map<String, Object>> findMaStockById(Integer tenantId, String branchCode, List<? extends IDynamicEntity> main) {
		List<Map<String, Object>> result = null;
		try {
			main.get(0).setValue("tenantId", tenantId);
			main.get(0).setValue("operateBranch", branchCode);
			result = materialReleaseDao.findMaStockById(main.get(0));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	// 更新库存数量
	@Override
	public boolean updateMaStockById(Integer tenantId, Integer quantity, String branchCode, List<? extends IDynamicEntity> main) {
		boolean flag = false;
		try {
			for (int i = 0, len = main.size(); i < len; i++) {
				main.get(i).setValue("tenantId", tenantId);
				main.get(i).setValue("upQuantity", quantity);
				main.get(i).setValue("updateTime", new Date());
				main.get(i).setValue("operateBranch", branchCode);
				materialReleaseDao.updateMaStockById(main.get(0));
			}

			flag = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	// 新增库存
	@Override
	public boolean addMaterialStock(Integer tenantId, List<? extends IDynamicEntity> main) {
		boolean saveOk = false;
		try {
			for (int i = 0, len = main.size(); i < len; i++) {
				main.get(i).setValue("tenantId", tenantId);
				main.get(i).setValue("operateTime", new Date());
				main.get(i).setValue("version", 0);
				materialReleaseDao.insertMaterialStock(main.get(i));
			}
			saveOk = true;
		} catch (Exception e) {
			saveOk = false;
			e.printStackTrace();
		}

		return saveOk;
	}

	// 检查是否入库
	@Override
	public List<Map<String, Object>> findMaReceiptByBranch(Integer tenantId, String branchCode, List<? extends IDynamicEntity> main) {
		List<Map<String, Object>> result = null;
		try {
			main.get(0).setValue("tenantId", tenantId);
			main.get(0).setValue("operateBranch", branchCode);
			result = materialReleaseDao.findMaReceiptByBranch(main.get(0));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public String saveAllData(Integer tenantId, Integer userId, int quantity, int stockQuantity, String userofBranch, String branchCode,
			@RequestBody DynamicExchangeEntity entity, Map<String, Object> info) {
		String flag = "false_1";
		Branch branch = branchService.findByCode(tenantId, userofBranch);
		Integer branchType = null;
		branchType = branch.getBranchType();
		Date currentDate = new Date();

		// 检查单号是否重复
		String returnChe = checkBillNo(entity.getMain().get(0), tenantId);
		if (!returnChe.equals("false")) {
			return returnChe;
		}

		// 保存发放记录
		if (quantity > stockQuantity) {
			return flag;
		}
		// 扣减库存
		int downQuantity = stockQuantity - quantity;
		updateMaStockById(tenantId, downQuantity, branchCode, entity.getMain());

		// 保存发放记录
		save(tenantId, branchCode, userId, currentDate, entity.getMain());

		// 更新申购记录状态,1:状态已发放
		Map map = entity.getMain().get(0);
		String applicationNo = map.get("applicationNo").toString();
		updateMaApplicationState(tenantId, 1, applicationNo);
		flag = "true_1";

		// 使用网点是否为中心网点
		if (branchType != 2) {
			return flag;
		}
		List<Map<String, Object>> centerStock = findMaStockById(tenantId, userofBranch, entity.getMain());
		if (centerStock == null || centerStock.size() == 0) {
			// 库存无记录添加一条
			addMaterialStock(tenantId, entity.getMain());
		} else {
			Map<String, Object> centerStockMap = centerStock.get(0);
			int stockCenterQuantity = Integer.parseInt(centerStockMap.get("quantity").toString());
			int addQuantity = stockCenterQuantity + quantity;
			updateMaStockById(tenantId, addQuantity, userofBranch, entity.getMain());
		}
		return flag;
	}

	/**
	 * 
	 * TODO.检查物料发放单号是否重复
	 *
	 * @param main 动态对象
	 * @param tenantId 租户ID
	 * @return
	 */
	public String checkBillNo(IDynamicEntity main, Integer tenantId) {
		String releaseNo = main.getValue("releaseNo");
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
		int lengthNo = startNo.length();
		main.setValue("tenantId", tenantId);
		main.setValue("noLength", lengthNo);
		result = materialReleaseDao.findMaReleaseBillNumber(main);
		int maxInt = 0;
		boolean flag = false;
		for (int j = 0; j < result.size(); j++) {
			@SuppressWarnings("rawtypes")
			Map maptemp = result.get(j);
			if (releaseNo.equals(maptemp.get("releaseno").toString())) {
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
	public String updateAllData(Integer tenantId, Integer userId, int quantity, int oldQuantity, int stockQuantity, String userofBranch,
			String branchCode, @RequestBody DynamicExchangeEntity entity, Map<String, Object> info) {
		String flag = "false_1";
		Branch branch = branchService.findByCode(tenantId, userofBranch);
		Integer branchType = null;
		branchType = branch.getBranchType();

		// 检查单号是否重复
		String returnChe = checkBillNo(entity.getMain().get(0), tenantId);
		if (!returnChe.equals("false")) {
			return returnChe;
		}

		// 扣减库存
		// int downQuantity = stockQuantity - quantity;
		// updateMaStockById(tenantId, downQuantity, branchCode, entity.getMain());
		updateMaterialRelease(entity.getMain());
		flag = "true_1";

		// 使用网点是否为中心网点
		// if (branchType != 2) {
		// return flag;
		// }
		// List<Map<String, Object>> centerStock = findMaStockById(tenantId, userofBranch, entity.getMain());
		// if (centerStock == null || centerStock.size() == 0) {
		// // 库存无记录添加一条
		// addMaterialStock(tenantId, entity.getMain());
		// } else {
		// Map<String, Object> centerStockMap = centerStock.get(0);
		// int stockCenterQuantity = Integer.parseInt(centerStockMap.get("quantity").toString());
		// int addQuantity = stockCenterQuantity + quantity - oldQuantity;
		// updateMaStockById(tenantId, addQuantity, userofBranch, entity.getMain());
		// }
		return flag;
	}

	/**
	 * 更新物料发放数据
	 */
	@Override
	public boolean updateMaterialRelease(List<? extends IDynamicEntity> main) {
		boolean saveOk = false;
		try {
			for (int i = 0, len = main.size(); i < len; i++) {
				materialReleaseDao.updateMaRelease(main.get(i));
			}
			saveOk = true;
		} catch (Exception e) {
			saveOk = false;
			e.printStackTrace();
		}

		return saveOk;
	}

	/**
	 * 
	 * TODO.查找物料申购
	 *
	 * @param materialRelease
	 * @return
	 */
	@Override
	public List<MaterialApplication> findMaApplication(MaterialApplication materialApplication) {
		List<MaterialApplication> result = null;
		try {
			result = materialReleaseDao.findMaApplication(materialApplication);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	/**
	 * 更新物料发放数据
	 */
	@Override
	public boolean updateMaApplicationState(Integer tenantid, Integer releaseState, String applicationNo) {
		boolean saveOk = false;
		MaterialApplication materialApplication = new MaterialApplication();
		try {
			materialApplication.setTenantId(tenantid);
			materialApplication.setReleaseState(releaseState);
			materialApplication.setApplicationNo(applicationNo);
			materialReleaseDao.updateMaApplicationState(materialApplication);
			saveOk = true;
		} catch (Exception e) {
			saveOk = false;
			e.printStackTrace();
		}

		return saveOk;
	}
}

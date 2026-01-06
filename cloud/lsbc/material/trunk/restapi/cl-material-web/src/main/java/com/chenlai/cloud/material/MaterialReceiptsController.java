/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 入库查询控制层
 * 
 * @author abin.ge
 */
@RestController
@RequestMapping("/materialreceipts")
public class MaterialReceiptsController {

	@Autowired
	private IMaterialReceiptsService materialReceiptsService;

	@Autowired
	private IBranchService branchService;

	private static Logger log = LoggerFactory.getLogger(MaterialReceiptsController.class);

	/**
	 * 
	 * 入库查询
	 * 
	 * @param entity customerMaterialReceipts
	 * @return 查询条件数据集
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public StaticExchangeEntity findMaterialReceipts(@RequestBody StaticExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		List<Branch> branchList = branchService.findBranchAndSubBranch(branchCode, tenantId);
		List<String> branchCodes = new ArrayList<String>();
		for (int i = 0, len = branchList.size(); i < len; i++) {
			branchCodes.add(branchList.get(i).getBranchCode());
		}

		Map<String, Object> simpleCriteriaMap = entity == null ? null : entity.getSimpleCriteria();
		simpleCriteriaMap.put("branchCodes", branchCodes);
		List<CustomerMaterialReceipts> customerMaterialReceipts = materialReceiptsService.findMaterialReceipts(tenantId, branchCode,
				simpleCriteriaMap);
		entity.setMain(customerMaterialReceipts);
		return entity;
	}

	/**
	 * 
	 * 入库单查询修改
	 * 
	 * @param entity
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public StaticExchangeEntity<CustomerMaterialReceipts> updateMaterialReceiptsInfo(
			@RequestBody StaticExchangeEntity<CustomerMaterialReceipts> entity) throws Exception {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		List<CustomerMaterialReceipts> data = entity.getMain();
		Map<String, Object> info = new HashMap<>();
		Map<String, Object> extraInfo = entity.getExtraInfo();
		Integer oldQuantity = (Integer) extraInfo.get("oldQuantity");
		for (int i = 0, len = data.size(); i < len; i++) {
			CustomerMaterialReceipts customerMaterialReceipts = data.get(i);
			if (customerMaterialReceipts.updated()) {
				customerMaterialReceipts.setTenantId(tenantId);
				customerMaterialReceipts.setBranchCode(branchCode);
				customerMaterialReceipts.setOperateBranch(branchCode);
				String isSuccess = materialReceiptsService.updateMaterialReceipts(customerMaterialReceipts, oldQuantity);

				String[] result = isSuccess.split("_");
				if (result[0].equals("true")) {
					info.put("saveOk", true);
					info.put("sendInfo", "true_入库登记修改成功！");
				} else if (result[0].equals("repeat")) {
					info.put("saveOk", false);
					info.put("sendInfo", "repeat_不能保存重复的单号！_" + result[1]);
				} else {
					info.put("saveOk", false);
					info.put("sendInfo", "true_入库登记修改失败！");
				}
				entity.setExtraInfo(info);
			}
		}

		return entity;

	}

	/**
	 * 
	 * 入库单删除
	 * 
	 * @param entity
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public StaticExchangeEntity<CustomerMaterialReceipts> deleteMaterialReceiptsInfo(
			@RequestBody StaticExchangeEntity<CustomerMaterialReceipts> entity) throws Exception {

		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<CustomerMaterialReceipts> data = entity.getMain();
		String reMsg = "";
		for (int i = 0, len = data.size(); i < len; i++) {
			CustomerMaterialReceipts customerMaterialReceipts = data.get(i);
			if (customerMaterialReceipts.deleted()) {
				reMsg = materialReceiptsService.deleteMaterialReceiptsInfo(customerMaterialReceipts);
			}
		}
		// 执行删除
		resultMap.put("info", reMsg);
		entity.setExtraInfo(resultMap);
		return entity;

	}

}

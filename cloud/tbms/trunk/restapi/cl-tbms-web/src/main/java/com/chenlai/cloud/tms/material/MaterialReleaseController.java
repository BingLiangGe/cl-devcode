/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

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

import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;

/**
 * 物料发放Controller
 *
 * @author elvis.cai
 */
@RestController
@RequestMapping("/materialrelease")
public class MaterialReleaseController {

	@Autowired
	private IMaterialReleaseService materialReleaseService;

	@Autowired
	private IBranchService branchService;

	// 编号规则
	@Autowired
	private ISequenceRuleService sequenceRuleService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 
	 * 添加物料发放记录
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/savematerialrelease", method = RequestMethod.POST)
	public DynamicExchangeEntity saveMaterialRelease(@RequestBody DynamicExchangeEntity entity) {
		Map<String, Object> info = new HashMap<>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		// 界面值
		int quantity = Integer.parseInt(entity.getMain().get(0).getValue("quantity").toString());
		String userofBranch = entity.getMain().get(0).getValue("useofBranch").toString();
		try {
			if (entity.getMain().get(0).getValue("checkExisting") == null) {
				entity.getMain().get(0).setValue("checkExisting", 0);
			}
			if (entity.getMain().get(0).getValue("receiveState") == null) {
				entity.getMain().get(0).setValue("receiveState", 0);
			}
			// 查询库存
			List<Map<String, Object>> stock = materialReleaseService.findMaStockById(tenantId, branchCode, entity.getMain());
			if (stock == null || stock.size() == 0) {
				info.put("saveOk", false);
				info.put("sendInfo", "true_库存不足,请先做入库");
				entity.setExtraInfo(info);
				return entity;
			}
			Map<String, Object> stockMap = stock.get(0);
			int stockQuantity = Integer.parseInt(stockMap.get("quantity").toString());
			// 版本号
			int version = Integer.parseInt(stockMap.get("version").toString()) + 1;
			entity.getMain().get(0).setValue("version", version);
			// 检查库存是否足够
			if (quantity > stockQuantity) {
				info.put("saveOk", false);
				info.put("sendInfo", "true_库存不足,请先做入库");
				entity.setExtraInfo(info);
				return entity;
			}
			if (entity.getMain().get(0).getValue("startNo") != null || entity.getMain().get(0).getValue("endNo") != null) {
				// 是否检查入库
				if (!checkReceiptsNo(entity, tenantId, branchCode)) {
					info.put("saveOk", false);
					info.put("sendInfo", "true_保存失败，无入库记录");
					entity.setExtraInfo(info);
					return entity;
				}
			}

			// 保存记录
			String isSuccess = materialReleaseService.saveAllData(tenantId, userId, quantity, stockQuantity, userofBranch, branchCode, entity, info);
			String[] flag = isSuccess.split("_");
			if (flag[0].equals("true")) {
				info.put("saveOk", true);
				info.put("sendInfo", "true_物料发放成功！");
			} else if (flag[0].equals("repeat")) {
				info.put("saveOk", false);
				info.put("sendInfo", "repeat_不能保存重复的单号！_" + flag[1]);
			} else {
				info.put("saveOk", false);
				info.put("sendInfo", "true_库存不足,请先做入库");
			}

			entity.setExtraInfo(info);
		} catch (Exception e) {
			log.error("保存物料发放出错:", e);
			e.printStackTrace();
		}
		entity.setMain(new ArrayList<IDynamicEntity>());
		return entity;
	}

	/**
	 * 
	 * 修改物料发放
	 *
	 * @param entity
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public DynamicExchangeEntity updateMaterialRelease(@RequestBody DynamicExchangeEntity entity) throws Exception {

		Map<String, Object> info = new HashMap<>();

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		// 界面值
		int quantity = Integer.parseInt(entity.getMain().get(0).getValue("quantity").toString());// 新数量
		int oldQuantity = Integer.parseInt(entity.getMain().get(0).getValue("oldQuantity").toString());// 修改前数量
		int stockQuantity = 0;// 库存里的数量
		String userofBranch = entity.getMain().get(0).getValue("useofBranch").toString();
		try {
			if (entity.getMain().get(0).getValue("checkExisting") == null) {
				entity.getMain().get(0).setValue("checkExisting", 0);
			}
			if (entity.getMain().get(0).getValue("receiveState") == null) {
				entity.getMain().get(0).setValue("receiveState", 0);
			}
			// 查询库存
			List<Map<String, Object>> stock = materialReleaseService.findMaStockById(tenantId, branchCode, entity.getMain());
			if (stock == null || stock.size() == 0) {
				info.put("saveOk", false);
				info.put("sendInfo", "true_库存不足,请先做入库");
				entity.setExtraInfo(info);
				return entity;
			}
			Map<String, Object> stockMap = stock.get(0);
			stockQuantity = Integer.parseInt(stockMap.get("quantity").toString()) + oldQuantity;
			// 版本号
			int version = Integer.parseInt(stockMap.get("version").toString()) + 1;
			entity.getMain().get(0).setValue("version", version);
			// 检查库存
			if (quantity > stockQuantity) {
				info.put("saveOk", false);
				info.put("sendInfo", "true_库存不足,请先做入库");
				entity.setExtraInfo(info);
				return entity;
			}
			// 是否检查入库
			if (StringUtils.isNotEmpty((String) entity.getMain().get(0).getValue("startNo"))
					|| StringUtils.isNotEmpty((String) entity.getMain().get(0).getValue("endNo"))) {
				if (!checkReceiptsNo(entity, tenantId, branchCode)) {
					info.put("saveOk", false);
					info.put("sendInfo", "true_保存失败，无入库记录");
					entity.setExtraInfo(info);
					return entity;
				}
			}
			// 保存记录
			String isSuccess = materialReleaseService.updateAllData(tenantId, userId, quantity, oldQuantity, stockQuantity, userofBranch, branchCode,
					entity, info);
			String[] flag = isSuccess.split("_");
			if (flag[0].equals("true")) {
				info.put("saveOk", true);
				info.put("sendInfo", "true_物料发放修改成功！");
			} else if (flag[0].equals("repeat")) {
				info.put("saveOk", false);
				info.put("sendInfo", "repeat_不能保存重复的单号！_" + flag[1]);
			} else {
				info.put("saveOk", false);
				info.put("sendInfo", "true_库存不足,请先做入库");
			}

			entity.setExtraInfo(info);
		} catch (Exception e) {
			log.error("保存物料发放修改出错:", e);
			e.printStackTrace();
		}
		entity.setMain(new ArrayList<IDynamicEntity>());
		return entity;
	}

	/**
	 * 
	 * 检查物料是否入库
	 *
	 * @param entity
	 * @param tenantId
	 * @param branchCode
	 * @return
	 */
	public boolean checkReceiptsNo(@RequestBody DynamicExchangeEntity entity, Integer tenantId, String branchCode) {
		boolean flag = false;
		int checkExisting = 0;
		int startno = 0;
		int endno = 0;
		int receiptStartno = 0;
		int receiptEndno = 0;
		checkExisting = Integer.parseInt(entity.getMain().get(0).getValue("checkExisting").toString());

		String startNoStr = entity.getMain().get(0).getValue("startNo").toString();// 起始单号
		String startCase = startNoStr.replaceAll("\\d+", "");// 获取字母部分
		String stnoStrNu = startNoStr.replaceAll("\\D*", "").toString();// 获取数字
		String ennoStrNu = startNoStr.replaceAll("\\D*", "").toString();// 获取数字
		startno = Integer.parseInt(stnoStrNu);
		endno = Integer.parseInt(ennoStrNu);

		if (checkExisting != 1) {
			flag = true;
			return flag;
		}
		List<Map<String, Object>> receiptRecourd = materialReleaseService.findMaReceiptByBranch(tenantId, branchCode, entity.getMain());
		if (receiptRecourd == null || receiptRecourd.size() == 0) {
			return flag;
		}
		// 循环检查是否入库
		Map<String, Object> receiptMap = null;
		for (int i = 0; i < receiptRecourd.size(); i++) {
			receiptMap = receiptRecourd.get(i);
			String reStNoStr = receiptMap.get("startno").toString();// 查找的起始单号
			String reEndNoStr = receiptMap.get("endno").toString();// 查找的终止单号
			String reStartCase = reStNoStr.replaceAll("\\d+", "");// 查找字母部分
			String reStNoStrNu = reStNoStr.replaceAll("\\D*", "").toString();// 查找起始单号数字
			String reEndNoStrNu = reEndNoStr.replaceAll("\\D*", "").toString();// 查找终止单号数字
			receiptStartno = Integer.parseInt(reStNoStrNu);
			receiptEndno = Integer.parseInt(reEndNoStrNu);
			if (startCase.equals(reStartCase) && receiptStartno <= startno && endno <= receiptEndno) {
				return true;
			}
		}
		return flag;
	}

	/**
	 * 获取物料发放序号
	 *
	 * @return 发放序号
	 */
	@RequestMapping(value = "/getReleaseNo", method = RequestMethod.POST)
	public String getReleaseNo() {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		// 依据单号规则，产生序号
		String dispatchNo = null;
		try {
			DynamicEntity dynamicEntity = new DynamicEntity();
			dynamicEntity.setValue("branchCode", branchCode);
			dynamicEntity.setValue("systemDate", new Date());
			dispatchNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "ma_materialrelease", "releaseno", dynamicEntity);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		}
		return dispatchNo;
	}
}

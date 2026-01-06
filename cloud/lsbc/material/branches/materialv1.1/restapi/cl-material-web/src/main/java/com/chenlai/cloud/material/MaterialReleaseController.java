/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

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

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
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
	public DynamicExchangeEntity saveMaterialRelease(@RequestBody DynamicExchangeEntity entitytemp) {
		Map<String, Object> info = new HashMap<>();
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();
		try {
			boolean haveTrue = false;
			// 生成单号
			String releaseNo = getReleaseNo();
			for (int i = 0; i < entitytemp.getMain().size(); i++) {

				List<IDynamicEntity> main = new ArrayList<IDynamicEntity>();
				IDynamicEntity main2 = entitytemp.getMain().get(i);
				main.add(main2);
				DynamicExchangeEntity entity = new DynamicExchangeEntity();
				entity.setMain(main);
				// 界面值
				int quantity = Integer.parseInt(entity.getMain().get(0).getValue("quantity").toString());
				String userofBranch = entity.getMain().get(0).getValue("useofBranch").toString();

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
				entity.getMain().get(0).setValue("releaseNo", releaseNo);
				// 保存记录
				String isSuccess = materialReleaseService.saveAllData(tenantId, userId, quantity, stockQuantity, userofBranch, branchCode, entity,
						info);
				String[] flag = isSuccess.split("_");
				if (flag[0].equals("true")) {
					haveTrue = true;
					info.put("saveOk", true);
					info.put("sendInfo", "true_" + releaseNo + "！");
				} else if (flag[0].equals("repeat") && haveTrue == false) {
					info.put("saveOk", false);
					info.put("sendInfo", "repeat_不能保存重复的单号！_" + flag[1]);
				} else if (haveTrue == false) {
					info.put("saveOk", false);
					info.put("sendInfo", "true_库存不足,请先做入库");
				}
			}
			entitytemp.setExtraInfo(info);
		} catch (Exception e) {
			log.error("保存物料发放出错:", e);
			e.printStackTrace();
		}
		entitytemp.setMain(new ArrayList<IDynamicEntity>());
		return entitytemp;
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
	public DynamicExchangeEntity updateMaterialRelease(@RequestBody DynamicExchangeEntity entitytemp) throws Exception {

		Map<String, Object> info = new HashMap<>();

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		try {
			for (int i = 0; i < entitytemp.getMain().size(); i++) {

				List<IDynamicEntity> main = new ArrayList<IDynamicEntity>();
				IDynamicEntity main2 = entitytemp.getMain().get(i);
				main.add(main2);
				DynamicExchangeEntity entity = new DynamicExchangeEntity();
				entity.setMain(main);

				int stockQuantity = 0;// 库存里的数量
				String userofBranch = entity.getMain().get(0).getValue("useofBranch").toString();
				if (entity.getMain().get(0).getValue("checkExisting") == null) {
					entity.getMain().get(0).setValue("checkExisting", 0);
				}
				if (entity.getMain().get(0).getValue("receiveState") == null) {
					entity.getMain().get(0).setValue("receiveState", 0);
				}
				// 是否检查入库
				if (StringUtils.isNotEmpty((String) entity.getMain().get(0).getValue("startNo"))
						|| StringUtils.isNotEmpty((String) entity.getMain().get(0).getValue("endNo"))) {
					// 避免isEmpty时报转换异常
					String startNo = entity.getMain().get(0).getValue("startNo").toString();
					String endNo = entity.getMain().get(0).getValue("endNo").toString();
					entity.getMain().get(0).setValue("startNo", startNo);
					entity.getMain().get(0).setValue("endNo", endNo);
					if (!checkReceiptsNo(entity, tenantId, branchCode)) {
						info.put("saveOk", false);
						info.put("sendInfo", "true_保存失败，无入库记录");
						entity.setExtraInfo(info);
						return entity;
					}
				}
				// 最后操作人和操作时间
				entity.getMain().get(0).setValue("operateTime", new Date());
				entity.getMain().get(0).setValue("operator", userId);
				// 保存记录
				String isSuccess = materialReleaseService
						.updateAllData(tenantId, userId, 0, 0, stockQuantity, userofBranch, branchCode, entity, info);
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
			}
			entitytemp.setExtraInfo(info);
		} catch (Exception e) {
			log.error("保存物料发放修改出错:", e);
			e.printStackTrace();
		}
		entitytemp.setMain(new ArrayList<IDynamicEntity>());
		return entitytemp;
	}

	/**
	 * 
	 * 修改物料发放
	 *
	 * @param entity
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/queryMaterialApplication", method = RequestMethod.POST)
	public StaticExchangeEntity<MaterialApplication> queryMaterialApplication(@RequestBody StaticExchangeEntity<MaterialApplication> entity)
			throws Exception {

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		MaterialApplication materialApplication = new MaterialApplication();
		// 验证数据
		Map<String, Object> map = entity.getSimpleCriteria();
		if (map != null) {
			List<Branch> localBranchs = branchService.findBranchAndSubBranch(branchCode, tenantId);
			List<String> targetBList = new ArrayList<String>();
			for (int i = 0; i < localBranchs.size(); i++) {
				targetBList.add(localBranchs.get(i).getBranchCode());
			}

			if (StringUtils.isNotEmpty((String) map.get("applyNo"))) {
				// 运单编号
				String applyNos = (String) map.get("applyNo");

				String arrays[] = applyNos.split("\n");
				List<String> conditionReleaseNo = new ArrayList<String>();
				for (String applyno : arrays) {
					// 判断List集合中是否存再重复
					if (conditionReleaseNo.contains(applyno)) {
						continue;
					}
					if (StringUtils.isNotEmpty(applyno)) {
						conditionReleaseNo.add(applyno.trim());
					}
				}
				materialApplication.setApplyNos(conditionReleaseNo);
				materialApplication.setApplyBranchs(targetBList);
			} else {
				if (map.get("applyTime") != null) {
					@SuppressWarnings("unchecked")
					List<String> createTimes = (List<String>) map.get("applyTime");
					String startTime = createTimes.get(0);
					materialApplication.setStartTime(DateUtil.parseISODate(startTime));
					if (createTimes.size() > 1) {
						String endTime = createTimes.get(1);
						materialApplication.setEndTime(DateUtil.parseISODate(endTime));
					}
				}
				materialApplication.setMaterialId((Integer) map.get("materialId"));
				materialApplication.setPayMethod((Integer) map.get("payMethod"));
				materialApplication.setReleaseState((Integer) map.get("releaseState"));
				if (map.get("applyBranch") == null) {
					materialApplication.setApplyBranchs(targetBList);
				} else {
					materialApplication.setApplyBranch((String) map.get("applyBranch"));
				}
			}
			materialApplication.setTenantId(tenantId);
			materialApplication.setAuditState(1);
		}
		// 查询库存
		List<MaterialApplication> rows = materialReleaseService.findMaApplication(materialApplication);
		StaticExchangeEntity<MaterialApplication> datas = new StaticExchangeEntity<MaterialApplication>();
		datas.setMain(rows);
		return datas;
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

		int noLength = startNoStr.length();
		entity.getMain().get(0).setValue("noLength", noLength);// 查询相同长度的单号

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
			dispatchNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "mat_materialrelease", "releaseno", dynamicEntity);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		}
		return dispatchNo;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;

/**
 * 物料申购
 * 
 * @author vincent.deng
 */
@RestController
@RequestMapping(value = "/material")
public class MaterialApplicationController {

	@Autowired
	private IMaterialApplicationService materialApplicationService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	/**
	 * 保存物料申购（包含：新增，修改，删除）
	 *
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity saveMaterialApplication(@RequestBody DynamicExchangeEntity entity) {

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer userId = userSession.getUserId();
		String branchCode = userSession.getBranchCode();

		List<? extends IDynamicEntity> datas = entity.getMain();
		if (CollectionUtils.isEmpty(datas)) {
			entity.setErrorMessage("无申购数据，请选择要提交的数据！");
			return entity;
		}
		String applicationNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "mat_materialapplication", "applicationno", null);
		Map<String, Object> extraInfo = entity.getExtraInfo();
		extraInfo.put("applicationNo", applicationNo);
		materialApplicationService.saveMaterialApplication(tenantId, userId, branchCode, datas, extraInfo);

		return entity;

	}

	/**
	 * 查找物料申购
	 *
	 * @param entity 传递数据的entity
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findMaterialApplication(@RequestBody DynamicExchangeEntity entity) {
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		if (simpleCriteria == null) {
			return entity;
		}
		// 从会话中获取租户信息
		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		Map<String, Object> param = new HashMap<String, Object>();

		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		param.put("tenantId", tenantId);
		if (simpleCriteria.get("applyBranch") != null) {
			String applyBranch = (String) simpleCriteria.get("applyBranch");
			param.put("applyBranch", applyBranch);
		}
		if (simpleCriteria.get("innerCode") != null) {
			String innerCode = (String) simpleCriteria.get("innerCode");
			param.put("innerCode", innerCode);
		}
		if (simpleCriteria.get("materialId") != null) {
			Integer materialId = (Integer) simpleCriteria.get("materialId");
			param.put("materialId", materialId);
		}
		if (simpleCriteria.get("payMethod") != null) {
			Integer payMethod = (Integer) simpleCriteria.get("payMethod");
			param.put("payMethod", payMethod);
		}
		if (simpleCriteria.get("auditState") != null) {
			Integer auditState = (Integer) simpleCriteria.get("auditState");
			param.put("auditState", auditState);
		}
		if (simpleCriteria.get("cancelState") != null) {
			Integer cancelState = (Integer) simpleCriteria.get("cancelState");
			param.put("cancelState", cancelState);
		}
		@SuppressWarnings("unchecked")
		List<String> etds = (List<String>) simpleCriteria.get("applyTime");
		if (etds != null && etds.size() > 1) {
			param.put("startTime", DateUtil.parseISODate(etds.get(0)));
			param.put("endTime", DateUtil.parseISODate(etds.get(1)));
		}

		List<IDynamicEntity> materialApplicationList = materialApplicationService.find(param);
		reEntity.setMain(materialApplicationList);
		return reEntity;

	}

	@SuppressWarnings("unused")
	private Map<String, Object> getSuccessMap() {
		Map<String, Object> success = new HashMap<String, Object>();
		success.put(MessageHelper.getMessage("t0000"), MessageHelper.getMessage("t0001"));
		return success;
	}

}

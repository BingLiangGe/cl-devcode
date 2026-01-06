/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.tms.material;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 物料申请审核
 *
 * @author wolf.lang
 */
@RestController
@RequestMapping("/material/applicationaudit")
public class MaterialApplicationAuditController {

	@Autowired
	IMaterialApplicationAuditService materialApplicationAuditService;

	@Autowired
	private IBranchService branchService;

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity findMaterialApplication(@RequestBody DynamicExchangeEntity entity) throws Exception {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> simpleCriteria = entity.getSimpleCriteria();

		String branchCodeStr = null;
		String startSenderTimeStr = null;
		Date startTime = null;
		String endSenderTimeStr = null;
		Date endTime = null;
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		if (simpleCriteria != null) {
			// 获得发车时间
			@SuppressWarnings("unchecked")
			List<String> applyTime = (List<String>) simpleCriteria.get("applyTime");
			if (CollectionUtils.isNotEmpty(applyTime)) {
				startSenderTimeStr = applyTime.get(0);
				if (StringUtils.isNotEmpty(startSenderTimeStr)) {
					startTime = DateUtil.parseISODate(startSenderTimeStr);
				}
				if (applyTime.size() > 1) {
					endSenderTimeStr = applyTime.get(1);
					if (StringUtils.isNotEmpty(endSenderTimeStr)) {
						endTime = DateUtil.parseISODate(endSenderTimeStr);
					}
				}
			}
			simpleCriteria.put("startTime", startTime);
			simpleCriteria.put("endTime", endTime);
			simpleCriteria.put("tenantId", tenantId);

			branchCodeStr = (String) simpleCriteria.get("applyBranch");
			List<String> branchCodes = new ArrayList<String>();
			if (StringUtils.isEmpty(branchCodeStr)) {// 当前登录人的网点即其子网点的编号
				List<Branch> subBranch = branchService.findBranchAndSubBranch(userSession.getBranchCode(), tenantId);// 如果没有输入网点，默认查询当前登录人所在的网点即其子网点的数据
				if (CollectionUtils.isNotEmpty(subBranch)) {
					for (int i = 0, len = subBranch.size(); i < len; i++) {
						branchCodes.add(subBranch.get(i).getBranchCode());
					}
				}
			} else {// 用户输入的网点号
				branchCodes.add(branchCodeStr);
			}
			simpleCriteria.put("branchCodes", branchCodes);

			result = materialApplicationAuditService.findMaterialApplication(simpleCriteria);
		}

		entity.setMain(result);
		return entity;
	}

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity updateMaterialApplication(@RequestBody DynamicExchangeEntity entity) throws Exception {
		// 从会话中获取租户信息
		UserSession userSession = UserSessionContext.getSessionContext();

		List<? extends IDynamicEntity> dataList = entity.getMain();

		Map<String, Object> extraInfo = entity.getExtraInfo();
		extraInfo.put("tenantId", userSession.getTenantId());
		extraInfo.put("userId", userSession.getUserId());
		extraInfo.put("updateBranchCode", userSession.getBranchCode());
		extraInfo.put("updateTime", new Date());
		materialApplicationAuditService.updateMaterialApplication(extraInfo, dataList);
		return entity;
	}
}

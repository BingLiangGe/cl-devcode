/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;

/**
 * 入库登记
 * 
 * @author Elvis.cai
 */
@RestController
@RequestMapping("/materialreceiptsadd")
public class MaterialReceiptsAddController {

	@Autowired
	private IMaterialReceiptsAddService materialReceiptsAdd;

	// 编号规则
	@Autowired
	private ISequenceRuleService sequenceRuleService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 
	 * 添加入库登记记录
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/savematerialreceipts", method = RequestMethod.POST)
	public DynamicExchangeEntity saveMaterialReceipts(@RequestBody DynamicExchangeEntity entity) {
		Map<String, Object> info = new HashMap<>();
		String flag = "true";
		// 登陆信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer userId = userSession.getUserId();

		try {
			if (entity.getMain().get(0).getValue("payState") == null) {
				entity.getMain().get(0).setValue("payState", 0);
			}
			flag = materialReceiptsAdd.save(tenantId, branchCode, userId, entity.getMain());
			String[] result = flag.split("_");
			if (result[0].equals("true")) {
				info.put("saveOk", true);
				info.put("sendInfo", "true_入库登记成功！");
			} else if (result[0].equals("repeat")) {
				info.put("saveOk", false);
				info.put("sendInfo", "repeat_不能保存重复的单号！_" + result[1]);
			} else {
				info.put("saveOk", false);
				info.put("sendInfo", "true_入库登记失败！");
			}
			entity.setExtraInfo(info);
		} catch (Exception e) {
			log.error("保存库存登记失败:", e);
			e.printStackTrace();
		}
		return entity;

	}

	/**
	 * 入库登记序号
	 *
	 * @return 发放序号
	 */
	@RequestMapping(value = "/getReceiptsNo", method = RequestMethod.POST)
	public String getReceiptsNo() {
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
			dispatchNo = sequenceRuleService.generateSeqRuleNumber(tenantId, "ma_materialreceipt_add", "receiptsno", dynamicEntity);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		}
		return dispatchNo;
	}

}

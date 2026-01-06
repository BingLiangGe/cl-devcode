/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 对网点的结果集进行加工处理
 *
 * @auther Terry.Zhong
 */
@Service("branchQueryTemplate")
public class BranchQueryTemplate extends AbstractQueryTemplate {

	@Override
	protected List<? extends IDynamicEntity> after(Integer tenantId, String boCode, String productCode, List<? extends IDynamicEntity> list)
			throws CLException, SQLException {
		for (IDynamicEntity dynamicEntity : list) {
			dynamicEntity.setValue("parentBranchOld", dynamicEntity.getValue("parentBranch"));
		}

		// 合并网点维护和网点参数设置数据 add by jerry.chen
		Map<String, Object> branchSettingParams = new HashMap<String, Object>();

		// 添加租户过滤条件
		branchSettingParams.put("tenantId", tenantId);
		String branchsetting = "pub_branchsetting";
		if (productCode.equals("DBMS")) {
			branchsetting = "d_pub_branchsetting";
		}

		List<IDynamicEntity> branchSettingEntities = dynamicEntityService.find(tenantId, branchsetting, branchSettingParams, true);
		if (branchSettingEntities != null && branchSettingEntities.size() > 0) {
			for (IDynamicEntity dynamicEntity : list) {
				for (IDynamicEntity branchSettingEntity : branchSettingEntities) {
					if (dynamicEntity.get("branchCode").equals(branchSettingEntity.get("branchCode"))) {
						dynamicEntity.setValue("dispatchRange", branchSettingEntity.getValue("dispatchRange"));
						dynamicEntity.setValue("isFreightCollect", branchSettingEntity.getValue("isFreightCollect"));
						dynamicEntity.setValue("isPaymentCollect", branchSettingEntity.getValue("isPaymentCollect"));
						dynamicEntity.setValue("paymentCollectLimit", branchSettingEntity.getValue("paymentCollectLimit"));
						dynamicEntity.setValue("stowageRights", branchSettingEntity.getValue("stowageRights"));
						dynamicEntity.setValue("defaultDestination", branchSettingEntity.getValue("defaultDestination"));
					}
				}
			}// End 合并网点维护和网点参数设置数据 add by jerry.chen
		}

		return list;
	}
}

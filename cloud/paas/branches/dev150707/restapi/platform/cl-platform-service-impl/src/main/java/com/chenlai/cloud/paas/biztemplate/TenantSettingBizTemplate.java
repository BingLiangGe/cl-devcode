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
import com.chenlai.cloud.paas.common.message.MessageHelper;

/**
 * 租户业务字段表
 *
 * @auther Terry.Zhong
 */
@Service("tenantSettingBizTemplate")
public class TenantSettingBizTemplate extends AbstractBizTemplate {

	@Override
	protected List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {
		// 某一租户只能有一条数据
		// 查询条件
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", tenantId);
		List<IDynamicEntity> arrays = this.dynamicEntityService.find(tenantId, boCode, paramsMap);

		// 记录数
		int count = 0;
		if (arrays != null && arrays.size() > 0) {
			count = arrays.size();
		}

		// 遍历数据集
		for (IDynamicEntity dynamicEntity : list) {
			if (dynamicEntity.inserted()) {
				count++;
			} else if (dynamicEntity.deleted()) {
				count--;
			}
		}

		if (count > 1) {
			throw new CLException("p1027", MessageHelper.getMessage("p1027"));
		}

		return list;
	}
}

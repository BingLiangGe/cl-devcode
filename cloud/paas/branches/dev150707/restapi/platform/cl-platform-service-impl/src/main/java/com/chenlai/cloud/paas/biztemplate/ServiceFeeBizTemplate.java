/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;

/**
 * 手续费业务对象基础资料保存前需要调用的业务方法
 *
 * @auther Terry.Zhong
 */
@Service("serviceFeeBizTemplate")
public class ServiceFeeBizTemplate extends AbstractBizTemplate {

	@Override
	protected List<? extends IDynamicEntity> process(Integer tenantId, String boCode, List<? extends IDynamicEntity> list) throws CLException,
			SQLException {
		// 某一租户某一财务中心只能有一条保费数据及一条货款数据
		// 查询条件
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", tenantId);
		List<IDynamicEntity> arrays = null;

		// 当前财务中心下保费或者货款的记录数
		Map<String, Integer> listMap = new HashMap<String, Integer>();

		// 遍历数据集
		for (IDynamicEntity dynamicEntity : list) {
			// 网点的编号
			String branchCode = dynamicEntity.getValue("branchCode");
			// 费用名称
			String feeCode = dynamicEntity.getValue("feeCode");

			paramsMap.put("branchCode", branchCode);
			paramsMap.put("feeCode", feeCode);

			// 从map中取出当前网点的记录数
			Integer count = listMap.get(branchCode + "_" + feeCode);
			if (count == null) {
				count = 0;
				arrays = this.dynamicEntityService.find(tenantId, boCode, paramsMap);
				if (arrays != null && arrays.size() > 0) {
					count = arrays.size();
				}
			}

			if (dynamicEntity.inserted()) {
				count++;
			} else if (dynamicEntity.deleted()) {
				count--;
			}

			listMap.put(branchCode + "_" + feeCode, count);
		}

		// 遍历map对象，如果存在记录数大于1的则表明数据重复
		Iterator<Entry<String, Integer>> iterator = listMap.entrySet().iterator();
		while (iterator.hasNext()) {
			Map.Entry<String, Integer> entry = iterator.next();
			Integer value = entry.getValue();
			if (value > 1) {
				throw new CLException("p1026", MessageHelper.getMessage("p1026"));
			}
		}

		return list;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 物料申请审核实现类
 * 
 * @author wolf.lang
 */
@Service("materialApplicationAuditService")
public class MaterialApplicationAuditServiceImpl implements IMaterialApplicationAuditService {

	@Autowired
	private IMaterialApplicationAuditDao materialApplicationAuditDao;

	@Override
	public List<IDynamicEntity> findMaterialApplication(Map<String, Object> simpleCriteria) {
		List<IDynamicEntity> datas = materialApplicationAuditDao.findMaterialApplication(simpleCriteria);
		return datas;
	}

	@Override
	public void updateMaterialApplication(Map<String, Object> extraInfo, List<? extends IDynamicEntity> dataList) {
		for (IDynamicEntity dynamicEntity : dataList) {
			extraInfo.put("applicationId", dynamicEntity.getValue("applicationId"));
			extraInfo.put("payMethod", dynamicEntity.getValue("payMethod"));
			extraInfo.put("shouldPay", dynamicEntity.getValue("shouldPay"));
			materialApplicationAuditDao.updateMaterialApplication(extraInfo);
		}
	}

}

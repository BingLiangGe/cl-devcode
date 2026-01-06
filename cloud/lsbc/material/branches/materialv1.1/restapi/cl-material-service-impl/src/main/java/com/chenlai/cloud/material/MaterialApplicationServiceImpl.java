/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 物料申购接口实现类
 * 
 * @author vincent.deng
 */

@Service("materialApplicationService")
public class MaterialApplicationServiceImpl implements IMaterialApplicationService {

	@Autowired
	private IMaterialApplicationDao materialApplicationDao;

	@Override
	public boolean saveMaterialApplication(Integer tenantId, Integer userId, String branchCode, List<? extends IDynamicEntity> datas,
			Map<String, Object> extraInfo) {

		for (IDynamicEntity entity : datas) {
			entity.put("tenantId", tenantId);
			entity.put("applicant", userId);
			entity.put("applyBranch", branchCode);
			entity.put("applyTime", new Date());
			entity.put("applicationNo", extraInfo.get("applicationNo"));
			entity.put("payMethod", extraInfo.get("payMethod"));
			materialApplicationDao.insert(entity);
		}
		return true;
	}

	@Override
	public List<IDynamicEntity> find(Map<String, Object> param) {
		List<IDynamicEntity> datas = materialApplicationDao.find(param);
		for (int i = 0, len = datas.size(); i < len; i++) {
			Map<String, Object> entity = datas.get(i);
			if ((Integer) entity.get("auditState") == 1) {
				entity.put("auditState", new Boolean(true));
			} else {
				entity.put("auditState", new Boolean(false));
			}
			if ((Integer) entity.get("cancelState") == 1) {
				entity.put("cancelState", new Boolean(true));
			} else {
				entity.put("cancelState", new Boolean(false));
			}
		}
		return datas;
	}
}

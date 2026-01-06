/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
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
	public boolean saveMaterialApplication(Integer tenantId, Integer userId, String branchCode, DynamicExchangeEntity entity) {

		List<? extends IDynamicEntity> entities = entity.getMain();
		if (entities == null || entities.size() == 0) {
			return false;
		}

		// 判断
		for (IDynamicEntity iDynamicEntity : entities) {
			// 新增
			if (iDynamicEntity.inserted()) {
				iDynamicEntity.put("tenantId", tenantId);
				iDynamicEntity.put("userId", userId);
				iDynamicEntity.put("branchCode", branchCode);
				iDynamicEntity.put("applyTime", new Date());

				materialApplicationDao.save(iDynamicEntity);
			}
			// 更新
			if (iDynamicEntity.updated()) {
				materialApplicationDao.update(iDynamicEntity);
			}
			// 删除
			if (iDynamicEntity.deleted()) {
				materialApplicationDao.delete(iDynamicEntity);
			}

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

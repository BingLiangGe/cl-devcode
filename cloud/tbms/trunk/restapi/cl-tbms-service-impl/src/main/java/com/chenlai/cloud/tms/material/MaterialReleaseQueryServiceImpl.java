/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 物料发放查询
 * 
 * @author Elvis
 */
@Service("materialReleaseQueryService")
public class MaterialReleaseQueryServiceImpl implements IMaterialReleaseQueryService {
	@Autowired
	private IMaterialReleaseDao materialReleaseDao;

	@Override
	public List<MaterialRelease> findMaRelease(MaterialRelease materialRelease) {
		List<MaterialRelease> result = null;
		try {
			result = materialReleaseDao.findMaRelease(materialRelease);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean delete(Integer tenantId, String releaseNo, String operateBranch, List<? extends IDynamicEntity> main) throws Exception {
		boolean flag = false;
		try {
			// 更新库存
			materialReleaseDao.updateMaStockById(main.get(0));
			// 根据租户Id及单号删除
			materialReleaseDao.deleteMaRelease(tenantId, releaseNo, operateBranch);
			flag = true;
		} catch (Exception e) {
			flag = false;
			e.printStackTrace();
		}
		return flag;
	}

}

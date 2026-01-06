/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 物料申购查询service实现类
 * 
 * @author hardy.cui
 */
@Service("materialApplicationQueryService")
public class MaterialApplicationQueryServiceImpl implements IMaterialApplicationQueryService {

	@Autowired
	private IMaterialApplicationQueryDao materialApplicationQueryDao;

	/**
	 * 
	 * 物料申购查询
	 *
	 * @param tenantId 租户ID
	 * @param simpleCriteriaMap 查询条件
	 * @return
	 */
	@Override
	public List<MaterialApplication> findMaterialApplications(Integer tenantId, String applyBranch, Integer materialId, Integer payMethod,
			Integer auditState, Date applyTimeStart, Date applyTimeEnd) {
		return materialApplicationQueryDao.findMaterialApplications(tenantId, applyBranch, materialId, payMethod, auditState, applyTimeStart,
				applyTimeEnd);
	}

	/**
	 * 
	 * 物料申购数据保存
	 *
	 * @param main 物料申购数据集
	 * @return
	 */
	@Override
	public void saveMaterialApplications(List<MaterialApplication> main) {
		List<MaterialApplication> updateList = ChangedEntitySplitter.getUpdatedEntity(main);
		List<MaterialApplication> deleteList = ChangedEntitySplitter.getDeletedEntity(main);
		if (updateList != null && updateList.size() > 0) {
			for (MaterialApplication materialApplication : updateList) {
				if (materialApplication.getTenantId() == null || materialApplication.getApplicationId() == null) {
					throw new CLException("b3002");
				}
				this.update(materialApplication);
			}
		}
		if (deleteList != null && deleteList.size() > 0) {
			for (MaterialApplication materialApplication : deleteList) {
				if (materialApplication.getTenantId() == null || materialApplication.getApplicationId() == null) {
					throw new CLException("b3002");
				}
				this.delete(materialApplication.getTenantId(), materialApplication.getApplicationId());
			}
		}
	}

	/**
	 * 
	 * 物料申购数据修改
	 *
	 * @param materialApplication 物料申购数据
	 */
	@Override
	public void update(MaterialApplication materialApplication) {
		materialApplicationQueryDao.update(materialApplication);
	}

	/**
	 * 
	 * 物料申购数据删除
	 *
	 * @param tenantId 租户ID
	 * @param applicationId 申购ID
	 */
	@Override
	public void delete(Integer tenantId, Integer applicationId) {
		materialApplicationQueryDao.delete(tenantId, applicationId);
	}
}

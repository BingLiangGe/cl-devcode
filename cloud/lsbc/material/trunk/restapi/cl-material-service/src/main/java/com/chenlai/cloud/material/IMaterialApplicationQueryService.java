/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.Date;
import java.util.List;

/**
 * 物料申购查询service
 * 
 * @author hardy.cui
 */
public interface IMaterialApplicationQueryService {

	/**
	 * 
	 * 物料申购查询
	 *
	 * @param tenantId 租户ID
	 * @param applyBranch 申购网点
	 * @param materialId 物料ID
	 * @param payMethod 支付ID
	 * @param auditState 审核状态
	 * @param applyTimeStart 申购起始时间
	 * @param applyTimeEnd 申购结束时间
	 * @return
	 */
	List<MaterialApplication> findMaterialApplications(Integer tenantId, String applyBranch, Integer materialId, Integer payMethod,
			Integer auditState, Date applyTimeStart, Date applyTimeEnd);

	/**
	 * 
	 * 物料申购数据保存
	 *
	 * @param main 物料申购数据集
	 */
	void saveMaterialApplications(List<MaterialApplication> main);

	/**
	 * 
	 * 物料申购数据修改
	 *
	 * @param materialApplication 物料申购数据
	 */
	void update(MaterialApplication materialApplication);

	/**
	 * 
	 * 物料申购数据删除
	 *
	 * @param tenantId 租户ID
	 * @param applicationId 申购ID
	 */
	void delete(Integer tenantId, Integer applicationId);
}

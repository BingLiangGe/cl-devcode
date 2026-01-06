/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

/**
 * 物料申购查询Dao
 * 
 * @author hardy.cui
 */
public interface IMaterialApplicationQueryDao extends IMaterialMarker {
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
	List<MaterialApplication> findMaterialApplications(@Param("tenantId") Integer tenantId, @Param("applyBranch") String applyBranch,
			@Param("materialId") Integer materialId, @Param("payMethod") Integer payMethod, @Param("auditState") Integer auditState,
			@Param("applyTimeStart") Date applyTimeStart, @Param("applyTimeEnd") Date applyTimeEnd);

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
	void delete(@Param("tenantId") Integer tenantId, @Param("applicationId") Integer applicationId);
}

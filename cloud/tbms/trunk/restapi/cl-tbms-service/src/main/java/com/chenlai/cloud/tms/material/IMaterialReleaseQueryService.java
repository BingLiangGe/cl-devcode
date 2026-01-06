/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 物料发放查询
 * 
 * @author Elvis.cai
 */
public interface IMaterialReleaseQueryService {

	/**
	 * 
	 * 查询物料发放
	 *
	 * @param materialRelease 查询数据对象
	 * @return
	 */
	List<MaterialRelease> findMaRelease(MaterialRelease materialRelease);

	/**
	 * 
	 * 删除物料发放记录
	 *
	 * @param tenantId 租户ID
	 * @param releaseNo 发放流水号
	 * @param operateBranch 操作网点
	 * @return
	 * @throws Exception
	 */
	boolean delete(Integer tenantId, String releaseNo, String operateBranch, List<? extends IDynamicEntity> main) throws Exception;

}

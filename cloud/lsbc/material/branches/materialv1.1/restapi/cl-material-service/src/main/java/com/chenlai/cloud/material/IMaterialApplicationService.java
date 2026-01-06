/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.material;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 物料申购接口
 * 
 * @author vincent.deng
 */
public interface IMaterialApplicationService {

	/**
	 * 保存物料申购 （包含：新增，修改，删除）
	 * 
	 * @param tenantId 租户ID
	 * @param userId 用户ID
	 * @param branchCode 网点编码
	 * @param datas 页面提交的数据
	 * @param extraInfo 其他数据
	 */
	boolean saveMaterialApplication(Integer tenantId, Integer userId, String branchCode, List<? extends IDynamicEntity> datas,
			Map<String, Object> extraInfo);

	/**
	 * 查找物料申购
	 * 
	 * @param param
	 * @return List<IDynamicEntity>
	 */
	List<IDynamicEntity> find(Map<String, Object> param);

}

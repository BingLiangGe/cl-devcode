/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.orderimport;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 订单导入service
 * 
 * @author abin.ge
 */
public interface IOrderImportDataService {

	/**
	 * 导入运单信息Excel
	 * 
	 * @param tenantId 租户ID
	 * @param importId 导入模版ID
	 * @param keyBoCode 用于主键验证的bocode
	 * @param filePath Excel的路径
	 *
	 * @return 返回数据List
	 * @throws Exception
	 */
	public List<DynamicEntity> importStockOutOrder(InputStream in, String fileName, Integer tenantId, Integer importId, String boCode,
			String keyBoCode) throws Exception;

	/**
	 * 查询匹配项目模版
	 *
	 * @param params 包含查询条件的map [tenantId:租户ID,boCode:业务对象编码]
	 * @return
	 */
	public List<IDynamicEntity> findBizfieldMetaList(Map<String, Object> params);
}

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
	 * @param excelHeader excel数据列名称列表
	 * @param tenantId 租户ID
	 * @param importId 导入模版ID
	 * @param filePath Excel的路径
	 * @return 返回数据List
	 * @throws Exception
	 */
	public List<DynamicEntity> importStockOutOrder(List<String> excelHeader, List<Map<String, Object>> dataMap, Integer tenantId, Integer importId,
			String boCode) throws Exception;

	/**
	 * 查询匹配项目模版
	 *
	 * @param params 包含查询条件的map [tenantId:租户ID,boCode:业务对象编码]
	 * @return
	 */
	public List<IDynamicEntity> findBizfieldMetaList(Map<String, Object> params);

	/**
	 * 
	 * DMS签收数据导入
	 *
	 * @author infi.wang 2015-09-21
	 * @param inputStream excel文件数据
	 * @param fileName 文件路径
	 * @param tenantId 租户id
	 * @param importId 导入租户租户id
	 * @param boCode 业务编码
	 * @param keyBoCode 主键约束的业务编码
	 * @return 返回验证后的数据集
	 * @throws Exception 异常抛出
	 */
	public List<DynamicEntity> importSignBill(InputStream inputStream, String fileName, Integer tenantId, Integer importId, String boCode,
			String keyBoCode) throws Exception;

	/**
	 * 最简洁的导入功能,效率高。 只会对导入的表头进行验证，其它是数据验证一律取消
	 * 
	 * @param tenantId 租户ID
	 * @param importId 导入模版ID
	 * @param keyBoCode 用于主键验证的bocode
	 * @param filePath Excel的路径
	 *
	 * @return 返回数据List
	 * @throws Exception
	 */
	public List<DynamicEntity> importSimple(InputStream in, String fileName, Integer tenantId, Integer importId, String boCode, String keyBoCode)
			throws Exception;

	/**
	 * 
	 * 查询模板id
	 *
	 * @param tenantId 租户id
	 * @param boCode 业务编码
	 * @param addfield0 辅助条件一
	 * @param addfield1 辅助条件一
	 * @param addfield2 辅助条件一
	 * @author infi.wang 2015-10-10
	 * @return 模板id
	 */
	public Integer findImportId(Integer tenantId, String boCode, String addfield0, String addfield1, String addfield2);
}

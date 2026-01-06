/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.io.InputStream;
import java.sql.SQLException;
import java.util.List;

import com.chenlai.cloud.paas.bizobject.entity.ViewBizFieldMeta;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.tms.customer.entity.Customer;

/**
 * 运单导入设置接口
 *
 * @author wolf.lang
 */
public interface IOrderImportSetService {

	/**
	 *
	 * 保存导入模版
	 *
	 * @param customerId 用户id
	 * @param orderType 模版类型（1.订单 2.运单）
	 * @param tableData 页面DBTable中的数据
	 * @throws SQLException
	 */
	public void saveImportTemplate(Integer customerId, Integer orderType, Integer tenantId, Integer userId, List<? extends IDynamicEntity> tableData)
			throws SQLException;

	/**
	 * 查询模版
	 *
	 * @param customerId
	 * @param orderType
	 * @param tenantId
	 * @return
	 * @throws SQLException
	 */
	public List<OrderImportSet> findTemplateList(String customerId, String orderType, Integer tenantId) throws SQLException;

	/**
	 * 根据登录用户的网点号查询客户列表
	 *
	 * @param user Session中的当前登录人
	 * @return
	 */
	public List<Customer> findCustomers(SessionUser user);

	/**
	 * 运单导入时，查询出用户的导入模版
	 *
	 * @param tenantId 租户Id
	 * @param customerId 客户Id
	 * @return
	 */
	public List<OrderImportSet> findWaybillImportTemplate(Integer tenantId, Integer customerId);

	/**
	 * 创建动态表格列
	 *
	 * @param tenantId
	 * @param customerId
	 * @param showErrorMsg true:表头显示错误信息 false:表头不显示错误信息
	 * @return
	 */
	public List<ViewBizFieldMeta> createWaybillDS(Integer tenantId, Integer customerId, boolean showErrorMsg);

	/**
	 *
	 * 导入模版
	 *
	 * @param orderType
	 * @param customerId
	 *
	 * @param filePath 需要解析的Excel的文件路径
	 * @param integer
	 * @return
	 */
	public boolean importTemplate(String fileName, InputStream in, Integer tenantId, String customerId, String orderType);

	/**
	 * 导入运单信息Excel
	 *
	 * @param filePath Excel的路径
	 * @param tenantId
	 * @param customerId
	 * @param branchCode
	 * @return 返回数据List
	 * @throws Exception
	 */
	public List<DynamicEntity> importWayBill(InputStream in, String fileName, Integer tenantId, Integer customerId, String branchCode)
			throws Exception;

	/**
	 * 导入运单信息Excel
	 *
	 * @param filePath Excel的路径
	 * @param tenantId
	 * @param customerId
	 * @return 返回数据List
	 */
	public List<DynamicEntity> importWayBill(String filePath, Integer tenantId, Integer customerId);

	public DynamicExchangeEntity match(DynamicExchangeEntity entity, Integer customerId, String orderType, Integer tenantId) throws SQLException;

	public DynamicExchangeEntity findExcelHead(DynamicExchangeEntity entity, Integer tenantId, Integer customerId, String orderType);

}

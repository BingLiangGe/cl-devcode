/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.backpaid;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 回付管理接口
 *
 * @author wolf.lang
 */
public interface IBackPaidService {

	/**
	 * 查询回付单列表
	 *
	 * @param tenantId 租户id
	 * @param branchCode 当前登录网点
	 * @param customerName 客户名称
	 * @param verifyState 核消状态
	 * @param cancelTimeStart 核消时间start
	 * @param cancelTimeEnd 核消时间end
	 * @param createTimeStart 创建时间start
	 * @param createTimeEnd 创建时间end
	 * @return
	 */
	List<IDynamicEntity> findBackPaidList(Integer tenantId, String branchCode, String customerName, String verifyState, Date cancelTimeStart,
			Date cancelTimeEnd, Date createTimeStart, Date createTimeEnd);

	/**
	 * 核销提交
	 *
	 * @param main 提交的数据集
	 * @param userId 当前登录人id
	 * @param branchCode 当前登录网点
	 * @param hasDiff 是否存在金额差异
	 */
	void verifySubmit(List<? extends IDynamicEntity> main, Integer userId, String branchCode, Object hasDiff);

	/**
	 * 强制核销提交
	 *
	 * @param main 提交的数据集
	 * @param userId 当前登录人id
	 * @param branchCode 当前登录网点
	 */
	void forceVerifySubmit(List<? extends IDynamicEntity> main, Integer userId, String branchCode);

	/**
	 * 查询运单信息
	 *
	 * @param tenantId 租户id
	 * @param innerCode 内部编码
	 * @param billNo 单号（运单号，回单号）
	 * @param queryType 单号的标记（1：回单，2：运单）
	 * @param customerName 客户名称
	 * @param sendTimeStart 寄件时间的区间下界
	 * @param sendTimeEnd 寄件时间的区间上界
	 * @return
	 */
	List<? extends IDynamicEntity> findWaybills(Integer tenantId, String innerCode, String billNo, String queryType, String customerName,
			Date sendTimeStart, Date sendTimeEnd);

	/**
	 * 创建回付清单记录
	 *
	 * @param main dataset数据
	 * @param tenantId 租户id
	 * @param userId 用户id
	 * @param branchCode 网点编号
	 * @return
	 */
	Map<String, Object> createBackPaidList(List<? extends IDynamicEntity> main, Integer tenantId, Integer userId, String branchCode);

	/**
	 * 回付现金收入确认
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点
	 * @param customerName 寄件客户
	 * @param backPaidListNo 回付清单号
	 * @param verifyState 核销状态
	 * @param createTimeStart 产生时间上区间
	 * @param createTimeEnd 产生时间下区间
	 * @return
	 */
	List<IDynamicEntity> findBackPaidCash(Integer tenantId, String branchCode, String customerName, String backPaidListNo, String verifyState,
			Date createTimeStart, Date createTimeEnd);

	/**
	 * 根据租户ID与操作网点查询收款单
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点
	 * @return
	 */
	List<IDynamicEntity> findCollectOrder(Integer tenantId, String branchCode, Integer collectType);

	/**
	 * 根据租户ID、操作网点查询寄件客户去重复
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点
	 * @return
	 */
	List<IDynamicEntity> findBackPaidListTheName(Integer tenantId, String branchCode);

	/**
	 * 根据租户ID、操作网点查询回付清单号去重复
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点
	 * @return
	 */
	List<IDynamicEntity> findBackPaidListTheNo(Integer tenantId, String branchCode);

	/**
	 * 根据租户ID与回付清单号查询对应的运单号然后根据运单号查询运单明细
	 *
	 * @param tenantId 租户ID
	 * @param backPaidListNo 回付清单号
	 * @return
	 */
	List<WayBill> findBackPaidDetailByNo(Integer tenantId, String backPaidListNo) throws SQLException;

	/**
	 * 根据租户ID、操作网点、单号查询收款信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点
	 * @param collectType 收款单表的收入种类
	 * @param billNo 单号
	 * @return
	 * @throws SQLException
	 */
	List<IDynamicEntity> findCollectOrderByBillNO(Integer tenantId, String branchCode, Integer collectType, String billNo) throws SQLException;

	/**
	 * 新增收款单
	 *
	 * @param main 提交的数据
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点
	 * @param StaffId 操作员（登录者的员工ID）
	 * @param collectType 收款单表的收入种类
	 * @param confirmType 网点现金收支确认表的确认类型
	 * @throws SQLException
	 */
	void collectOrderSubmit(List<? extends IDynamicEntity> main, Integer tenantId, String branchCode, Integer staffId, Integer collectType,
			Integer confirmType) throws Exception;

	/**
	 * 查询回付单修改的list
	 *
	 * @param tenantId 租户id
	 * @param branchCode 操作网点
	 * @param customerName 客户名称
	 * @param backPaidListNo 回付清单号
	 * @param createTimeStart 寄件时间上界
	 * @param createTimeEnd 寄件时间下界
	 * @return
	 */
	List<? extends IDynamicEntity> findBackPaidModifyList(Integer tenantId, String branchCode, String customerName, String backPaidListNo,
			Date createTimeStart, Date createTimeEnd);

	/**
	 * 删除detail表的 信息
	 *
	 * @param tenantId 租户id
	 * @param branchCode 网点编号
	 * @param backPaidListNo 回付清单号
	 * @param wayBillNo 运单号
	 * @param backPaidMount 回付金额
	 * @return
	 */
	Map<String, Object> deleteWayBill(Integer tenantId, String branchCode, String backPaidListNo, String wayBillNo, Double backPaidMount);

	/**
	 * 添加detail表的数据
	 *
	 * @param tenantId 租户id
	 * @param branchCode 网点编号
	 * @param backPaidListNo 回付清单号
	 * @param waybillData 运单数据
	 * @return
	 */
	Map<String, Object> addWayBill(Integer tenantId, String branchCode, String backPaidListNo, List<WayBill> waybillData);

	/**
	 * 查询收款信息
	 *
	 * @param tenantId 租户id
	 * @param backPaidListNo 回付清单单号
	 * @param backPaidListId 回付清单ID
	 * @return
	 */
	public List<IDynamicEntity> findCollector(Integer tenantId, String backPaidListNo, Integer backPaidListId);

	/**
	 * 修改回付清单的实收金额
	 *
	 * @param tenantId -租户ID
	 * @param backPaidListId -回付单ID
	 * @param paidAmount -实收金额
	 */
	public void updatePaidAmount(Integer tenantId, Integer backPaidListId, Double paidAmount);

	/**
	 * 获取
	 *
	 * @param entity
	 * @return
	 */
	public Map<String, Object> findBackPaid(IDynamicEntity entity);

	/**
	 * 修改未核销月结单金额
	 *
	 * @param params
	 */
	public void calculateUnVerifyPaidAmount(Map<String, Object> params);
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.cashinoutconfirm;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.sign.Sign;
import com.chenlai.cloud.tms.waybill.WayBill;

/**
 * 网点现金收支确认表Service接口
 *
 * @author Lance.Lin
 */
public interface ICashInoutConfirmService {

	/**
	 * 现金支出查找
	 *
	 * @param
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findExpendDelivery(int outType, String sureType, String branchCodeStr, Integer tenantId, Date startReceiveTime,
			Date endReceiveerTime);

	/**
	 * 保存现金收支列表数据
	 *
	 * @param cashInoutConfirmList 传入现金收支集合参数
	 * @return
	 * @throws Exception
	 */
	public boolean save(List<CashInoutConfirm> cashInoutConfirmList) throws Exception;

	/**
	 * 网点费用登记查询
	 *
	 * @param cashInoutConfirm 查询参数
	 * @return
	 * @throws Exception
	 */
	public List<CashInoutConfirm> queryCash(CashInoutConfirm cashInoutConfirm) throws Exception;

	/**
	 * 网点费用登记保存
	 *
	 * @param cashInoutConfirmList 网点登记费用参数
	 * @return
	 * @throws Exception
	 */
	public boolean saveCash(List<CashInoutConfirm> cashInoutConfirmList) throws Exception;

	/**
	 * 根据ID查询网点费用登记记录
	 *
	 * @param confirmId 记录ID
	 * @return
	 * @throws SQLException
	 */
	public CashInoutConfirm findCashInOutConfirmById(Integer confirmId) throws SQLException;

	/**
	 * 现金收支的数据添加
	 *
	 * @param cashInoutConfirm 传入对象参数
	 */
	public void insert(CashInoutConfirm cashInoutConfirm) throws Exception;

	/**
	 * 根据确认类型与运单号判断数据是否唯一
	 *
	 * @param tenantId 租户ID
	 * @param confirmType 确认类型
	 * @param billNo 单号
	 * @return
	 */
	public boolean exists(Integer tenantId, Integer confirmType, String billNo) throws Exception;

	/**
	 * 保存
	 *
	 * @param ConfirmList
	 *
	 * @return boolean
	 */
	public boolean saveConfirmList(List<CashInoutConfirm> ConfirmList, String branchCode, Integer tenantId) throws Exception;

	/**
	 * 查询签收表信息
	 *
	 * @throws Exception
	 */
	public List<Sign> findSign(Sign sign) throws Exception;

	/**
	 * 接货现金支出费用明细
	 *
	 * @param
	 */
	public List<IDynamicEntity> findfee(int outfeeType, Integer tenantId, String outBillNo) throws Exception;

	/**
	 * 查询现金支付
	 *
	 * @param confirmType
	 * @param queryWayBill
	 * @return
	 * @throws Exception
	 */
	public List<IDynamicEntity> findTopayCash(Integer confirmType, WayBill queryWayBill) throws Exception;

	/**
	 * 查询收入确认
	 *
	 * @param confirmType
	 * @param queryWayBill
	 * @return
	 * @throws Exception
	 */
	public List<IDynamicEntity> findCash(Integer confirmType, WayBill queryWayBill) throws Exception;

	/**
	 * 查询 已确认的 支出 编号
	 *
	 * @param deliveryNo
	 * @param confirmType
	 * @param branchCode tenantId
	 * @return List<IDynamicEntity>
	 * @throws Exception
	 */
	public List<IDynamicEntity> findDeliveryNo(String deliveryNo, Integer confirmType, String branchCode, Integer tenantId);
}

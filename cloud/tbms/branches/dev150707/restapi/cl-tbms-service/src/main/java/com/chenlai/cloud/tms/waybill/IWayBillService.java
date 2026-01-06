/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.customer.Customer;
import com.chenlai.cloud.tms.stock.Stock;

/**
 * 运单信息Service接口
 *
 * @author Lance.Lin
 */
public interface IWayBillService {

	/**
	 * 已入库状态
	 */
	static final int WAYBILL_STATE_ON_STOCKIN = 10;

	/**
	 * 运输中状态
	 */
	static final int WAYBILL_STATE_ON_TRANSIT = 20;

	/**
	 * 短驳中状态
	 */
	static final int WAYBILL_STATE_ON_SHORTSTOWAGE = 30;

	/**
	 * 配送中状态
	 */
	static final int WAYBILL_STATE_ON_DELIVERY = 40;

	/**
	 * 已签收状态
	 */
	static final int WAYBILL_STATE_ON_SIGNED = 50;

	/**
	 * 运单信息查询
	 *
	 * @param waybill 对象参数的传入
	 * @return List<WayBill> 返回一个集合
	 */
	public List<WayBill> findWayBill(WayBill waybill, Stock stock);

	/**
	 * 根据租户ID查询未提货的运单列表
	 *
	 * @param tenantId 租户ID
	 * @param dispatchNo 出车编号
	 * @param branchCode 操作网点编码
	 * @return
	 */
	public List<WayBill> findWayBill(Integer tenantId, String dispatchNo, String branchCode) throws SQLException;

	/**
	 * 根据租户ID与运单编号（在派车明细表中对应的是单据编号）查询运单列表
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单编号
	 * @return 运单列表
	 */
	public List<WayBill> findWayBillNo(Integer tenantId, String wayBillNo) throws SQLException;

	/**
	 * 根据运单编号查询运单信息、货物明细及费用信息
	 *
	 * @param tenantId 租户ID
	 * @param waybillNo 运单编号
	 * @param wayBillCode 运单业务对象编码
	 * @param goodsCode 运单货物业务对象编码
	 * @param feeCode 运单费用业务对象编码
	 * @return
	 * @throws SQLException
	 */
	public DynamicExchangeEntity findWayBill(Integer tenantId, String waybillNo, String wayBillCode, String goodsCode, String feeCode)
			throws SQLException;

	/**
	 * 保存运单的信息
	 *
	 * @param tenantId 租户ID
	 * @param userId 操作用户ID
	 * @param branchCode 操作网点编码
	 * @param wayBillCode 运单业务对象编码
	 * @param goodsCode 运单货物业务对象编码
	 * @param feeCode 运单费用业务对象编码
	 * @param childBillCode 子单号业务对象编码
	 * @param customerCode 客户业务对象编码
	 * @param sendSms 是否发送提货短信 0:不发送 1:发送
	 * @param entity 动态数据集
	 * @return
	 */
	public boolean saveWayBill(Integer tenantId, String userCode, Integer userId, String branchCode, String wayBillCode, String goodsCode,
			String feeCode, String childBillCode, String customerCode, String sendSms, DynamicExchangeEntity entity, Integer warnstatus,
			String branchName) throws CLException, SQLException;

	/**
	 * 保存运单费用信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点编码
	 * @param waybillNo 运单编号
	 * @param feeCode 运单费用业务对象编码
	 * @param entities 运单费用动态实体集
	 * @return
	 * @throws SQLException
	 */
	public Map<String, Object> saveWayBillFee(Integer tenantId, String branchCode, String waybillNo, String feeCode,
			List<? extends IDynamicEntity> entities) throws SQLException;

	/**
	 * 保存运单货物明细信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点编码
	 * @param waybillNo 运单编号
	 * @param goodsCode 货物明细业务对象编码
	 * @param entities 运单货物明细动态实体集
	 * @return
	 * @throws SQLException
	 */
	public Map<String, Object> saveWayBillGoods(Integer tenantId, String branchCode, String waybillNo, String goodsCode,
			List<? extends IDynamicEntity> entities) throws SQLException;

	/**
	 * 新增运单的库存信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点编码
	 * @param waybillNo 运单编号
	 * @param entities 运单货物明细动态实体集
	 * @return
	 * @throws SQLException
	 */
	public boolean saveStock(Integer tenantId, String branchCode, String waybillNo, List<? extends IDynamicEntity> entities) throws SQLException;

	/**
	 * 检测客户的额度是否已经达到最大额度
	 *
	 * @param tenantId 租户ID
	 * @param bocode 客户业务对象编码
	 * @param customerId 记录ID
	 * @param amount 运单交易额
	 * @throws CLException
	 * @throws SQLException
	 */
	public void checkCustomerQuota(Integer tenantId, String bocode, Integer customerId, Double amount) throws CLException, SQLException;

	/**
	 * 检测租户的单号规则是否符合要求
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单编号
	 * @return false: 单号不满足要求 true: 单号满足要求
	 * @throws SQLException
	 */
	public boolean checkWayBillNo(Integer tenantId, String wayBillNo) throws SQLException;

	/**
	 * 检测当前收货方式是否需要上门取货
	 *
	 * @param tenantId 租户ID
	 * @param bocode 收货方式业务对象编码
	 * @param pickupMethodId 记录ID
	 * @return 需要接货：1-需接货； 0-无需接货
	 * @throws SQLException
	 */
	public String findPickupMethodState(Integer tenantId, String bocode, Integer pickupMethodId) throws SQLException;

	/**
	 * 保存运单货物明细信息里面的子单号
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点编码
	 * @param waybillNo 运单编号
	 * @param childBillCode 子单号业务对象编码
	 * @param waybillGoods 运单货物明细动态实体集
	 * @return
	 * @throws SQLException
	 */
	public boolean saveChildBill(Integer tenantId, String branchCode, String waybillNo, String childBillCode,
			List<? extends IDynamicEntity> waybillGoods) throws CLException, SQLException;

	/**
	 * 保存运单界面上的客户信息
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 操作网点编码
	 * @param boCode 客户业务对象编码
	 * @param confirm 重名情况下是否确认 0:未确认 1:已确认
	 * @param customer 保存的客户数据
	 * @return
	 */
	public boolean saveCustom(Integer tenantId, String branchCode, String boCode, Integer confirm, Customer customer) throws CLException,
			SQLException;

	/**
	 * 创建运单的提货密码并发送到用户手机上
	 *
	 * @param waybillNo 运单编号
	 * @param telephone 手机号码
	 * @return 提货短信内容
	 * @throws SQLException
	 */
	public String sendWayBillDeliveryCode(String waybillNo, String telephone) throws SQLException;

	/**
	 * 运单信息查询
	 *
	 * @param tenantId waybillno 租户ID，运单号参数的传入
	 * @return List<WayBill> 返回一个集合
	 */
	public List<WayBill> findWayBill(int tenantId, String waybillno);

	/**
	 * 保存导入的运单
	 *
	 * @param tenantId
	 * @param userId
	 * @param branchCode
	 * @param wayBillCode
	 * @param goodsCode
	 * @param feeCode
	 * @param childBillCode
	 * @param sendSms
	 * @param entity
	 */
	public boolean saveImportWayBill(Integer tenantId, Integer userId, String branchCode, String wayBillCode, String goodsCode, String feeCode,
			String childBillCode, String sendSms, DynamicExchangeEntity entity) throws SQLException;

	/**
	 * 更改运单状态
	 *
	 * @param tenantId - 租户ID
	 * @param wayBillNo - 运单编号
	 * @param state - 运单状态
	 */
	public void updateWayBillState(Integer tenantId, String branchCode, String wayBillNo, Integer state);

	/**
	 * 更改运单提货状态
	 *
	 * @param tenantId - 租户ID
	 * @param wayBillNo - 运单编号
	 * @param pickupState - 提货状态： 0—未接货； 1—已接货； 9—无需接货
	 */
	public void updateWayBillPickupState(Integer tenantId, String wayBillNo, Integer pickupState);

	/**
	 * 保存项目属性设置
	 *
	 * @param tenantId - 租户ID
	 * @param userId - 用户ID
	 * @param setlist
	 */
	public void savewayBillSet(int tenantId, String userId, List<Map<String, Object>> setlist);

	/**
	 * 查找已保存项目属性设置
	 *
	 * @param tenantId - 租户ID
	 * @param userId - 用户ID
	 */
	public List<IDynamicEntity> findWayBillSet(int tenantId, String userId);

	/**
	 * 查找属性字段
	 *
	 * @param tenantId - 租户ID
	 * @param businessType
	 * @param boCode
	 */
	public List<IDynamicEntity> findBizConfig(Integer tenantId, int businessType, String boCode);

	/**
	 * 查询运单集合
	 *
	 * @param tenantId 租户id
	 * @param waybillNos 运单号的list
	 * @return
	 */
	public List<IDynamicEntity> findWayBills(Integer tenantId, List<String> waybillNos);

	/**
	 * 查找运单
	 *
	 * @param wayBill - 运单对象传入
	 * @return List<WayBill> - 运单集合
	 */
	public List<WayBill> findWayBills(WayBill wayBill);

	/**
	 * 查找运单，branchCod字段不是必须的
	 *
	 * @param wayBill
	 * @return
	 */
	public List<WayBill> findWayBillWithBranchCode(WayBill wayBill);

	/**
	 * 更新运单的寄付金额审核状态与到付金额 审核状态
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单号
	 * @param prepaidAuditState 寄付金额审核状态
	 * @param collectAuditState 到付金额 审核状态
	 */
	public void updateWayBillCashState(Integer tenantId, String wayBillNo, Integer prepaidAuditState, Integer collectAuditState) throws SQLException;

	/**
	 * 根据租户ID与运单号对TroubleCount进行减1
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单号
	 * @throws SQLException
	 */
	public void updateTroubleCountReduce(Integer tenantId, String wayBillNo) throws Exception;

	/**
	 * 根据租户ID与运单号对TroubleCount进行加1
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单号
	 * @throws SQLException
	 */
	public void updateTroubleCountAdd(Integer tenantId, String wayBillNo) throws Exception;

	/**
	 * 根据租户ID与运单号将troublecount更新为0
	 *
	 * @param tenantId 租户ID
	 * @param wayBillNo 运单号
	 * @throws SQLException
	 */
	public void updateTroubleCountZero(Integer tenantId, String wayBillNo, Integer troubleCount);

}

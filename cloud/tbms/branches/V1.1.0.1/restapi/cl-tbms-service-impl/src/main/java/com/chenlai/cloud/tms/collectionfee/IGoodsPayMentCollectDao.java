/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.collectionfee;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 网点现金收支确认表Dao接口
 *
 * @author Lance.Lin
 */
public interface IGoodsPayMentCollectDao extends ITbmsMarker {

	/**
	 * 派车收款登记---运单及货物信息查询
	 *
	 * @param
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWayBillDetail(@Param(value = "waybillNo") String wayBillNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 派车收款登记---运单及送货信息查询
	 *
	 * @param
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWayBill(@Param(value = "waybillNo") String wayBillNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 派车收款登记---货物信息查询
	 *
	 * @param
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWayBillGoods(@Param(value = "waybillNo") String wayBillNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 派车收款登记---货物信息保存
	 *
	 * @param params
	 * @param
	 * @return List<Map<String, Object>>
	 */
	public int saveSendPiecesFee(Map<String, Object> params);

	/**
	 * 派车收款登记---货物信息更新
	 *
	 * @param params
	 * @param
	 * @return List<Map<String, Object>>
	 */
	public int updateSendPiecesFee(Map<String, Object> params);

	/**
	 * 派件登记---查询 未做送货登记时的运单信息
	 *
	 * @param wayBillNo tenantId
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWayBillbyNo(@Param(value = "waybillNo") String wayBillNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 寄件收款确认---查询
	 *
	 * @param params
	 * @param
	 * @return Map<String, Object>
	 */
	public List<IDynamicEntity> findSendGoodsPay(Map<String, Object> params);

	/**
	 * 寄件收款确认---确认
	 *
	 * @param params
	 * @param
	 * @return int
	 */
	public int confirmsendgoodspay(Map<String, Object> params);

	/**
	 * 寄件收款确认---确认
	 *
	 * @param params
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findSendGoodsPayid(@Param(value = "waybillNo") String wayBillNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 付款表---数据插入
	 *
	 * @param goodspaymentaccount
	 * @param
	 * @return void
	 */
	public void saveGoodsPayMentAccount(Map<String, Object> goodspaymentaccount);

	/**
	 * 货款修改---数据查询
	 *
	 * @param params
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findsendGoodsPayInfo(Map<String, Object> params);

	/**
	 * 货款修改---修改货款登记表
	 *
	 * @param params
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public int modifygoodspaymentcollect(Map<String, Object> params);

	/**
	 * 货款修改---删除
	 *
	 * @param integer
	 * @param string
	 *
	 * @param params
	 * @param
	 * @return List<IDynamicEntity>deleteGoodPaymentCollect
	 */
	public void deleteGoodsPaymentaCcount(@Param(value = "waybillNo") String wayBillNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 货款修改---查询货款的付收款状态
	 *
	 * @param integer
	 * @param string
	 *
	 * @param params
	 * @param
	 * @return IDynamicEntity
	 */
	public List<IDynamicEntity> findCount(@Param(value = "waybillNo") String wayBillNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 货款修改---删除登记表数据
	 *
	 * @param integer
	 * @param string
	 *
	 * @param params
	 * @param
	 * @return void
	 */
	public void deleteGoodPaymentCollect(@Param(value = "waybillNo") String wayBillNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 货款监控---查找
	 *
	 *
	 * @param waybillNoList ,tenantId
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public Map<String, Object> findPaymentMonitor(@Param(value = "waybillNo") String waybillNo, @Param(value = "tenantId") int tenantId);

	/**
	 * 货款监控---查找运单详情
	 *
	 *
	 * @param params
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWaybillNo(Map<String, Object> params);

	/**
	 * 货款查询---货款查询
	 *
	 *
	 * @param waybillNoList ,tenantId
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findPaymentSearch(Map<String, Object> params);

	/**
	 * 货款查询---统计货款 网点未收票数 和货款
	 *
	 * @param params
	 * @param
	 * @return Map<String, Object>
	 */
	public List<IDynamicEntity> findUncollectedBillNo(Map<String, Object> params);

	/**
	 * 货款查询---统计货款 网点已收 未付票数 和货款
	 *
	 * @param params
	 * @param
	 * @return Map<String, Object>
	 */
	public List<IDynamicEntity> findcollectedUnGivenBillNo(Map<String, Object> params);

	/**
	 * 货款查询---统计货款 网点已收 已付票数 和货款
	 *
	 * @param params
	 * @param
	 * @return Map<String, Object>
	 */

	public List<IDynamicEntity> findcollectedGivenBillNo(Map<String, Object> params);

	/**
	 * 货款查询---统计货款 网点 未收票数 和货款 根据运单号
	 *
	 * @param params
	 * @param
	 * @return Map<String, Object>
	 */
	public List<IDynamicEntity> findUncollectedbyNo(@Param(value = "waybillNos") String waybillNos, @Param(value = "tenantId") int tenantId);

	/**
	 * 货款监控---统计 已签收但未收款的 运单
	 *
	 * @param params
	 * @param
	 * @return Map<String, Object>
	 */
	public List<IDynamicEntity> findWaybillNotpay(Map<String, Object> params);

	/**
	 * 货款监控---查找财务中心
	 *
	 * @param params
	 * @param
	 * @return Map<String, Object>
	 */
	public List<IDynamicEntity> findWaybillNotpaysettlementcenter(@Param(value = "waybillNo") String waybillNo,
			@Param(value = "tenantId") int tenantId);

	/**
	 * 货款查询---查找 已签收，未付款的
	 *
	 * @param params
	 * @param
	 * @return Map<String, Object>
	 */
	public List<IDynamicEntity> findUncollectedBillNotwo(Map<String, Object> params);

	/**
	 * 货款查询---查找 已付款，未签收的
	 *
	 * @param params
	 * @param
	 * @return Map<String, Object>
	 */
	public List<IDynamicEntity> findUncollectedBillNoThree(Map<String, Object> params);

	/**
	 * 修改运单的货款状态
	 *
	 * @param waybillNo ：运单号
	 * @param tenantId ：租户ID
	 * @param paymentState ：货款状态
	 */
	public void updateWaybillPaymentstate(@Param(value = "waybillNo") String waybillNo, @Param(value = "tenantId") Integer tenantId,
			@Param(value = "paymentState") String paymentState);

	/**
	 * 通过租户网点运单号查找代收货款记录
	 *
	 * @param waybillNo ：运单号
	 * @param tenantId ：租户ID
	 * @param branchCode : 网点编号
	 * @return
	 */
	public List<IDynamicEntity> findGoodsPaymentCollect(@Param(value = "waybillNo") String waybillNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 运单修改---更新代收货款记录
	 *
	 * @param waybillNo
	 * @param tenantId
	 * @param branchCode
	 */
	public void updateGoodsPaymentCollect(@Param(value = "waybillNo") String waybillNo, @Param(value = "tenantId") Integer tenantId,
			@Param(value = "payment") Double payment);

	/**
	 * 货款查询---查找货款 状态为 “未收”的记录
	 *
	 * @param waybillNo
	 * @param tenantId
	 * @param branchCode
	 */
	public List<IDynamicEntity> findNotpayList(Map<String, Object> params);

	/**
	 * 货款查询---查找货款 状态为 “未收”的记录
	 *
	 * @param waybillNo
	 * @param tenantId
	 * 
	 */
	public Map<String, Object> findgoodsPayMentCollect(@Param(value = "waybillNo") String waybillNo, @Param(value = "tenantId") Integer tenantId);

	/**
	 * 货款查询---查找货款 状态为 “未收” 或 “派件已收” 的记录
	 *
	 * @param waybillNo
	 * @param tenantId
	 * 
	 */
	public Map<String, Object> findNotpayCollectList(@Param(value = "waybillNo") String waybillNo, @Param(value = "tenantId") Integer tenantId);
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.collectionfee;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 *
 *
 * @author vincent
 */
public interface IGoodsPayMentCollectService {

	/**
	 * 派车收款登记---运单及货物信息查询
	 *
	 * @param
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWayBillDetail(String wayBillNo, Integer tenantId);

	/**
	 * 派车收款登记---运单及送货信息查询
	 *
	 * @param
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWayBill(String wayBillNo, Integer tenantId);

	/**
	 * 派车收款登记---货物信息查询
	 *
	 * @param
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findWayBillGoods(String wayBillNo, Integer tenantId);

	/**
	 * 派车收款登记---保存派车收款登记
	 *
	 * @param
	 * @param
	 * @return List<Map<String, Object>>
	 */
	public boolean saveSendPiecesFee(List<Map<String, Object>> paramslist);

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
	 * @param paramslist
	 * @param
	 * @return List<Map<String, Object>>
	 */
	public boolean confirmsendgoodspay(List<Map<String, Object>> paramslist);

	/**
	 * 派车收款登记---查找该运单是否做过登记
	 *
	 * @param paramslist
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findSendGoodsPayId(String wayBillNo, Integer tenantId);

	/**
	 * 货款修改---查找
	 *
	 * @param paramslist
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findSendGoodsPayInfo(Map<String, Object> params);

	/**
	 * 货款修改---修改
	 *
	 * @param paramslist
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public boolean modiflySendGoodsPay(List<Map<String, Object>> paramslist);

	/**
	 * 货款修改---修改
	 *
	 * @param paramslist
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findCount(String wayBillNo, Integer tenantId);

	/**
	 * 货款修改---删除
	 *
	 * @param waybillNo, tenantId
	 * @param
	 * @return boolean
	 */
	public boolean deleteGoodsPaymentCollect(String waybillNo, Integer tenantId);

	/**
	 * 货款监控---查询
	 *
	 * @param params
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findPaymentMonitor(Map<String, Object> params);

	/**
	 * 货款查询---查询
	 *
	 * @param params
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findPaymentSearch(Map<String, Object> params);

	/**
	 * 货款查询监控---查询
	 *
	 * @param params
	 * @param
	 * @return List<IDynamicEntity>
	 */
	public List<IDynamicEntity> findPaymentMonitorbyNos(Map<String, Object> params, List<String> waybillNos);

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.goodstrack;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 货物信息跟踪dao接口
 *
 * @author wolf.lang
 */
@Repository("goodsTrackDao")
public interface IGoodsTrackDao extends ITbmsMarker {

	/**
	 * 查询跟踪货物信息
	 *
	 * @param params 查询参数的集合
	 * @return
	 */
	List<IDynamicEntity> findGoodsTrack(Map<String, Object> params);

	/**
	 * 更新跟踪货物信息
	 *
	 * @param entity 需要更新的entiy
	 */
	void updateGoodsTrack(IDynamicEntity entity);

	/**
	 * 查询车牌号
	 *
	 * @param tenantId 租户id
	 * @param branchCode 网点编号
	 * @return 车牌号的集合
	 */
	List<String> findVehicleno(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 * 查询配载信息
	 *
	 * @param tenantId 租户id
	 * @param waybillno 运单号
	 * @return 配载信息的集合
	 */
	List<Map<String, Object>> findStowageInfo(@Param("tenantId") Integer tenantId, @Param("waybillno") String waybillno);

	/**
	 * 查询签收状态
	 *
	 * @param tenantId 租户id
	 * @param waybillno 运单号
	 * @return 签收状态的集合
	 */
	List<Map<String, Object>> findSignedState(@Param("tenantId") Integer tenantId, @Param("waybillno") String waybillno);

	/**
	 * 查询货物到达状态
	 *
	 * @param tenantId 租户id
	 * @param waybillno 运单号
	 * @return 货物状态的集合
	 */
	List<Map<String, Object>> findGoodsArrivalState(@Param("tenantId") Integer tenantId, @Param("waybillno") String waybillno);

	/**
	 * 查询送货（派送）状态
	 *
	 * @param tenantId 租户id
	 * @param waybillno 运单号
	 * @return
	 */
	List<Map<String, Object>> findDeliveryState(@Param("tenantId") Integer tenantId, @Param("waybillno") String waybillno);

	/**
	 * 查询查询发车网点是本网点且为到货确认的车牌号
	 *
	 * @param confirmState 到货确认
	 * @param branchCode 网点
	 * @param tenantId 租户id
	 * @return
	 */
	List<IDynamicEntity> findvehicleno(@Param("arrivalState") int arrivalState, @Param("branchCode") String branchCode,
			@Param("tenantId") Integer tenantId);

	/**
	 * 根据运单号查找配载单号 TODO.
	 *
	 * @param wayBillNo 运单号
	 * @param tenantId 租户id
	 * @return
	 */
	List<Map<String, Object>> findStowageno(@Param("wayBillNo") String wayBillNo, @Param("tenantId") Integer tenantId);
}

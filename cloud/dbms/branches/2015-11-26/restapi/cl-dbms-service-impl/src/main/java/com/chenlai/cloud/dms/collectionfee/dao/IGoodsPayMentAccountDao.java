/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.collectionfee.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.dms.IDbmsMarker;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 代收货款台帐Dao接口
 *
 * @author jerry.chen
 */
public interface IGoodsPayMentAccountDao extends IDbmsMarker {

	/**
	 * 网点返款
	 *
	 * @param param 参数
	 * @param
	 * @return List<IDynamicEntity>
	 */
	List<IDynamicEntity> findPayment(Map<String, Object> param);

	/**
	 * 网点返款---更新台账表当前记录状态
	 *
	 * @param param 参数
	 * @param
	 * @return List<IDynamicEntity>
	 */
	void updateGoodspaymentaccount(Map<String, Object> map);

	/**
	 * 网点返款---为台账表插入一条记录
	 *
	 * @param param 参数
	 * @param
	 * @return List<IDynamicEntity>
	 */
	void insertGoodspaymentaccount(Map<String, Object> map);

	/**
	 * 网点返款---更新货款登记表 的货款状态
	 *
	 * @param param 参数
	 * @param
	 * @return List<IDynamicEntity>
	 */
	void updateGgoodspaymentcollect(Map<String, Object> map);

	/**
	 * 查询branchCode
	 *
	 * @param params tenantId branchCode
	 * @return
	 */
	List<String> findbranchCode(@Param("tenantId") Integer tenantId, @Param("branchCode") String branchCode);

	/**
	 * 中心收款---明细查询
	 *
	 * @param params
	 * @return List<IDynamicEntity>
	 */
	List<IDynamicEntity> findPaymentByNo(Map<String, Object> params);

	/**
	 * 中心收款---查询
	 *
	 * @param params
	 * @return List<IDynamicEntity>
	 */
	List<IDynamicEntity> findAllPayment(Map<String, Object> param);

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.collectionfee;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 代收货款台帐接口
 *
 * @author jerry.chen
 */
public interface IGoodsPayMentAccountService {

	/**
	 * 网点返款---查询
	 *
	 * @param param 参数
	 * @param
	 * @return List<IDynamicEntity>
	 */
	List<IDynamicEntity> findPayment(Map<String, Object> param);

	/**
	 * 网点返款---保存
	 *
	 * @param param 参数
	 * @param
	 * @return List<IDynamicEntity>
	 */
	boolean savepayment(List<Map<String, Object>> paramslist);

	/**
	 * 中心收款---明细查询
	 *
	 * @param param 参数
	 * @param
	 * @return List<IDynamicEntity>
	 */
	List<IDynamicEntity> findPaymentByNo(Map<String, Object> params);

	/**
	 * 中心收款---保存
	 *
	 * @param param 参数
	 * @param
	 * @return List<IDynamicEntity>
	 */
	boolean updateCenterReceive(List<Map<String, Object>> paramslist);

	/**
	 * 货款查询---查询
	 *
	 * @param entity
	 * @param
	 * @return DynamicExchangeEntity
	 */
	List<IDynamicEntity> findAllPayment(Map<String, Object> param);

}

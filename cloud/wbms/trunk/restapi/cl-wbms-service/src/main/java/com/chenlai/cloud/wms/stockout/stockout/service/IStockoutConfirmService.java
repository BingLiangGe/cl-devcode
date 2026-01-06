/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.stockout.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * 下架清单确认service接口
 *
 *
 * @author abin.ge
 */
public interface IStockoutConfirmService {

	// @@check 参数不明确，关键参数应列出- Tony
	/**
	 *
	 * 下架确认清单查询
	 *
	 * @param params 携带页面传递过来的参数 params
	 * @return
	 */
	public DynamicExchangeEntity findStockOutConfirmList(Map<String, Object> params);

	/**
	 *
	 * 根据拣货单ID进行下架确认详情查询
	 *
	 * @param pickListId 拣货单ID
	 * @param user 用户信息
	 * @return
	 * @throws SQLException sql异常
	 */
	public List<IDynamicEntity> findStockOutConfirmDetail(Integer pickListId, UserSession user) throws SQLException;

	/**
	 *
	 * 删除库存详情里面对应拣货清单里确认后的库存商品数据
	 *
	 * @param goodsList 拣货清单列表中确认后的对应库存商品数据列表
	 * @param tenantId 租户ID
	 * @param branchCode 网点code
	 * @param pickListId 拣货单ID
	 * @param state 出库订单状态(2：已确认)
	 */
	public void deleteStockDetailByPickListGoods(List<Map<String, Object>> goodsList, Integer tenantId, String branchCode, Integer pickListId,
			Integer state);
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.monitormanage;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 库存监控DAO
 * 
 * @author elvis.cai
 */
public interface IStockMonitorDao extends ITbmsMarker {

	/**
	 * 
	 * TODO.根据扫描表查询扫描数据
	 *
	 * @param simpleCriteria
	 * @return
	 */
	List<IDynamicEntity> findWayBillDetail(Map<String, Object> simpleCriteria);

	/**
	 * 
	 * TODO.查找货物明细
	 *
	 * @param simpleCriteria
	 * @return
	 */
	List<IDynamicEntity> findWayBillDetailGoods(StowageMonitorDetail simpleCriteria);

	/**
	 * 
	 * TODO.查找扫描表数据
	 *
	 * @param simpleCriteria
	 * @return
	 */
	List<IDynamicEntity> findPadTransitBill(StowageMonitorDetail simpleCriteria);

	/**
	 * 
	 * TODO.查找扫描表数据
	 *
	 * @param simpleCriteria
	 * @return
	 */
	List<IDynamicEntity> findStockNotInPda(Map<String, Object> simpleCriteria);

	/**
	 * 
	 * TODO.查找库存
	 *
	 * @param simpleCriteria
	 * @return
	 */
	List<IDynamicEntity> findStockByTe(StowageMonitorDetail simpleCriteria);

}

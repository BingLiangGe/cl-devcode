/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stockin.allocation;

import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stockin.allocation.entity.AllocationDetail;
import com.chenlai.cloud.wms.stockin.allocation.service.IAllocationDetailService;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderGoodsService;

/**
 * PDA查询库位预分配详细信息Controller
 *
 * @author Bill XU
 */

@RestController
@RequestMapping("/allocation")
public class AllocationDetailController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IAllocationDetailService allocationDetailService;

	@Autowired
	private IStockInOrderGoodsService stockInOrderGoodsService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	@Autowired
	private IGoodsService goodsService;

	/**
	 * 查询库位预分配详细信息
	 *
	 * @param request
	 * @param orderId
	 * @return
	 * @author Bill XU
	 */
	@RequestMapping(value = "/detail", method = RequestMethod.POST)
	public StaticExchangeEntity<AllocationDetail> getAllocationDetail(String orderId) {

		// 保存返回的结果
		StaticExchangeEntity<AllocationDetail> allocations = new StaticExchangeEntity<AllocationDetail>();

		if (log.isInfoEnabled()) {
			log.info("orderId:" + orderId);
		}
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<AllocationDetail> allocationDetails = allocationDetailService.getAllocationDetailById(tenantId, orderId);

		for (AllocationDetail allocationDetail : allocationDetails) {
			allocationDetail.setGoodsCode(goodsService.findById(allocationDetail.getTenantId(), allocationDetail.getGoodsId()).getGoodsCode());
		}

		allocations.setMain(allocationDetails);

		return allocations;

	}

	/**
	 *
	 * 查询某一排中商品的数据信息。
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/goods/instock/occupancy/find", method = RequestMethod.POST)
	public DynamicExchangeEntity findWarehouseOccupancyByCriteria(@RequestBody DynamicExchangeEntity entity) {

		entity.setMain(stockInOrderGoodsService.findWarehouseOccupancyByWholeCodeAndRowNo(entity));
		return entity;
	}

	/**
	 * infi.wang 2015-06-18根据二期需求修改
	 *
	 * 查询某一排中库位以及商品的数据信息
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@SuppressWarnings({ "unused", "rawtypes", "unchecked" })
	@RequestMapping(value = "/goods/querystock/occupancy/find", method = RequestMethod.POST)
	public StaticExchangeEntity findWarehouseRowOccupancyByCriteria(@RequestBody StaticExchangeEntity entity) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// entity.setMain(stockInOrderGoodsService.findWarehouseRowOccupancyByWholeCodeAndRowNo(entity, tenantId));
		entity.setMain(stockInOrderGoodsService.findGoodsVolumeRatioByWarehouseCode(userSession, entity.getSimpleCriteria()));
		return entity;
	}

	/**
	 *
	 * 保存预分配的商品数据，此次保存涉及到：in_allocation（库位分配表），in_allocationdetail（库位分配明细表）， st_stock（库存表），st_stockdetail（库存明细表）
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity saveGoodsFromAllocation(@RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String allocationCode = null;
		try {
			DynamicEntity dynamicEntity = new DynamicEntity();
			dynamicEntity.setValue("systemDate", new Date());
			allocationCode = sequenceRuleService.generateSeqRuleNumber(tenantId, "in_allocation", "allocationcode", dynamicEntity);
		} catch (CLException e) {
			throw new CLException(e.getCode());
		}

		allocationDetailService.saveGoodsFromAllocation(userSession, entity, allocationCode);
		entity.setInfo(MessageHelper.getMessage("i0010"));
		return entity;
	}

	/**
	 *
	 * 保存入库确认的商品数据，此次保存涉及到：st_stockdetail（库存明细表）
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/stockdetail/save", method = RequestMethod.POST)
	public DynamicExchangeEntity saveGoodsFromStockDetail(@RequestBody DynamicExchangeEntity entity) {
		UserSession userSession = UserSessionContext.getSessionContext();
		String allocationCode = null;
		allocationDetailService.saveGoodsFromStockDetail(userSession, entity, allocationCode);
		return entity;
	}

}

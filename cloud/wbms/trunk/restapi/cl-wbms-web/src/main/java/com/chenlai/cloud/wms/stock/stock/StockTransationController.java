/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stock.stock;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.wms.goods.entity.GoodsTypeExtend;
import com.chenlai.cloud.wms.stock.stock.entity.StockTransationStatistics;
import com.chenlai.cloud.wms.stock.stock.service.IStockTransationService;
import com.chenlai.cloud.wms.stockin.order.service.IStockInOrderGoodsService;

/**
 * 入库出库台帐Controller
 *
 * @author swing.luo
 */
@RestController
@RequestMapping("/stocktransation")
public class StockTransationController {

	@Autowired
	private IStockTransationService IStockTransationService;

	@Autowired
	private IStockInOrderGoodsService stockInOrderGoodsService;

	/**
	 *
	 * 获取统计信息
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/getstatistics", method = RequestMethod.POST)
	public StaticExchangeEntity<StockTransationStatistics> getStockTransationStatistics(
			@RequestBody StaticExchangeEntity<StockTransationStatistics> entities, HttpServletRequest request) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> simpleCriteria = entities.getSimpleCriteria();
		Map<String, Object> extraInfo = new HashMap<String, Object>();
		List<StockTransationStatistics> statisticsList = null;
		List<Integer> goodsTypeIds = new ArrayList<Integer>();
		try {
			statisticsList = getStatisticsList(tenantId, simpleCriteria);
			if (statisticsList != null && !statisticsList.isEmpty()) {
				for (StockTransationStatistics statistics : statisticsList) {
					if (statistics.getGoodsTypeId() != null && !goodsTypeIds.contains(statistics.getGoodsTypeId())) {
						goodsTypeIds.add(statistics.getGoodsId());
					}
				}
				extraInfo.put("goodsTypes", getGoodsTypeList(tenantId, goodsTypeIds));
			}
			entities.setMain(statisticsList);
			entities.setExtraInfo(extraInfo);
		} catch (Exception e) {
			throw e;
		} finally {
			tenantId = null;
			if (simpleCriteria != null) {
				simpleCriteria.clear();
				simpleCriteria = null;
			}
		}
		return entities;
	}

	/**
	 *
	 * 获取货物类型数据
	 *
	 * @param tenantId
	 * @return
	 */
	private List<GoodsTypeExtend> getGoodsTypeList(Integer tenantId, List<Integer> goodsTypeIds) {
		if (goodsTypeIds == null || goodsTypeIds.isEmpty()) {
			return null;
		}
		return stockInOrderGoodsService.findGoodsTypeByIds(tenantId, goodsTypeIds);
	}

	/**
	 *
	 * 获取出入库台帐统计数据
	 *
	 * @param tenantId
	 * @param simpleCriteria
	 * @return
	 */
	private List<StockTransationStatistics> getStatisticsList(Integer tenantId, Map<String, Object> simpleCriteria) {
		Map<String, Object> conditionMap = new HashMap<String, Object>();
		// 根据货号查询，需要根据货号输入的顺序进行排序，用于记录货号的顺序
		Map<String, Integer> barSeqMap = null;
		List<String> conditionBarCodes = null;
		List<StockTransationStatistics> statisticsList;
		try {
			if (simpleCriteria == null) {
				simpleCriteria = new HashMap<String, Object>();
			}
			String barCodes = (String) simpleCriteria.get("barCodes");
			// 判断是否存在货号的条件
			if (StringUtils.isNotBlank(barCodes)) {
				conditionBarCodes = new ArrayList<String>();
				barSeqMap = new HashMap<String, Integer>();
				String arrays[] = barCodes.split("\n");
				String barCode = null;
				for (int i = 0 , length = arrays.length; i < length; i++) {
					barCode = StringUtils.trim(arrays[i]);
					// 判断barCode为空 或者List集合存在重复则跳过
					if (StringUtils.isBlank(barCode) || conditionBarCodes.contains(barCode)) {
						continue;
					}
					conditionBarCodes.add(barCode);
					barSeqMap.put(barCode, i);
				}
				conditionMap.put("barCodes", conditionBarCodes);
			}
			// 如果没有货号的查询条件，则根据其他条件查询
			if (conditionBarCodes == null || conditionBarCodes.isEmpty()) {
				conditionMap.put("customerId", simpleCriteria.get("customerId"));
				Date transdateBegin = null;
				Date transdateEnd = null;
				Object obj = simpleCriteria.get("transdate");
				if ( obj!= null) {
					@SuppressWarnings("unchecked")
					List<String> transdate = (List<String>)obj; //simpleCriteria.get("transdate");
					String startTime = transdate.get(0);
					transdateBegin = (DateUtil.parseISODate(startTime));
					if (transdate.size() > 1) {
						String endTime = transdate.get(1);
						transdateEnd = DateUtil.parseISODate(endTime);
					}
				}
				conditionMap.put("transdateBegin", transdateBegin);
				conditionMap.put("transdateEnd", transdateEnd);
			}
			conditionMap.put("tenantId", tenantId);
			statisticsList = IStockTransationService.getStockTransationStatistics(conditionMap);
			// 处理如果输入了货号的查询条件，则查询的结果集需要根据输入货号顺序排序
			if (conditionBarCodes != null && conditionBarCodes.size() > 1 && statisticsList != null && statisticsList.size() > 1) {
				// 设置序列号
				for (StockTransationStatistics statistics : statisticsList) {
					statistics.setSeqNo(barSeqMap.get(statistics.getBarCode()));
				}
				Collections.sort(statisticsList, new Comparator<StockTransationStatistics>() {
					@Override
					public int compare(StockTransationStatistics o1, StockTransationStatistics o2) {
						return NumberUtils.compare(o1.getSeqNo(), o2.getSeqNo());
					}
				});
			}
			return statisticsList;
		} catch (Exception e) {
			throw e;
		} finally {
			tenantId = null;
			if (simpleCriteria != null) {
				simpleCriteria.clear();
				simpleCriteria = null;
			}
			if (conditionMap != null) {
				conditionMap.clear();
				conditionMap = null;
			}
			if (barSeqMap != null) {
				barSeqMap.clear();
				barSeqMap = null;
			}
			if (conditionBarCodes != null) {
				conditionBarCodes.clear();
				conditionBarCodes = null;
			}
		}
	}
}

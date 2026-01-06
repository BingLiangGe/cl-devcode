/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.order.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.orderimport.IImportCacheService;
import com.chenlai.cloud.paas.orderimport.IImportService;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.goods.packagetype.service.IPackageTypeService;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stock.stock.dao.IStockDetailDao;
import com.chenlai.cloud.wms.stockin.order.dao.IStockInOrderDao;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrder;
import com.chenlai.cloud.wms.stockin.order.entity.StockInOrderGoods;

/**
 * 入库订单信息维护业务（包括了库存分配的业务代码）
 *
 * @author arvin.yang
 */
@Service("stockInOrderService")
public class StockInOrderServiceImpl implements IStockInOrderService {

	@Autowired
	private IStockInOrderDao stockInOrderDao;

	@Autowired
	private IStockInOrderGoodsService stockInOrderGoodsService;

	@Autowired
	private IStockDetailDao stockDetailDao;

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	@Qualifier("packageTypeService")
	private IPackageTypeService packageTypeService;

	@Autowired
	private IImportService importService;

	@Autowired
	private IImportCacheService importCacheService;

	@Override
	public List<StockInOrder> getStockInOrderSummary(Integer tenantId, String branchCode, String customerId, String orderNo, String[] states,
			String orderDate) {

		return stockInOrderDao.getStockInOrderSummary(tenantId, branchCode, customerId, orderNo, states, orderDate);
	}

	@Override
	public void saveStockInOrder(StockInOrder stockInOrder, Integer tenantId, Integer userId, String branchCode) {
		// 第一步: 保存订单主表，并且获去订单主键订单id
		if (stockInOrder != null) {
			stockInOrder.setTenantId(tenantId);// 租户ID
			stockInOrder.setState(1);// 订单状态，1 ： 已下单
			stockInOrder.setBranchCode(branchCode); // 所属仓库
			stockInOrder.setOperatorId(userId);// 操作用户 暂时保存用户id
			stockInOrder.setOperateTime(new Date());// 操作时间
			stockInOrder.setUnStockQty(stockInOrder.getTotalQuantity());
			stockInOrderDao.insert(stockInOrder);
		}
		// 第二步 ： 保存订单明细
		if (stockInOrder != null && stockInOrder.getOrderCode() != null) {
			if (stockInOrder.getGoods() != null) {
				List<StockInOrderGoods> stockInOrderGoodsList = stockInOrder.getGoods();
				for (int i = 0; i < stockInOrderGoodsList.size(); i++) {
					StockInOrderGoods stockInOrderGoods = stockInOrderGoodsList.get(i);
					if (stockInOrderGoods.getGoodsId() != null && stockInOrderGoods.getPackageTypeId() == null) {
						Goods goods = goodsService.findById(tenantId, stockInOrderGoods.getGoodsId());
						// 暂时这样处理，后期需要根据goods.getPackageTypeId()去pub_packagetype表中递归查找出最小包装单位
						stockInOrderGoods.setPackageTypeId(goods.getPackageTypeId());
					}
					stockInOrderGoods.setTenantId(tenantId);
					stockInOrderGoods.setOrderId(stockInOrder.getOrderId());// 将明细表与主表关联起来，根据orderId
					if (stockInOrderGoods.getQuantity() == null) {
						stockInOrderGoods.setQuantity(0);
					}
				}
				stockInOrderGoodsService.addStockInOrderGoods(stockInOrderGoodsList);
			}
		}
	}

	@Override
	public List<StockInOrder> findStockInOrderDetail(Integer tenantId, String customerName, String orderCode, String salesName, String orderDate) {
		return stockInOrderDao.findStockInOrderDetail(tenantId, customerName, orderCode, salesName, orderDate);
	}

	@SuppressWarnings({ "unchecked" })
	@Override
	public List<IDynamicEntity> findOrderByAllocation(Integer tenantId, DynamicExchangeEntity entity) {
		// 1. 初始化查询条件
		String branchCode = "";
		List<String> orderCodes = new ArrayList<String>();
		Integer customerId = null;
		Integer sales = null;
		Date orderDateStart = null;
		Date orderDateEnd = null;
		// 2. 如果查询条件不为空就赋值
		if (entity != null && entity.getSimpleCriteria() != null) {
			Map<String, Object> simpleCriteriaMap = entity.getSimpleCriteria();

			branchCode = (String) simpleCriteriaMap.get("branchCode");
			Object orderCodeObj = simpleCriteriaMap.get("orderCode");
			if (orderCodeObj != null) {
				String orderCodeStr = (String) orderCodeObj;
				String[] orderCodeArray = orderCodeStr.split("\n");
				for (int i = 0; i < orderCodeArray.length; i++) {
					orderCodes.add(orderCodeArray[i]);
				}
			}
			Object customerIdObj = simpleCriteriaMap.get("customerId");
			if (customerIdObj != null) {
				customerId = NumberUtils.toInt(customerIdObj.toString());
			}
			Object salesObj = simpleCriteriaMap.get("sales");
			if (salesObj != null) {
				sales = NumberUtils.toInt(salesObj.toString());
			}
			orderDateStart = (Date) simpleCriteriaMap.get("orderDateStart");

			// 3. 获取查询时间
			Object orderDateObj = simpleCriteriaMap.get("orderDate");
			if (orderDateObj != null) {
				List<String> orderDates = (List<String>) orderDateObj;
				if (orderDates != null && orderDates.size() > 0) {
					orderDateStart = DateUtil.parseISODate(orderDates.get(0));
					if (orderDates.size() > 1) {
						orderDateEnd = DateUtil.parseISODate(orderDates.get(1));
					}
				}
			}
		}
		return stockInOrderDao.findOrderByAllocation(tenantId, branchCode, orderCodes, customerId, sales, orderDateStart, orderDateEnd);
	}

	@Override
	public void updateStockInOrder(StockInOrder stockInOrder, Integer tenantId, Integer userId, String branchCode) {
		// 第一步: 保存订单主表，并且获去订单主键订单id
		if (stockInOrder != null) {
			stockInOrder.setTenantId(tenantId);// 租户ID
			stockInOrder.setState(1);// 订单状态，1 ： 已下单
			stockInOrder.setBranchCode(branchCode); // 所属仓库
			stockInOrder.setOperatorId(userId);// 操作用户 暂时保存用户id
			stockInOrder.setOperateTime(new Date());// 操作时间
			stockInOrderDao.updateByOrderCode(stockInOrder);
		}
		if (stockInOrder != null && stockInOrder.getOrderCode() != null) {
			// 第二步 ：删除订单的老的明细列表
			stockInOrderGoodsService.deleteByOrderId(String.valueOf(stockInOrder.getOrderId()), tenantId);
			// 第三步 ： 保存订单明细
			if (stockInOrder.getGoods() != null) {
				List<StockInOrderGoods> stockInOrderGoodsList = stockInOrder.getGoods();
				for (int i = 0; i < stockInOrderGoodsList.size(); i++) {
					StockInOrderGoods stockInOrderGoods = stockInOrderGoodsList.get(i);
					stockInOrderGoods.setTenantId(tenantId);
					stockInOrderGoods.setOrderId(stockInOrder.getOrderId());// 将明细表与主表关联起来，根据orderId
				}
				stockInOrderGoodsService.addStockInOrderGoods(stockInOrderGoodsList);
			}
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<StockInOrder> find(Integer tenantId, String branchCode, Map<String, Object> criteriaMap) {
		String orderCode = "";
		Date startTime = null;
		Date endTime = null;
		Integer customerId = null;
		Integer state = null;

		if (criteriaMap != null) {
			// 入库订单编号
			orderCode = (String) criteriaMap.get("orderCode");

			Object orderDateObj = criteriaMap.get("orderDate");
			if (orderDateObj != null) {
				List<String> orderDate = (List<String>) orderDateObj;
				startTime = DateUtil.parseISODate(orderDate.get(0));
				if (orderDate.size() > 1) {
					endTime = DateUtil.parseISODate(orderDate.get(1));
				}
			}
			Object customerIdObj = criteriaMap.get("customerId");
			if (customerIdObj != null) {
				customerId = NumberUtils.toInt(customerIdObj.toString());
			}
			Object stateObj = criteriaMap.get("state");
			if (stateObj != null) {
				state = NumberUtils.toInt(stateObj.toString());
			}
		}
		return stockInOrderDao.find(tenantId, branchCode, orderCode, startTime, endTime, customerId, state);
	}

	@Override
	public List<OrderGoods> findGoodsByOrderId(Integer tenantId, DynamicExchangeEntity entity) {
		List<OrderGoods> orderGoodsList = new ArrayList<OrderGoods>();
		if (entity != null && entity.getSimpleCriteria() != null) {
			// 1. 解析查询条件
			Map<String, Object> simpleCriteriaMap = entity.getSimpleCriteria();
			Integer orderId = null;
			Integer goodsId = null;
			orderId = (Integer) simpleCriteriaMap.get("orderId");
			goodsId = (Integer) simpleCriteriaMap.get("goodsId");
			// 2. 查询货物列表
			orderGoodsList = stockInOrderGoodsService.findGoodsByCriteria(tenantId, orderId, goodsId);
		}
		return orderGoodsList;
	}

	@Override
	public StockInOrder getStockInOrderById(Integer orderId, Integer tenantId) {
		return stockInOrderDao.getStockInOrderById(orderId, tenantId);
	}

	@Override
	public void saveStockInOrder(Map<String, StockInOrder> stockInOrdersMap, List<StockInOrderGoods> stockInOrderGoodsList) {
		// 入库订单主表数据
		Iterator<String> iter = stockInOrdersMap.keySet().iterator();
		while (iter.hasNext()) {
			String key = iter.next();
			StockInOrder stockInOrder = stockInOrdersMap.get(key);
			stockInOrderDao.insert(stockInOrder);
		}
		// 入库订单明细
		for (int i = 0; i < stockInOrderGoodsList.size(); i++) {
			StockInOrderGoods stockInOrderGoods = stockInOrderGoodsList.get(i);
			String orderCode = stockInOrderGoods.getOrderCode();
			StockInOrder order = stockInOrdersMap.get(orderCode);
			stockInOrderGoods.setOrderId(order.getOrderId());
		}
		stockInOrderGoodsService.addStockInOrderGoods(stockInOrderGoodsList);
	}

	@Override
	public void updateStockInOrderState(Integer state, Integer criteriaState, Integer tenantId, String branchCode, List<Integer> orderIds,
			Integer operatorId, Date operateTime) {
		stockInOrderDao.updateStockInOrderState(state, criteriaState, tenantId, branchCode, orderIds, operatorId, operateTime);
	}

	/**
	 * 查询入库订单列表
	 *
	 * @param params
	 * @return
	 * @author arvin.yang
	 */
	@Override
	public List<DynamicEntity> findStockInOrdersList(Map<String, Object> params) {
		return stockInOrderDao.findStockInOrdersList(params);
	}

	@Override
	public void updateStateByOrderId(Integer tenantId, Integer orderId, Integer state) {
		if (null != orderId && null != state) {
			stockInOrderDao.updateStateByOrderId(tenantId, orderId, state);
		}
	}

	@Override
	public List<DynamicEntity> findPrintStockInOrderData(Integer tenantId, String branchCode, List<String> orderIds) {
		return stockInOrderDao.findPrintStockInOrderData(tenantId, branchCode, orderIds);
	}

	@Override
	public void updateStockInOrderStateAndArrivedTime(Integer state, Integer criteriaState, Integer tenantId, String branchCode,
			List<Integer> orderIds, Integer operatorId, Date arrivedTime) {
		stockInOrderDao.updateStockInOrderStateAndArrivedTime(state, criteriaState, tenantId, branchCode, orderIds, operatorId, arrivedTime);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<DynamicEntity> importStockInOrder(List<String> excelHeader, List<Map<String, Object>> dataMap, Integer tenantId, Integer importId,
			String boCode) throws Exception {
		List<DynamicEntity> result = new ArrayList<DynamicEntity>();
		if (dataMap == null || dataMap.size() == 0) {
			return result;
		}
		// 取出模版表的数据
		List<IDynamicEntity> importTemplates = importService.findImportTemplate(tenantId, importId);
		// 判断导入的文件表头是否跟模版一致
		Map<String, Object> headerColumn = new HashMap<String, Object>();
		for (int i = 0, len = importTemplates.size(); i < len; i++) {
			Map<String, Object> entity = importTemplates.get(i);
			headerColumn.put(entity.get("fieldCode").toString(), entity.get("importHeader"));
		}
		DynamicEntity entity = null;
		// 用来判断用户导入的文件的表头是否跟设置的模版一致
		Collection<Object> headerColumnSet = headerColumn.values();
		Iterator<Object> its = headerColumnSet.iterator();
		StringBuilder errMsg = new StringBuilder();
		// 导入的文件多表头
		if (!dataMap.isEmpty()) {
			for (String key : excelHeader) {
				if (!headerColumn.containsValue(key)) {
					errMsg.append("导入的文件多了(" + key + ")列，请在文件中删除此列。\n");
				}
			}
		} else {
			errMsg.append("请不要导入空内容的文件！");
			entity = new DynamicEntity();
			entity.setValue("errorCode", "w5000");// 回填错误信息
			entity.setValue("colErrMsg", MessageHelper.getMessage("w5000", new String[] { errMsg.toString() }));// 回填错误信息
			result.add(entity);
			return result;
		}
		// 导入的文件少表头或者错误
		while (its.hasNext()) { // 循环不为空的集合的列
			String key = (String) its.next();
			if (!excelHeader.contains(key)) {
				errMsg.append("导入的文件表头缺少(" + key + ")列，请更改文件。\n");
			}
		}

		/**
		 * 判断是否有必填列
		 */
		// 得到不能为空的列的Map key为db字段名，value显示的名字。
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("tenantId", tenantId);
		paramsMap.put("boCode", boCode);
		List<IDynamicEntity> bizfieldMetas = importService.findBizfieldMetaList(paramsMap);
		Map<String, Object> notEmptyColumn = new HashMap<String, Object>();
		Map<String, Object> entityMap = null;
		for (int i = 0, len = bizfieldMetas.size(); i < len; i++) {
			entityMap = bizfieldMetas.get(i);
			Object required = entityMap.get("required");
			if (required != null && new Boolean(required.toString())) {
				notEmptyColumn.put(entityMap.get("fieldCode").toString(), entityMap.get("fieldName"));
			}
		}

		// 获得模版中的所有字段
		List<String> templateColumn = new ArrayList<String>();
		for (int j = 0, size2 = importTemplates.size(); j < size2; j++) {
			Map<String, Object> importTemplate = importTemplates.get(j);
			String importHeader = null;
			if (importTemplate.get("fieldCode") != null) {
				importHeader = importTemplate.get("fieldCode").toString();
			}
			templateColumn.add(importHeader);
		}

		Set<String> notEmptyColumnSet = notEmptyColumn.keySet();
		Iterator<String> it = notEmptyColumnSet.iterator();
		while (it.hasNext()) { // 循环不为空的集合的列
			String key = it.next();
			if (!templateColumn.contains(key)) { // 如果模版中不包括对应的非空字段，则记录后提示用户
				errMsg.append("缺少(" + notEmptyColumn.get(key) + ")列，请在模版中匹配此列。\n");
			}
		}
		if (StringUtils.isNotEmpty(errMsg.toString())) { // 不为空，说明缺少列，直接返回
			entity = new DynamicEntity();
			// 列名称不正确
			entity.setValue("errorCode", "w5000");// 回填错误信息
			entity.setValue("colErrMsg", MessageHelper.getMessage("w5000", new String[] { errMsg.toString() }));// 回填错误信息
			result.add(entity);
			return result;
		}
		// 6.查询模板的lookup字段的数据集
		List<Map<String, Object>> lookupdataList = importCacheService.findAllLookupData(tenantId, boCode);
		Map<String, Object> resultMap = lookupdataList.get(0);
		List<String> lookupFieldCodes = (List<String>) resultMap.get("lookupFieldCodes");
		Map<String, Object> lookupDataMap = (Map<String, Object>) resultMap.get("lookupDataMap");

		Map<String, Object> rowData = null;
		Map<String, Object> idMap = null;
		// 将导入的数据和模版表进行比对，让headName与fieldName关联起来
		for (int i = 0, size = dataMap.size(); i < size; i++) {
			entity = new DynamicEntity();
			rowData = dataMap.get(i);
			// 验证逻辑
			idMap = new HashMap<String, Object>();
			for (int j = 0, size2 = importTemplates.size(); j < size2; j++) {
				Map<String, Object> orderImportSet = importTemplates.get(j);
				Object importHeader = orderImportSet.get("importHeader");
				if (rowData.containsKey(importHeader)) {
					String fieldCode = orderImportSet.get("fieldCode").toString();

					String validataMsg = validata(tenantId, fieldCode, importHeader.toString(), rowData.get(importHeader), idMap, notEmptyColumnSet,
							boCode, lookupDataMap, lookupFieldCodes);
					Object cellData = rowData.get(importHeader);
					if (StringUtils.isNotEmpty(validataMsg)) {
						errMsg.append(validataMsg);
						cellData = "<font color='red'>" + validataMsg + "</font>";
					}
					try {
						entity.setValue(fieldCode, cellData);
					} catch (Exception e) {
						entity.setValue(fieldCode, cellData);
					}
				}
			}
			if (StringUtils.isNotEmpty(errMsg.toString())) {
				entity.setValue("errorMessage", "<font color='red'>" + StringUtils.removeEnd(errMsg.toString(), ",") + "</font>");
			}
			entity.setValue("idMap", idMap);

			result.add(entity);
			errMsg = new StringBuilder();
		}

		return result;
	}

	/**
	 * 用于校验导入的数据是否合法
	 * 
	 * @param data 校验的数据
	 * @param lookupDataMap lookup数据集
	 * @param lookupFieldCodes TODO
	 * @param pKeyRepeatParameMap 验证主键是否重复的条件
	 * @param fieldName 校验的字段
	 * 
	 * @throws SQLException
	 */
	@SuppressWarnings("unchecked")
	private String validata(Integer tenantId, String fieldCode, String importHeader, Object data, Map<String, Object> idMap,
			Set<String> notEmptyColumnSet, String boCode, Map<String, Object> lookupDataMap, List<String> lookupFieldCodes) throws SQLException {
		StringBuilder errMsg = new StringBuilder();

		// 校验非空字段
		if (notEmptyColumnSet.contains(fieldCode) && (data == null || StringUtils.isEmpty(data.toString()))) {
			errMsg.append(importHeader).append("不能为空,");
		}

		// 校验业务字段合法性 并且 字段不为空，才进行校验
		if (lookupFieldCodes.contains(fieldCode) && data != null && StringUtils.isNotEmpty(data.toString())) {
			// 1. 获得该字段对应的lookup数据集信息，包括keyfield、namefield和data
			Map<String, Object> lookupMap = (Map<String, Object>) lookupDataMap.get(fieldCode);
			if (MapUtils.isNotEmpty(lookupMap)) {
				// 2. 获得该字段对应的lookup数据
				List<IDynamicEntity> lookupData = (List<IDynamicEntity>) lookupMap.get("data");
				// 主键字段
				String keyField = (String) lookupMap.get("keyField");
				// 名称字段。通过名称查找到主键
				String nameField = (String) lookupMap.get("nameField");
				if (CollectionUtils.isNotEmpty(lookupData)) {

					// 3. 查询到该字段内容对应的lookup数据集主键
					Object keyFieldValue = null;
					for (int i = 0, count = lookupData.size(); i < count; i++) {
						IDynamicEntity lookupDataItem = lookupData.get(i);
						if (lookupDataItem == null || !data.equals(lookupDataItem.get(nameField))) {
							continue;
						}
						keyFieldValue = lookupDataItem.get(keyField);
					}
					// 4. 将主键值记录下来，或者提示用户，该字段内容填写错误，没有对应的主键
					if (keyFieldValue != null) {
						idMap.put(fieldCode, keyFieldValue);// 有记录，就将对应的id值存放到map中，方便保存的时候做替换操作
					} else {
						errMsg.append(importHeader).append("输入有误,");// 说明没有对应的记录，添加错误信息
					}
				}
			}
		}
		return errMsg.toString();
	}
}

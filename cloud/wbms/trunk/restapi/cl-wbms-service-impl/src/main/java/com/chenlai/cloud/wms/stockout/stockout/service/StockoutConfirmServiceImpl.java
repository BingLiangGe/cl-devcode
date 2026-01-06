/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.stockout.service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.wms.stockin.order.dao.IStockInOrderGoodsDao;
import com.chenlai.cloud.wms.stockout.stockout.dao.IStockoutConfirmDao;
import com.chenlai.cloud.wms.warehouse.entity.WarehouseInfo;
import com.chenlai.cloud.wms.warehouse.service.IWarehouseService;

/**
 * 下架清单服务实现类
 *
 * @author abin.ge
 */
@Service("/stockoutConfirmService")
public class StockoutConfirmServiceImpl implements IStockoutConfirmService {

	@Autowired
	private IStockoutConfirmDao stockoutConfirmDao;

	@Autowired
	private IWarehouseService warehouseService;

	@Autowired
	private IStockInOrderGoodsDao stockInOrderGoodsDao;

	private static DecimalFormat df = new java.text.DecimalFormat("#.00");

	@Override
	public DynamicExchangeEntity findStockOutConfirmList(Map<String, Object> params) {
		DynamicExchangeEntity entity = new DynamicExchangeEntity();

		List<IDynamicEntity> result = stockoutConfirmDao.findStockOutConfirmDetail(params);
		entity.setMain(result);
		return entity;
	}

	// @@check 方法太长，需拆分 - Tony
	// @@check findStockOutConfirmDetail这个方法是wms一期Fly写的，用于下架确认页面，库位内容对比。二期以后该业务已经屏蔽。以后业务就不用了。代码量太多，梳理要太长时间。Infi.wang建议暂时不做处理。以后如果没有还是用不到这个功能就删除。
	@Override
	public List<IDynamicEntity> findStockOutConfirmDetail(Integer pickListId, UserSession user) throws SQLException {
		List<IDynamicEntity> result = new ArrayList<IDynamicEntity>();
		IDynamicEntity bean = new DynamicEntity();

		// 根据拣货单ID查询拣货清单数据列表
		List<IDynamicEntity> pickListGoods = stockoutConfirmDao.findPickListGoodsByOrderId(pickListId, user.getTenantId());

		// 根据拣货单ID查询PDA下架扫描清单数据列表
		List<IDynamicEntity> pdaListGoods = stockoutConfirmDao.findPdaScanListGoodsByOrderId(pickListId, user.getTenantId());

		// 对比判断拣货清单商品数据是否和pda扫描商品数据相同(只要对应商品及其数量一致即可)--需要返回
		String isEqual = compareGoodsDataIsEqual(pickListGoods, pdaListGoods);

		List<IDynamicEntity> totalGoods = new ArrayList<IDynamicEntity>();
		totalGoods.addAll(pickListGoods);
		totalGoods.addAll(pdaListGoods);

		// 生成左侧库位树列表数据---需要返回
		List<WarehouseInfo> warehouseTreeList = warehouseService.findWarehouseTreeByThisWarehouseCode(user, totalGoods);
		// @@check 不能用Map，需定义中间类 - Tony
		// 存放拣货清单对应库位-商品信息(key：库位号,value:对应的商品列表信息)--需要返回
		Map<String, List<Map<String, Object>>> pickWarehouseMap = new HashMap<String, List<Map<String, Object>>>();
		// 存放pda扫描清单对应库位-商品信息(key：库位号,value:对应的商品列表信息)--需要返回
		Map<String, List<Map<String, Object>>> pdaWarehouseMap = new HashMap<String, List<Map<String, Object>>>();
		// 用来存放拣货单中对应的库位分布图对象(里面放的map是(key:库位中排的code，value:当前排的库位详细图数据))--需要返回
		List<Map<String, List<Map<String, String>>>> leftAllRowList = new ArrayList<Map<String, List<Map<String, String>>>>();
		// 用来存放pda拣货扫描记录中对应的库位分布图对象(里面放的map是(key:库位中排的code，value:当前排的库位详细图数据))--需要返回
		List<Map<String, List<Map<String, String>>>> rightAllRowList = new ArrayList<Map<String, List<Map<String, String>>>>();
		// 用来存放所有左侧库位树排的code列表，用于页面翻页用,默认按顺序放
		List<Integer> rowIdList = new ArrayList<Integer>();

		// 头部区域显示内容查询--需要返回
		// 差异库位总数
		int diffNum = 0;
		// 差异的排数
		List<Integer> diffRowList = new ArrayList<Integer>();
		Map<String, Object> diffRowMap = new HashMap<String, Object>();
		// 已拣商品总数量
		int pdaGoodsNumTotal = 0;
		// 已拣商品总体积
		double pdaGoodsVolumeSum = 0;
		pdaGoodsNumTotal = pdaListGoods.size();

		// 存储(key：库位号 value:库位信息)形式，方便下面用到通过库位号找到对应库位详细信息
		Map<String, WarehouseInfo> treeMap = new HashMap<String, WarehouseInfo>();
		int treeLength = warehouseTreeList.size();
		WarehouseInfo tempWarehoueVo;
		for (int i = 0; i < treeLength; i++) {
			tempWarehoueVo = warehouseTreeList.get(i);
			treeMap.put(tempWarehoueVo.getWarehouseCode(), tempWarehoueVo);
		}

		List<Map<String, Object>> goodsList;
		String warehouseCode;

		// 出库商品存放在排数据 key:排的code value:当前排的体积
		Map<String, Object> rowMap = new HashMap<String, Object>();
		String rowCode;
		Double rowVolue;
		// key:库位code,value:对应需拣货商品的体积总和
		Map<String, Double> pickGoodsVolumeTotal = new HashMap<String, Double>();
		// key:库位code,value:对应实际pda拣货商品的体积总和
		Map<String, Double> pdaGoodsVolumeTotal = new HashMap<String, Double>();
		// 循环拣货清单信息，根据库位号填充对应商品信息
		for (Map<String, Object> itemCode : pickListGoods) {
			warehouseCode = (String) itemCode.get("warehouseCode");
			// 截取库位排对应的库位code,目前默认按照列、层均是2位规则截取
			rowCode = warehouseCode.substring(0, warehouseCode.length() - 4);
			if (pickWarehouseMap.containsKey(warehouseCode)) {
				pickWarehouseMap.get(warehouseCode).add(itemCode);
				pickGoodsVolumeTotal.put(warehouseCode,
						pickGoodsVolumeTotal.get(warehouseCode) + ((BigDecimal) itemCode.get("unitVolume")).doubleValue());
			} else {
				goodsList = new ArrayList<Map<String, Object>>();
				goodsList.add(itemCode);
				pickWarehouseMap.put(warehouseCode, goodsList);
				pickGoodsVolumeTotal.put(warehouseCode, ((BigDecimal) itemCode.get("unitVolume")).doubleValue());
			}
			// 获取有出库商品数据的对应排列表信息
			if (!rowMap.containsKey(rowCode)) {
				tempWarehoueVo = treeMap.get(rowCode);
				rowVolue = (tempWarehoueVo.getLength().doubleValue() * tempWarehoueVo.getWidth().doubleValue() * tempWarehoueVo.getHeight()
						.doubleValue());
				rowMap.put(rowCode, Double.valueOf(df.format(rowVolue)));
			}
		}

		// 循环pda扫描清单信息，根据库位号填充对应商品信息
		for (Map<String, Object> itemCode : pdaListGoods) {
			warehouseCode = (String) itemCode.get("warehouseCode");
			// 截取库位排对应的库位code,目前默认按照列、层均是2位规则截取
			rowCode = warehouseCode.substring(0, warehouseCode.length() - 4);
			if (pdaWarehouseMap.containsKey(warehouseCode)) {
				pdaWarehouseMap.get(warehouseCode).add(itemCode);
				// @@check (BigDecimal) itemCode.get("unitVolume")).doubleValue(), 需提取到变量 - Tony
				pdaGoodsVolumeTotal.put(warehouseCode,
						pdaGoodsVolumeTotal.get(warehouseCode) + ((BigDecimal) itemCode.get("unitVolume")).doubleValue());
			} else {
				goodsList = new ArrayList<Map<String, Object>>();
				goodsList.add(itemCode);
				pdaWarehouseMap.put(warehouseCode, goodsList);
				pdaGoodsVolumeTotal.put(warehouseCode, ((BigDecimal) itemCode.get("unitVolume")).doubleValue());
			}
			pdaGoodsVolumeSum = pdaGoodsVolumeSum + ((BigDecimal) itemCode.get("unitVolume")).doubleValue();
			// 获取有出库商品数据的对应排列表信息
			if (!rowMap.containsKey(rowCode)) {
				tempWarehoueVo = treeMap.get(rowCode);
				rowVolue = (tempWarehoueVo.getLength().doubleValue() * tempWarehoueVo.getWidth().doubleValue() * tempWarehoueVo.getHeight()
						.doubleValue());
				rowMap.put(rowCode, Double.valueOf(df.format(rowVolue)));
			}
		}

		// 循环对应的排，填充对应数据
		int tempColumn = 0;
		int tempLayer = 0;
		String wholeCode;
		// 生成对应排的全部面板数据--以下是循环操作中需要的中间引入变量名
		Map<String, String> layWareDataLeft;
		Map<String, String> layWareDataRight;
		List<Map<String, String>> leftRowList;
		List<Map<String, String>> rightRowList;
		Map<String, List<Map<String, String>>> leftRowMap;
		Map<String, List<Map<String, String>>> rightRowMap;
		StringBuffer tempStr = new StringBuffer("");
		String cssClass;
		String preCode;
		String rowNo;
		List<IDynamicEntity> warehouseVolumeList;
		Map<String, Map<String, Object>> warehouseVolumeMap;
		// 拣货商品所占体积比例
		int pickGoodsPercent = 0;
		// 剩余其他商品所占比例
		int otherGoodsPercent = 0;
		// 该排是否有差异记录标志
		boolean flag = false;
		for (String rowWarehouseCode : rowMap.keySet()) {
			// 获取该排的列和层用来遍历填充数据
			tempColumn = treeMap.get(rowWarehouseCode).getColumns();
			tempLayer = treeMap.get(rowWarehouseCode).getLayers();
			leftRowMap = new HashMap<String, List<Map<String, String>>>();
			rightRowMap = new HashMap<String, List<Map<String, String>>>();
			preCode = rowWarehouseCode.substring(0, rowWarehouseCode.length() - 2);
			rowNo = rowWarehouseCode.substring(rowWarehouseCode.length() - 2, rowWarehouseCode.length());
			warehouseVolumeList = stockInOrderGoodsDao.findWarehouseOccupancyByWholeCodeAndRowNo(preCode, Integer.valueOf(rowNo));
			warehouseVolumeMap = new HashMap<String, Map<String, Object>>();
			// 将数据放到map中
			for (Map<String, Object> itemCode : warehouseVolumeList) {
				warehouseVolumeMap.put((String) itemCode.get("warehouseCode"), itemCode);
			}

			// 循环对应层填充数据
			leftRowList = new ArrayList<Map<String, String>>();
			rightRowList = new ArrayList<Map<String, String>>();
			for (int i = 0; i < tempLayer; i++) {
				layWareDataLeft = new HashMap<String, String>();
				layWareDataRight = new HashMap<String, String>();
				// 循环对应列填充数据
				for (int j = 0; j < tempColumn; j++) {
					wholeCode = rowWarehouseCode + getTwoNumberStr(j + 1) + getTwoNumberStr(i + 1);
					pickGoodsPercent = 0;
					otherGoodsPercent = 0;
					cssClass = compareWarehouseGoodsDiff(pickWarehouseMap.get(wholeCode), pdaWarehouseMap.get(wholeCode));
					if (pickWarehouseMap.containsKey(wholeCode)) {
						pickGoodsPercent = (int) ((pickGoodsVolumeTotal.get(wholeCode) / (Double) rowMap.get(rowWarehouseCode)) * 100);
						otherGoodsPercent = (int) (((((BigDecimal) (warehouseVolumeMap.get(wholeCode).get("totalPackageVolume"))).doubleValue() - pickGoodsVolumeTotal
								.get(wholeCode)) / (Double) rowMap.get(rowWarehouseCode)) * 100);
						if (cssClass.equals("diffClass")) {
							diffNum = diffNum + 1;
							flag = true;
						}

						layWareDataLeft.put("column" + (j + 1), connectString(tempStr, cssClass, pickGoodsPercent, otherGoodsPercent, wholeCode));
					} else {
						if (warehouseVolumeMap.get(wholeCode) != null) {
							otherGoodsPercent = (int) ((((BigDecimal) (warehouseVolumeMap.get(wholeCode).get("totalPackageVolume"))).doubleValue() / (Double) rowMap
									.get(rowWarehouseCode)) * 100);
						}
						if (cssClass.equals("diffClass")) {
							diffNum = diffNum + 1;
							flag = true;
						}
						layWareDataLeft.put("column" + (j + 1), connectString(tempStr, cssClass, 0, otherGoodsPercent, wholeCode));
					}
					pickGoodsPercent = 0;
					otherGoodsPercent = 0;
					if (pdaWarehouseMap.containsKey(wholeCode)) {
						pickGoodsPercent = (int) ((pdaGoodsVolumeTotal.get(wholeCode) / (Double) rowMap.get(rowWarehouseCode)) * 100);
						otherGoodsPercent = (int) (((((BigDecimal) (warehouseVolumeMap.get(wholeCode).get("totalPackageVolume"))).doubleValue() - pdaGoodsVolumeTotal
								.get(wholeCode)) / (Double) rowMap.get(rowWarehouseCode)) * 100);
						layWareDataRight.put("column" + (j + 1), connectString(tempStr, cssClass, pickGoodsPercent, otherGoodsPercent, wholeCode));
					} else {
						if (warehouseVolumeMap.get(wholeCode) != null) {
							otherGoodsPercent = (int) ((((BigDecimal) (warehouseVolumeMap.get(wholeCode).get("totalPackageVolume"))).doubleValue() / (Double) rowMap
									.get(rowWarehouseCode)) * 100);
						}
						layWareDataRight.put("column" + (j + 1), connectString(tempStr, cssClass, 0, otherGoodsPercent, wholeCode));
					}

				}
				leftRowList.add(layWareDataLeft);
				rightRowList.add(layWareDataRight);
			}
			if (flag) {
				// 说明该排有差异，记录进Map中
				diffRowMap.put(rowWarehouseCode, rowWarehouseCode);
			}

			leftRowMap.put(rowWarehouseCode, leftRowList);
			rightRowMap.put(rowWarehouseCode, rightRowList);
			leftAllRowList.add(leftRowMap);
			rightAllRowList.add(rightRowMap);
		}

		for (WarehouseInfo warehouseBean : warehouseTreeList) {
			if (warehouseBean.getIsRow() != null && warehouseBean.getIsRow().equals(1)) {
				// 说明该节点是排数据
				rowIdList.add(warehouseBean.getWarehouseId());
				if (diffRowMap.containsKey(warehouseBean.getWarehouseCode())) {
					diffRowList.add(warehouseBean.getWarehouseId());
				}
			}
		}

		// 组装返回数据
		bean.setValue("warehouseTreeList", warehouseTreeList);
		bean.setValue("leftPanelDataSet", leftAllRowList);
		bean.setValue("rightPanelDataSet", rightAllRowList);
		bean.setValue("leftGoodsList", pickWarehouseMap);
		bean.setValue("rightGoodsList", pdaWarehouseMap);
		bean.setValue("diffNum", diffNum);
		bean.setValue("diffRowList", diffRowList);
		bean.setValue("pdaGoodsNumTotal", pdaGoodsNumTotal);
		bean.setValue("pdaGoodsVolumeSum", pdaGoodsVolumeSum);
		bean.setValue("isEqual", isEqual);
		bean.setValue("rowIdList", rowIdList);
		result.add(bean);
		return result;
	}

	/**
	 *
	 * 根据传入的条件动态组装字符串数据
	 *
	 * @param tempStr
	 * @param cssClass
	 * @param pickGoodsPercent
	 * @param otherGoodsPercent
	 * @param name
	 * @return
	 */
	// @@check 为何有前端代码，前端代码应该由前端负责 - Tony
	private static String connectString(StringBuffer tempStr, String cssClass, int pickGoodsPercent, int otherGoodsPercent, String name) {
		tempStr.delete(0, tempStr.length());
		tempStr.append("<div class='col-sm-12'><div class='").append(cssClass).append(" warecode'>");
		tempStr.append(name).append("</div><div class='per col-sm-12'><p class='per1' style='width:").append(pickGoodsPercent);
		tempStr.append("%'></p><p class='per2' style='width:").append(otherGoodsPercent);
		tempStr.append("%'></p><p class='per3' style='width:").append(100 - pickGoodsPercent - otherGoodsPercent);
		tempStr.append("%'></p></div></div>");
		return tempStr.toString();
	}

	/**
	 *
	 * 库位中排、列、层的编码规则为2位
	 *
	 * @param num 数字
	 * @return 如果是1位数字则在前面填充0
	 */
	private static String getTwoNumberStr(int num) {
		if (num < 10) {
			return "0" + num;
		} else {
			return num + "";
		}
	}

	/**
	 *
	 * 对比拣货清单商品跟实际pda拣货商品清单数据
	 *
	 * @param pickListGoods
	 * @param pdaListGoods
	 * @return 0：商品数量和类型匹配 1：不匹配
	 */
	private static String compareGoodsDataIsEqual(List<IDynamicEntity> pickListGoods, List<IDynamicEntity> pdaListGoods) {
		// 默认匹配
		String flag = "0";
		// 拣货单中对应商品及数量(key:商品ID ，value:商品数量)
		Map<String, Integer> pickGoodsMap = new HashMap<String, Integer>();
		// pda扫描单中对应商品及数量(key:商品ID ，value:商品数量)
		Map<String, Integer> pdaGoodsMap = new HashMap<String, Integer>();
		String goodsId;
		for (Map<String, Object> pickdGoodBean : pickListGoods) {
			goodsId = pickdGoodBean.get("goodsId").toString();
			if (pickGoodsMap.containsKey(goodsId)) {
				pickGoodsMap.put(goodsId, pickGoodsMap.get(goodsId) + 1);
			} else {
				pickGoodsMap.put(goodsId, 1);
			}
		}
		for (Map<String, Object> pickdGoodBean : pdaListGoods) {
			goodsId = pickdGoodBean.get("goodsId").toString();
			if (pdaGoodsMap.containsKey(goodsId)) {
				pdaGoodsMap.put(goodsId, pdaGoodsMap.get(goodsId) + 1);
			} else {
				pdaGoodsMap.put(goodsId, 1);
			}
		}
		// 数据组装完成，开始比较
		if (pickGoodsMap.keySet().size() == pdaGoodsMap.keySet().size()) {
			for (String key : pickGoodsMap.keySet()) {
				if (!pickGoodsMap.get(key).equals(pdaGoodsMap.get(key))) {
					flag = "1";
					break;
				}
			}
		} else {
			flag = "1";
		}
		return flag;
	}

	/**
	 *
	 * 比较订单库位商品数据和pda实际操作商品数据差异
	 *
	 * @param orderGoods 订单库位商品数据
	 * @param pdaUpGoods pda实际操作商品数据
	 *
	 * @return String 'diffClass'：有差异 'normalClass':无差异
	 */
	public static String compareWarehouseGoodsDiff(List<Map<String, Object>> orderGoods, List<Map<String, Object>> pdaUpGoods) {
		String diff = "diffClass";
		String normal = "normalClass";
		if (orderGoods == null && pdaUpGoods == null) {
			// 都为空，无差异
			return normal;
		} else if (orderGoods == null && pdaUpGoods != null) {
			// 有一边为空，有差异
			return diff;
		} else if (orderGoods != null && pdaUpGoods == null) {
			// 有一边为空，有差异
			return diff;
		} else {
			// 都不为空时进行
			if (orderGoods.size() != pdaUpGoods.size()) {
				// 数据数量不同，有差异
				return diff;
			} else {
				int length = orderGoods.size();
				int orderGoodId = 0;
				int pdaGoodId = 0;
				for (int i = 0; i < length; i++) {
					orderGoodId = (Integer) orderGoods.get(i).get("goodsId");
					pdaGoodId = (Integer) pdaUpGoods.get(i).get("goodsId");
					if (orderGoodId != pdaGoodId) {
						return diff;
					}
				}
				return normal;
			}
		}
	}

	@Override
	public void deleteStockDetailByPickListGoods(List<Map<String, Object>> goodsList, Integer tenantId, String branchCode, Integer pickListId,
			Integer state) {

		// 删除库存表对应商品记录
		Map<String, Object> goodsBean;
		for (int i = 0; i < goodsList.size(); i++) {
			goodsBean = goodsList.get(i);
			goodsBean.put("tenantId", tenantId);
			goodsBean.put("branchCode", branchCode);
			stockoutConfirmDao.deleteStockDetailByPickListGoods(goodsBean);
		}

		// 修改对应出库订单状态为(2:已确认)
		stockoutConfirmDao.updateStockOutOrderConfirm(pickListId, state, tenantId);

		// 将有商品下架的库位中剩余的商品位置序号进行重新排序
		// 首先通过下架的商品找到需要进行排序修改的库位
		Map<String, String> map = new HashMap<String, String>();
		List<String> warehouseCodeList = new ArrayList<String>();
		String warehouseCode;
		for (Map<String, Object> tempBean : goodsList) {
			warehouseCode = (String) tempBean.get("warehouseCode");
			if (!map.containsKey(warehouseCode)) {
				map.put(warehouseCode, warehouseCode);
				warehouseCodeList.add(warehouseCode);
			}
		}
		// 查询条件
		Map<String, Object> condition = new HashMap<String, Object>();
		condition.put("tenantId", tenantId);
		condition.put("branchCode", branchCode);
		condition.put("warehouseCodes", warehouseCodeList);
		// 查询对应库位的所有商品信息列表
		List<IDynamicEntity> stockDetailGoodsList = stockoutConfirmDao.findStockDetailGoodsForWarehouseCodes(condition);
		// 需要进行对应序号修改的库存明细列表--用来循环执行最后的更新操作
		List<Map<String, Object>> needUpdateSeqNoGoodsList = new ArrayList<Map<String, Object>>();
		// 根据stockDetailGoodsList筛选出对应库位的对应商品数据(key:库位号 value:对应商品集合)
		Map<String, List<Map<String, Object>>> warehouseGoodsMap = new HashMap<String, List<Map<String, Object>>>();
		List<Map<String, Object>> wgoodsList;
		for (Map<String, Object> itemCode : stockDetailGoodsList) {
			warehouseCode = (String) itemCode.get("warehouseCode");
			// 截取库位排对应的库位code,目前默认按照列、层均是2位规则截取
			if (warehouseGoodsMap.containsKey(warehouseCode)) {
				if ((Integer) itemCode.get("seqNo") != warehouseGoodsMap.get(warehouseCode).size() + 1) {
					itemCode.put("seqNo", warehouseGoodsMap.get(warehouseCode).size() + 1);
					needUpdateSeqNoGoodsList.add(itemCode);
				}
				warehouseGoodsMap.get(warehouseCode).add(itemCode);
			} else {
				wgoodsList = new ArrayList<Map<String, Object>>();
				if ((Integer) itemCode.get("seqNo") != 1) {
					itemCode.put("seqNo", 1);
					needUpdateSeqNoGoodsList.add(itemCode);
				}
				wgoodsList.add(itemCode);
				warehouseGoodsMap.put(warehouseCode, wgoodsList);
			}
		}

		// 循环需要更改序号的库存明细进行对应序号更新
		for (Map<String, Object> conBean : needUpdateSeqNoGoodsList) {
			stockoutConfirmDao.updateStockDetailSeqNo(conBean);
		}
	}
}

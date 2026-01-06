/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.stockout.pickup.entity.PickListDetail;

/**
 *
 * 生生拣货清单工具类，组装拣货清单商品数据
 *
 * @author swing.luo
 */
public class PickingListUtils {

	/**
	 * 拣货清单详细信息
	 */
	private List<PickListDetail> detailList = null;

	/**
	 * 商品信息
	 */
	private List<Goods> goodsList = null;

	public PickingListUtils(List<PickListDetail> detailList, List<Goods> goodsList) {
		this.detailList = detailList;
		this.goodsList = goodsList;
	}

	private Map<Integer, Goods> goodsMap = new HashMap<Integer, Goods>();

	private Map<Integer, OrderGoods> orderGoodsMap = new HashMap<Integer, OrderGoods>();

	/**
	 *
	 * 初始化数据
	 *
	 */
	private void initData() {
		if (detailList == null || detailList.isEmpty()) {
			throw new CLException("w4000");
		}

		if (goodsList == null || goodsList.isEmpty()) {
			throw new CLException("w4001");
		}

		for (Goods goods : goodsList) {
			goodsMap.put(goods.getGoodsId(), goods);
		}
	}

	/**
	 *
	 * 构建拣货清单列表
	 *
	 * @return
	 */
	public List<OrderGoods> builder() {
		List<OrderGoods> orderGoodsList = null;
		PickListDetail detail = null;
		OrderGoods orderGoods = null;
		try {
			// 初始化数据
			initData();
			// 计算拣货清单数据
			orderGoodsList = new ArrayList<OrderGoods>();
			for (int i = 0; i < detailList.size(); i++) {
				detail = detailList.get(i);
				orderGoods = toOrderGoods(detail);
				orderGoodsList.add(orderGoods);
			}
		} catch (Exception e) {
			throw e;
		} finally {
			detail = null;
			orderGoods = null;
		}
		return orderGoodsList;
	}

	/**
	 * 将库存与商品信息转换为ExtGoods
	 *
	 * @param detail
	 * @return
	 */
	private OrderGoods toOrderGoods(PickListDetail detail) {
		OrderGoods orderGoods = null;
		Goods goods = null;
		try {
			orderGoods = new OrderGoods();
			goods = goodsMap.get(detail.getGoodsId());
			BeanUtils.copyProperties(goods,orderGoods );
			orderGoods.setQuantity(1);
			orderGoods.setWarehouseCode(detail.getWareHouseCode());
			orderGoods.setGoodsNo(detail.getGoodsNo());
			orderGoods.setPickListCode(detail.getPickListCode());
			orderGoods.setOperateTime(DateUtil.formatISODate(detail.getOperateTime()));
			return orderGoods;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			goods = null;
			orderGoods = null;
		}
		return null;
	}

	/**
	 *
	 * 释放内存
	 *
	 */
	public void release() {
		if (detailList != null) {
			detailList.clear();
			detailList = null;
		}
		if (goodsList != null) {
			goodsList.clear();
			goodsList = null;
		}
		if (goodsMap != null) {
			goodsMap.clear();
			goodsMap = null;
		}
		if (orderGoodsMap != null) {
			orderGoodsMap.clear();
			orderGoodsMap = null;
		}
	}
}

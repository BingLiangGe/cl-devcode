/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.GoodsMain;
import com.chenlai.cloud.wms.goods.entity.GoodsSub;

/**
 * 货物的工具类
 * 
 * @author swing.luo
 */

public class GoodsUtil {

	private static Logger logger = Logger.getLogger(GoodsUtil.class);

	/**
	 * 
	 * 构建数据
	 *
	 */
	public static List<GoodsMain> builder(List<Goods> goodsList) {
		List<GoodsMain> goodsMainList = null;
		Map<String, GoodsMain> goodsMainData = null;
		String code = null;
		GoodsMain main = null;
		try {
			if (goodsList == null || goodsList.isEmpty()) {
				return new ArrayList<GoodsMain>();
			}
			goodsMainList = new ArrayList<GoodsMain>();
			goodsMainData = new HashMap<String, GoodsMain>();
			for (Goods goods : goodsList) {
				code = goods.getBarCode() + "-" + goods.getCustomerId();
				if (StringUtils.isBlank(code)) {
					continue;
				}
				main = goodsMainData.get(code);
				if (main == null) {
					main = createGoodsMain(goods);
					// 存放数据
					goodsMainData.put(code, main);
					goodsMainList.add(main);
				} else {
					addGoodsMain(main, goods);
				}
			}
			return goodsMainList;
		} finally {
			if (goodsMainData != null) {
				goodsMainData.clear();
				goodsMainData = null;
			}
			goodsMainData = null;
			code = null;
			main = null;
		}
	}

	/**
	 * 
	 * 将GoodsMain对象解析为Goods，可以用于保存到数据
	 *
	 * @param goodsMainList
	 * @return
	 */
	public static List<Goods> parser(List<GoodsMain> goodsMainList) {
		List<Goods> goodsList = null;
		List<GoodsSub> children = null;
		try {
			if (goodsMainList == null || goodsMainList.isEmpty()) {
				return null;
			}
			goodsList = new ArrayList<Goods>();
			for (GoodsMain goodsMain : goodsMainList) {
				children = goodsMain.getChildren();
				if (children == null || children.isEmpty()) {
					continue;
				}
				for (GoodsSub soodsSub : children) {
					goodsList.add(converToGoods(goodsMain, soodsSub));
				}
			}
			return goodsList;
		} finally {
			goodsList = null;
			children = null;
		}
	}

	/**
	 * 
	 * 创建货物主信息对象
	 *
	 * @param goods
	 * @return
	 */
	private static GoodsMain createGoodsMain(Goods goods) {
		GoodsMain main = null;
		try {
			main = new GoodsMain();
			main.setTenantId(goods.getTenantId());
			main.setGoodsName(goods.getGoodsName());
			main.setBranchCode(goods.getBranchCode());
			main.setGoodsTypeId(goods.getGoodsTypeId());
			main.setPackageTypeId(goods.getPackageTypeId());
			main.setUnitWeight(goods.getUnitWeight());
			main.setUnitVolume(goods.getUnitVolume());
			main.setSupplierName(goods.getSupplierName());
			main.setCustomerId(goods.getCustomerId());
			main.setBarCode(goods.getBarCode());
			main.setBrand(goods.getBrand());
			main.setImgUrl(goods.getImgUrl());
			main.setRemark(goods.getRemark());
			main.setLength(goods.getLength());
			main.setWidth(goods.getWidth());
			main.setHeight(goods.getHeight());
			// 设置子货物
			addGoodsMain(main, goods);
		} catch (Exception e) {
			logger.error("复制对象属性错误", e);
			throw new CLException(e, "p0000", MessageHelper.getMessage("p0000"));
		}
		return main;
	}

	/**
	 * 
	 * 创建货物主信息对象
	 *
	 * @param goods
	 * @return
	 */
	private static void addGoodsMain(GoodsMain main, Goods goods) {
		List<GoodsSub> children = null;
		GoodsSub goodsSub = null;
		try {
			children = main.getChildren();
			if (children == null) {
				children = new ArrayList<GoodsSub>();
				main.setChildren(children);
			}
			goodsSub = new GoodsSub();
			goodsSub.setGoodsId(goods.getGoodsId());
			goodsSub.setGoodsCode(goods.getGoodsCode());
			goodsSub.setExt1(goods.getExt1());
			goodsSub.setExt2(goods.getExt2());
			goodsSub.setExt3(goods.getExt3());
			goodsSub.setExt4(goods.getExt4());
			goodsSub.setExt5(goods.getExt5());
			goodsSub.setExt6(goods.getExt6());
			goodsSub.setExt7(goods.getExt7());
			goodsSub.setExt8(goods.getExt8());
			goodsSub.setExt9(goods.getExt9());
			goodsSub.setExt10(goods.getExt10());
			children.add(goodsSub);
		} catch (Exception e) {
			logger.error("复制对象属性错误", e);
			throw new CLException(e, "p0000", MessageHelper.getMessage("p0000"));
		} finally {
			children = null;
			goodsSub = null;
		}
	}

	/**
	 * 
	 * 将main的属性设置到goods对象中
	 *
	 * @param goods
	 * @param goodsMain
	 */
	private static Goods converToGoods(GoodsMain goodsMain, GoodsSub goodsSub) {
		Goods goods = null;
		try {
			goods = new Goods();
			// 设置货物主属性
			goods.setTenantId(goodsMain.getTenantId());
			goods.setGoodsName(goodsMain.getGoodsName());
			goods.setBranchCode(goodsMain.getBranchCode());
			goods.setGoodsTypeId(goodsMain.getGoodsTypeId());
			goods.setPackageTypeId(goodsMain.getPackageTypeId());
			goods.setUnitWeight(goodsMain.getUnitWeight());
			goods.setUnitVolume(goodsMain.getUnitVolume());
			goods.setSupplierName(goodsMain.getSupplierName());
			goods.setCustomerId(goodsMain.getCustomerId());
			goods.setBarCode(goodsMain.getBarCode());
			goods.setBrand(goodsMain.getBrand());
			goods.setImgUrl(goodsMain.getImgUrl());
			goods.setRemark(goodsMain.getRemark());
			goods.setLength(goodsMain.getLength());
			goods.setWidth(goodsMain.getWidth());
			goods.setHeight(goodsMain.getHeight());
			// 设置sub属性
			goods.setGoodsId(goodsSub.getGoodsId());
			goods.setGoodsCode(goodsSub.getGoodsCode());
			goods.setExt1(goodsSub.getExt1());
			goods.setExt2(goodsSub.getExt2());
			goods.setExt3(goodsSub.getExt3());
			goods.setExt4(goodsSub.getExt4());
			goods.setExt5(goodsSub.getExt5());
			goods.setExt6(goodsSub.getExt6());
			goods.setExt7(goodsSub.getExt7());
			goods.setExt8(goodsSub.getExt8());
			goods.setExt9(goodsSub.getExt9());
			goods.setExt10(goodsSub.getExt10());
			// 主货物信息状态为新增，那子项必须为新增
			if (goodsMain.inserted()) {
				goods.setRs(goodsMain.getRs());
			} else if (goodsMain.deleted()) {
				// 主货物为删除，那自货物状态必须为删除
				goods.setRs(goodsMain.getRs());
			} else {
				// 判断子货物信息的状态是否为新增，删除，修改，如果不是则设置主数据的状态
				if (goodsSub.inserted() || goodsSub.updated() || goodsSub.deleted()) {
					goods.setRs(goodsSub.getRs());
				} else {
					goods.setRs(goodsMain.getRs());
				}
			}
			return goods;
		} catch (Exception e) {
			throw new CLException(e, "p0000", MessageHelper.getMessage("p0000"));
		} finally {
			goods = null;
		}
	}
}
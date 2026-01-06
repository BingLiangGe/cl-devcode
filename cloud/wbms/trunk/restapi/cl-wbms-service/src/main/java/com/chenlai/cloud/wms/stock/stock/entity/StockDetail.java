/*
\ * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.wms.stock.stock.entity;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 货物库存类
 * 
 * @author Bill Xu
 */
public class StockDetail extends AbstractStaticEntity {

	// 主键
	private Integer stockDetailId;

	// 租户ID
	private Integer tenantId;

	// 租户编号
	private String tenantCode;

	// 仓库编号
	private String branchCode;

	// 订单ID
	private Integer orderId;

	// 订单编号
	private String orderNo;

	// 商品ID
	private Integer goodsId;

	// 商品编号
	private String goodsCode;

	// 商品名称
	private String goodsName;

	// 库位号
	private String warehouseCode;

	// 序号
	private Integer seqNo;

	// 数量
	private Integer quantity;

	// 库存类型
	private String stockType;

	// 库位码前缀
	private String prefixCode;

	private Integer rowNo;

	private Integer columnNo;

	private Integer layerNo;

	private Date stockinTime;

	private List<String> seqNos;

	private Integer customerId;

	private String goodsNo;

	private Integer ngMark;

	private Integer state;

	private Integer pickSeqno;// Swing 为拣货备用字段

	/**
	 * 货物属性 ｛"属性名":"值","xxx":"xxx"｝
	 */
	private String goodsSku;// 货物属性，json串

	private String goodsImgUrl;// 货物图片

	/**
	 * 包装id
	 */
	private Integer packageTypeId;

	private Integer allStockQuantity;

	/**
	 * 
	 * 货物不合格标示
	 * 
	 * @author infi.wang
	 */
	public enum StockDetailNgMark {
		QUALIFIED(1, "合格"), UNQUALIFIED(2, "不合格");
		private int value;

		private String name;

		private StockDetailNgMark(int value, String name) {
			this.value = value;
			this.name = name;
		}

		public int getValue() {
			return value;
		}

		public String getName() {
			return name;
		}
	}

	/**
	 * 
	 * 库位详情状态枚举值
	 * 
	 * @author swing.luo
	 */
	public enum StockDetailState {

		PREDISTRIBUTION(0, "收货中"), ARRIVE(1, "到货"), IN_UP(2, "预分配"), AVAILABLE(3, "可用库存"), WAIT_DOWN(4, "待下架"), WAIT_OUT(5, "待出库"), OUT_STOCK(6, "出库");

		private int value;

		private String name;

		private StockDetailState(int value, String name) {
			this.value = value;
			this.name = name;
		}

		public int getValue() {
			return value;
		}

		public String getName() {
			return name;
		}
	}

	/**
	 * 获取客户ID
	 *
	 * @return customerId 客户ID
	 */
	public Integer getCustomerId() {
		return customerId;
	}

	/**
	 * 设置客户ID
	 *
	 * @param customerId 客户ID
	 */
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}

	/**
	 * 获取/序列号集合
	 *
	 * @return seqNos /序列号集合
	 */
	public List<String> getSeqNos() {
		return seqNos;
	}

	/**
	 * 设置/序列号集合
	 *
	 * @param seqNos /序列号集合
	 */
	public void setSeqNos(List<String> seqNos) {
		this.seqNos = seqNos;
	}

	/**
	 * 获取排
	 *
	 * @return rowNo 排
	 */
	public Integer getRowNo() {
		return rowNo;
	}

	/**
	 * 设置排
	 *
	 * @param rowNo 排
	 */
	public void setRowNo(Integer rowNo) {
		this.rowNo = rowNo;
	}

	/**
	 * 获取列
	 *
	 * @return columnNo 列
	 */
	public Integer getColumnNo() {
		return columnNo;
	}

	/**
	 * 设置列
	 *
	 * @param columnNo 列
	 */
	public void setColumnNo(Integer columnNo) {
		this.columnNo = columnNo;
	}

	/**
	 * 获取层
	 *
	 * @return layerNo 层
	 */
	public Integer getLayerNo() {
		return layerNo;
	}

	/**
	 * 设置层
	 *
	 * @param layerNo 层
	 */
	public void setLayerNo(Integer layerNo) {
		this.layerNo = layerNo;
	}

	/**
	 * 获取入库时间
	 *
	 * @return stockinTime 入库时间
	 */
	public Date getStockinTime() {
		return stockinTime;
	}

	/**
	 * 设置入库时间
	 *
	 * @param stockinTime 入库时间
	 */
	public void setStockinTime(Date stockinTime) {
		this.stockinTime = stockinTime;
	}

	public Integer getStockDetailId() {
		return stockDetailId;
	}

	public void setStockDetailId(Integer stockDetailId) {
		this.stockDetailId = stockDetailId;
	}

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public String getTenantCode() {
		return tenantCode;
	}

	public void setTenantCode(String tenantCode) {
		this.tenantCode = tenantCode;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public Integer getOrderId() {
		return orderId;
	}

	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	public String getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public Integer getGoodsId() {
		return goodsId;
	}

	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	public String getGoodsCode() {
		return goodsCode;
	}

	public void setGoodsCode(String goodsCode) {
		this.goodsCode = goodsCode;
	}

	public String getGoodsName() {
		return goodsName;
	}

	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}

	public String getWarehouseCode() {
		return warehouseCode;
	}

	public void setWarehouseCode(String warehouseCode) {
		this.warehouseCode = warehouseCode;
	}

	public Integer getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(Integer seqNo) {
		this.seqNo = seqNo;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public String getStockType() {
		return stockType;
	}

	public void setStockType(String stockType) {
		this.stockType = stockType;
	}

	/**
	 * 
	 * 获取 库位码前缀
	 *
	 * @return 库位码前缀
	 */
	public String getPrefixCode() {
		return prefixCode;
	}

	/**
	 * 
	 * 设置 库位码前缀
	 *
	 * @param prefixCode库位码前缀
	 */
	public void setPrefixCode(String prefixCode) {
		this.prefixCode = prefixCode;
	}

	/**
	 * 设置货物编号
	 *
	 * @param goodsNo 货物编号
	 */
	public void setGoodsNo(String goodsNo) {
		this.goodsNo = goodsNo;
	}

	/**
	 * 获取货物编号
	 *
	 * @return goodsNo 货物编号
	 */
	public String getGoodsNo() {
		return this.goodsNo;
	}

	/**
	 * 设置不合格标识#1-合格, 2-不合格
	 *
	 * @param ngMark 不合格标识#1-合格, 2-不合格
	 */
	public void setNgMark(Integer ngMark) {
		this.ngMark = ngMark;
	}

	/**
	 * 获取不合格标识#1-合格, 2-不合格
	 *
	 * @return ngMark 不合格标识#1-合格, 2-不合格
	 */
	public Integer getNgMark() {
		return this.ngMark;
	}

	/**
	 * 设置货物状态
	 *
	 * @param state 货物状态
	 */
	public void setState(Integer state) {
		this.state = state;
	}

	/**
	 * 获取货物状态
	 *
	 * @return state 货物状态
	 */
	public Integer getState() {
		return this.state;
	}

	/**
	 * Swing 为拣货备用字段 设置拣货序号#warehousecode与库位路线中间表pub_warehousesequence里排序比较后产生
	 *
	 * @param pickSeqno 拣货序号#warehousecode与库位路线中间表pub_warehousesequence里排序比较后产生
	 */
	public void setPickSeqno(Integer pickSeqno) {
		this.pickSeqno = pickSeqno;
	}

	/**
	 * Swing 为拣货备用字段 获取拣货序号#warehousecode与库位路线中间表pub_warehousesequence里排序比较后产生
	 *
	 * @return pickSeqno 拣货序号#warehousecode与库位路线中间表pub_warehousesequence里排序比较后产生
	 */
	public Integer getPickSeqno() {
		return this.pickSeqno;
	}

	/**
	 * 
	 * 货物属性 ｛"属性名":"值","xxx":"xxx"｝ add by gavinzhou
	 * 
	 * @param goodsSku
	 */
	public String getGoodsSku() {
		return goodsSku;
	}

	/**
	 * 
	 * 货物属性 ｛"属性名":"值","xxx":"xxx"｝ add by gavinzhou
	 * 
	 * @param goodsSku
	 */
	public void setGoodsSku(String goodsSku) {
		this.goodsSku = goodsSku;
	}

	/**
	 * 
	 * 货物图片 add by gavinzhou
	 *
	 * @return
	 */
	public String getGoodsImgUrl() {
		return goodsImgUrl;
	}

	/**
	 * 
	 * 货物图片 add by gavinzhou
	 *
	 * @param goodsImgUrl
	 */
	public void setGoodsImgUrl(String goodsImgUrl) {
		this.goodsImgUrl = goodsImgUrl;
	}

	public Integer getPackageTypeId() {
		return packageTypeId;
	}

	public void setPackageTypeId(Integer packageTypeId) {
		this.packageTypeId = packageTypeId;
	}

	/**
	 * 
	 * 不区分货物状态的库存数量
	 *
	 * @return
	 */
	public Integer getAllStockQuantity() {
		return allStockQuantity;
	}

	/**
	 * 
	 * 不区分货物状态的库存数量
	 *
	 * @param allStockQuantity
	 */
	public void setAllStockQuantity(Integer allStockQuantity) {
		this.allStockQuantity = allStockQuantity;
	}

}

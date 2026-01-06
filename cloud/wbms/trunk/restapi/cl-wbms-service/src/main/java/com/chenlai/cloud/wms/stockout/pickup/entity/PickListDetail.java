/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockout.pickup.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 拣货清单详情
 * 
 * @author swing.luo
 */
public class PickListDetail extends AbstractStaticEntity {

	private Integer pickListId;

	private String pickListCode;

	private Integer tenantId;

	private Integer orderId;

	private Integer goodsId;

	private String goodsCode;

	private String goodsName;

	private String wareHouseCode;

	private Integer quantity;

	private Integer stockDetailId;

	private String goodsNo;

	private Integer ngMark;

	private Integer pickSeqno;

	/**
	 * 拣货单操作时间
	 */
	private java.util.Date operateTime;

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
	 * 设置拣货序号#warehousecode与库位路线中间表pub_warehousesequence里排序比较后产生
	 *
	 * @param pickSeqno 拣货序号#warehousecode与库位路线中间表pub_warehousesequence里排序比较后产生
	 */
	public void setPickSeqno(Integer pickSeqno) {
		this.pickSeqno = pickSeqno;
	}

	/**
	 * 获取拣货序号#warehousecode与库位路线中间表pub_warehousesequence里排序比较后产生
	 *
	 * @return pickSeqno 拣货序号#warehousecode与库位路线中间表pub_warehousesequence里排序比较后产生
	 */
	public Integer getPickSeqno() {
		return this.pickSeqno;
	}

	/**
	 * 设置拣货单id
	 *
	 * @param pickListId 拣货单id
	 */
	public void setPickListId(Integer pickListId) {
		this.pickListId = pickListId;
	}

	/**
	 * 获取拣货单id
	 *
	 * @return pickListId 拣货单id
	 */
	public Integer getPickListId() {
		return this.pickListId;
	}

	/**
	 * 获取拣货单编号
	 * 
	 * @return pickListCode 拣货单编号
	 */
	public String getPickListCode() {
		return pickListCode;
	}

	/**
	 * 设置拣货单编号
	 * 
	 * @param pickListCode 拣货单编号
	 */
	public void setPickListCode(String pickListCode) {
		this.pickListCode = pickListCode;
	}

	/**
	 * 设置租户id
	 *
	 * @param tenantId 租户id
	 */
	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	/**
	 * 获取租户id
	 *
	 * @return tenantId 租户id
	 */
	public Integer getTenantId() {
		return this.tenantId;
	}

	/**
	 * 设置出库订单号
	 *
	 * @param orderId 出库订单号
	 */
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	/**
	 * 获取出库订单号
	 *
	 * @return orderId 出库订单号
	 */
	public Integer getOrderId() {
		return this.orderId;
	}

	/**
	 * 设置货物id
	 *
	 * @param goodsId 货物id
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 获取货物id
	 *
	 * @return goodsId 货物id
	 */
	public Integer getGoodsId() {
		return this.goodsId;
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

	/**
	 * 设置仓库编号
	 *
	 * @param wareHouseCode 仓库编号
	 */
	public void setWareHouseCode(String wareHouseCode) {
		this.wareHouseCode = wareHouseCode;
	}

	/**
	 * 获取仓库编号
	 *
	 * @return wareHouseCode 仓库编号
	 */
	public String getWareHouseCode() {
		return this.wareHouseCode;
	}

	/**
	 * 设置拣货数量
	 *
	 * @param quantity 拣货数量
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * 获取拣货数量
	 *
	 * @return quantity 拣货数量
	 */
	public Integer getQuantity() {
		return this.quantity;
	}

	/**
	 * 
	 * 获取 库存明细id
	 *
	 * @return
	 */
	public Integer getStockDetailId() {
		return stockDetailId;
	}

	/**
	 * 设置 库存明细id
	 *
	 * @param stockDetailId
	 */
	public void setStockDetailId(Integer stockDetailId) {
		this.stockDetailId = stockDetailId;
	}

	/**
	 * 获取拣货单操作时间
	 *
	 * @return
	 */
	public java.util.Date getOperateTime() {
		return operateTime;
	}

	/**
	 * 
	 * 设置拣货单操作时间
	 *
	 * @param operateTime
	 */
	public void setOperateTime(java.util.Date operateTime) {
		this.operateTime = operateTime;
	}

}

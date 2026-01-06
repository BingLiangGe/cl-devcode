/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 货物子属性
 * 
 * @author swing.luo
 */
public class GoodsSub extends AbstractStaticEntity {

	private Integer goodsId;

	private String goodsCode;

	private String ext1;

	private String ext2;

	private String ext3;

	private String ext4;

	private String ext5;

	private String ext6;

	private String ext7;

	private String ext8;

	private String ext9;

	private String ext10;

	/**
	 * 获取货物ID#自增长
	 *
	 * @return goodsId 货物ID#自增长
	 */
	public Integer getGoodsId() {
		return goodsId;
	}

	/**
	 * 设置货物ID#自增长
	 *
	 * @param goodsId 货物ID#自增长
	 */
	public void setGoodsId(Integer goodsId) {
		this.goodsId = goodsId;
	}

	/**
	 * 获取货物代码#条形码也是这个
	 *
	 * @return goodsCode 货物代码#条形码也是这个
	 */
	public String getGoodsCode() {
		return goodsCode;
	}

	/**
	 * 设置货物代码#条形码也是这个
	 *
	 * @param goodsCode 货物代码#条形码也是这个
	 */
	public void setGoodsCode(String goodsCode) {
		this.goodsCode = goodsCode;
	}

	/**
	 * 获取扩展字段1
	 *
	 * @return ext1 扩展字段1
	 */
	public String getExt1() {
		return ext1;
	}

	/**
	 * 设置扩展字段1
	 *
	 * @param ext1 扩展字段1
	 */
	public void setExt1(String ext1) {
		this.ext1 = ext1;
	}

	/**
	 * 获取扩展字段2
	 *
	 * @return ext2 扩展字段2
	 */
	public String getExt2() {
		return ext2;
	}

	/**
	 * 设置扩展字段2
	 *
	 * @param ext2 扩展字段2
	 */
	public void setExt2(String ext2) {
		this.ext2 = ext2;
	}

	/**
	 * 获取扩展字段3
	 *
	 * @return ext3 扩展字段3
	 */
	public String getExt3() {
		return ext3;
	}

	/**
	 * 设置扩展字段3
	 *
	 * @param ext3 扩展字段3
	 */
	public void setExt3(String ext3) {
		this.ext3 = ext3;
	}

	/**
	 * 获取扩展字段4
	 *
	 * @return ext4 扩展字段4
	 */
	public String getExt4() {
		return ext4;
	}

	/**
	 * 设置扩展字段4
	 *
	 * @param ext4 扩展字段4
	 */
	public void setExt4(String ext4) {
		this.ext4 = ext4;
	}

	/**
	 * 获取扩展字段5
	 *
	 * @return ext5 扩展字段5
	 */
	public String getExt5() {
		return ext5;
	}

	/**
	 * 设置扩展字段5
	 *
	 * @param ext5 扩展字段5
	 */
	public void setExt5(String ext5) {
		this.ext5 = ext5;
	}

	/**
	 * 设置根据货物类型产生的属性值
	 *
	 * @param ext6 根据货物类型产生的属性值
	 */
	public void setExt6(String ext6) {
		this.ext6 = ext6;
	}

	/**
	 * 获取根据货物类型产生的属性值
	 *
	 * @return ext6 根据货物类型产生的属性值
	 */
	public String getExt6() {
		return this.ext6;
	}

	/**
	 * 设置根据货物类型产生的属性值
	 *
	 * @param ext7 根据货物类型产生的属性值
	 */
	public void setExt7(String ext7) {
		this.ext7 = ext7;
	}

	/**
	 * 获取根据货物类型产生的属性值
	 *
	 * @return ext7 根据货物类型产生的属性值
	 */
	public String getExt7() {
		return this.ext7;
	}

	/**
	 * 设置根据货物类型产生的属性值
	 *
	 * @param ext8 根据货物类型产生的属性值
	 */
	public void setExt8(String ext8) {
		this.ext8 = ext8;
	}

	/**
	 * 获取根据货物类型产生的属性值
	 *
	 * @return ext8 根据货物类型产生的属性值
	 */
	public String getExt8() {
		return this.ext8;
	}

	/**
	 * 设置根据货物类型产生的属性值
	 *
	 * @param ext9 根据货物类型产生的属性值
	 */
	public void setExt9(String ext9) {
		this.ext9 = ext9;
	}

	/**
	 * 获取根据货物类型产生的属性值
	 *
	 * @return ext9 根据货物类型产生的属性值
	 */
	public String getExt9() {
		return this.ext9;
	}

	/**
	 * 设置根据货物类型产生的属性值
	 *
	 * @param ext10 根据货物类型产生的属性值
	 */
	public void setExt10(String ext10) {
		this.ext10 = ext10;
	}

	/**
	 * 获取根据货物类型产生的属性值
	 *
	 * @return ext10 根据货物类型产生的属性值
	 */
	public String getExt10() {
		return this.ext10;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.order.entity;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 欲分拣统计对象
 * 
 * @author swing.luo
 */
public class OrderStatistics extends AbstractStaticEntity {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = -6330109313052028891L;

	private Integer countNum = 0;

	private Integer unsortNum = 0;

	private Integer successNum = 0;

	private Integer faildNum = 0;

	private Integer systemNum = 0;

	private Integer manualNum = 0;

	/**
	 * 
	 * 总数
	 *
	 * @return
	 */
	public Integer getCountNum() {
		return countNum;
	}

	/**
	 * 
	 * 总数
	 *
	 * @param countNum
	 */
	public void setCountNum(Integer countNum) {
		this.countNum = countNum;
	}

	/**
	 * 
	 * 待分拣数量
	 *
	 * @return
	 */
	public Integer getUnsortNum() {
		return unsortNum;
	}

	/***
	 * 待分拣数量
	 *
	 * @param unsortNum
	 */
	public void setUnsortNum(Integer unsortNum) {
		this.unsortNum = unsortNum;
	}

	/**
	 * 分拣成功数量
	 *
	 * @return
	 */
	public Integer getSuccessNum() {
		return successNum;
	}

	/**
	 * 
	 * 分拣成功数量
	 *
	 * @param successNum
	 */
	public void setSuccessNum(Integer successNum) {
		this.successNum = successNum;
	}

	/**
	 * 
	 * 分拣失败数量
	 *
	 * @return
	 */
	public Integer getFaildNum() {
		return faildNum;
	}

	/**
	 * 
	 * 分拣失败数量
	 *
	 * @param faildNum
	 */
	public void setFaildNum(Integer faildNum) {
		this.faildNum = faildNum;
	}

	/**
	 * 
	 * 系统分拣数量
	 *
	 * @return
	 */
	public Integer getSystemNum() {
		return systemNum;
	}

	/**
	 * 
	 * 系统分拣数量
	 *
	 * @param systemNum
	 */
	public void setSystemNum(Integer systemNum) {
		this.systemNum = systemNum;
	}

	/**
	 * 
	 * 手工分拣数量
	 *
	 * @return
	 */
	public Integer getManualNum() {
		return manualNum;
	}

	/**
	 * 
	 * 手工分拣数量
	 *
	 * @param manualNum
	 */
	public void setManualNum(Integer manualNum) {
		this.manualNum = manualNum;
	}

}

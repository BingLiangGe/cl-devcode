/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.Date;
import java.util.List;

/**
 * 
 * 入库查询自定义实体类
 * 
 * @author abin.ge
 */
public class CustomerMaterialReceipts extends MaterialReceipts {

	private static final long serialVersionUID = 5070420518906300377L;

	private List<String> receiptsNos;

	private Date startTime;

	private Date endTime;

	/**
	 * 获取[入库单集合]
	 *
	 * @return receiptsNos 入库单集合
	 */
	public List<String> getReceiptsNos() {
		return receiptsNos;
	}

	/**
	 * 设置 入库单集合
	 * 
	 * @param receiptsNos 入库单集合
	 */
	public void setReceiptsNos(List<String> receiptsNos) {
		this.receiptsNos = receiptsNos;
	}

	/**
	 * 获取 查询开始时间
	 *
	 * @return startTime 查询开始时间
	 */
	public Date getStartTime() {
		return startTime;
	}

	/**
	 * 设置 查询开始时间
	 * 
	 * @param startTime 查询开始时间
	 */
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	/**
	 * 获取 查询结束时间
	 *
	 * @return endTime 查询结束时间
	 */
	public Date getEndTime() {
		return endTime;
	}

	/**
	 * 设置 查询结束时间
	 * 
	 * @param endTime 查询结束时间
	 */
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}
}

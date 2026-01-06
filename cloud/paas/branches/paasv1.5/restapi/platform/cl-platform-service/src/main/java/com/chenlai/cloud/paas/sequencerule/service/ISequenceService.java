/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.service;

import com.chenlai.cloud.paas.sequencerule.entity.Sequence;

/**
 * 流水号接口
 *
 * @author jerry.chen
 */
public interface ISequenceService {

	/**
	 * 获取最新流水号
	 *
	 * @return java.lang.Integer 最新流水号
	 */
	public Integer getMaxSequence(int tenantId, String boCode, String fieldCode, String prefixStr, String productCode);

	/**
	 * 流水号自动+1
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象
	 * @param fieldCode 字段名
	 */
	public void increaseMaxNum(int tenantId, String boCode, String fieldCode, String prefixStr, String productCode);

	/**
	 * 插入流水号
	 *
	 * @param sequence
	 */
	public void save(Sequence sequence);

	/**
	 * 判断是否存在
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象
	 * @param fieldCode 字段名
	 */
	public boolean exist(int tenantId, String boCode, String fieldCode, String prefixStr, String productCode);

	/**
	 * 查找流水号
	 *
	 * @param sequence
	 * @return Sequence
	 */
	public Sequence find(Sequence sequence);
}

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
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 业务属性编码
	 * @param prefixStr 流水号前缀
	 * @param productCode 产品编码
	 * @return
	 */
	public Integer getMaxSequence(int tenantId, String boCode, String fieldCode, String prefixStr, String productCode);

	/**
	 * 流水号自动+1
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 业务属性编码
	 * @param prefixStr 流水号前缀
	 * @param productCode 产品编码
	 */
	public void increaseMaxNum(int tenantId, String boCode, String fieldCode, String prefixStr, String productCode);

	/**
	 * 插入流水号
	 *
	 * @param sequence
	 */
	public void save(Sequence sequence);

	/**
	 * 查找流水号
	 *
	 * @param sequence
	 * @return Sequence
	 */
	public Sequence find(Sequence sequence);
}

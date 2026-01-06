/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.paas.IPaasMarker;
import com.chenlai.cloud.paas.sequencerule.entity.Sequence;

/**
 * 规则定义DAO接口
 */
public interface ISequenceDao extends IPaasMarker {

	/**
	 * 查询最大流水号
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象
	 * @param fieldCode 字段名
	 * @return Sequence
	 */
	public Sequence getMaxNum(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode, @Param("fieldCode") String fieldCode,
			@Param("prefixStr") String prefixStr, @Param("productCode") String productCode);

	/**
	 * 流水号自动+1
	 *
	 * @param tenantId
	 * @param boCode
	 * @param fieldCode
	 */
	public void increaseMaxNum(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode, @Param("fieldCode") String fieldCode,
			@Param("prefixStr") String prefixStr, @Param("productCode") String productCode);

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
	public List<Sequence> find(Sequence sequence);
}

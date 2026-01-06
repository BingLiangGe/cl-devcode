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
	 * 获取最新流水号
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 业务属性编码
	 * @param prefixStr 流水号前缀
	 * @param productCode 产品编码
	 * @return
	 */
	public Sequence getMaxNum(@Param("tenantId") Integer tenantId, @Param("boCode") String boCode, @Param("fieldCode") String fieldCode,
			@Param("prefixStr") String prefixStr, @Param("productCode") String productCode);

	/**
	 * 流水号自动+1
	 *
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param fieldCode 业务属性编码
	 * @param prefixStr 流水号前缀
	 * @param productCode 产品编码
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

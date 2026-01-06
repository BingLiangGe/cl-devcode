/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.ngscan.service;

import java.util.List;

import com.chenlai.cloud.wms.stockin.ngscan.entity.NgScan;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;

/**
 * 问题件服务接口
 *
 * @author gavinzhou
 */
public interface INgScanService {
	/**
	 *
	 * 保存
	 *
	 * @param ngScans
	 */
	public void saveNgScan(List<NgScan> ngScans);

	/**
	 * 查询不合格扫描
	 *
	 * @param scan 对象参数的传入
	 * @return
	 */
	public List<Scan> findNgScan(Scan scan);

	/**
	 * 根据租户ID与条码、所属仓库删除不合格扫描
	 *
	 * @param tenantId 租户ID
	 * @param goodsNo 条码
	 * @param branchCode 所属仓库
	 */
	public boolean delete(Integer tenantId, String goodsNo, String branchCode);

	/**
	 * 
	 * 批量修改货物为不合格标识
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param goodsNo
	 * @param ngMark
	 */
	public void updateByGoodsNos(Integer tenantId, String branchCode, List<String> goodsNos, Integer ngMark);
}

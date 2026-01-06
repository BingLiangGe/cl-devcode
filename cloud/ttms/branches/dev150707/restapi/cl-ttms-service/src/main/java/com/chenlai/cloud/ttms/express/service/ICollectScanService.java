package com.chenlai.cloud.ttms.express.service;

import java.util.List;

import com.chenlai.cloud.ttms.express.entity.CollectBill;

public interface ICollectScanService {

	/**
	 * 保存揽件扫描记录
	 *
	 * @param collectBills
	 */
	public void saveCollectBill(List<CollectBill> collectBills);

	/**
	 * 查找PDA揽件扫描记录
	 *
	 * @param tenantId - 租户ID
	 * @param billCode - 运单号
	 * @return List<PdaCollectScan>
	 */
	public List<CollectBill> findPdaCollectScan(Integer tenantId, String billCode);

	/**
	 * 查找PDA揽件扫描记录
	 *
	 * @param collectScan - 实体类
	 * @return List<PdaCollectScan>
	 */
	public List<CollectBill> findPdaCollectScan(CollectBill collectScan);
}

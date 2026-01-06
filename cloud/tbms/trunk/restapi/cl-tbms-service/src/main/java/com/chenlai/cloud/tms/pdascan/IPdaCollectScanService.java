package com.chenlai.cloud.tms.pdascan;

import java.util.List;

public interface IPdaCollectScanService {

	/**
	 * 保存揽件扫描记录
	 *
	 * @param collectBills
	 */
	public void saveCollectBill(List<PdaCollectScan> collectBills);

	/**
	 * 查找PDA揽件扫描记录
	 *
	 * @param tenantId - 租户ID
	 * @param billCode - 运单号
	 * @param branchCodeList - 本网点及下属网点编号集合
	 * @return List<PdaCollectScan>
	 */
	public List<PdaCollectScan> findPdaCollectScan(Integer tenantId, String billCode, List<String> branchCodeList);

}

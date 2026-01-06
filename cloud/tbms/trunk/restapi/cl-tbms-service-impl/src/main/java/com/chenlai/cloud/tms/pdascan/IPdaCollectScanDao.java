package com.chenlai.cloud.tms.pdascan;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * PDA揽件扫描查询
 *
 * @author jerry.chen
 */
public interface IPdaCollectScanDao extends ITbmsMarker {

	public void saveCollectBill(@Param("list") List<PdaCollectScan> collectBills);

	public List<PdaCollectScan> findPdaCollectScan(@Param("tenantId") Integer tenantId, @Param("billCode") String billCode,
			@Param("branchCodeList") List<String> branchCodeList);

}

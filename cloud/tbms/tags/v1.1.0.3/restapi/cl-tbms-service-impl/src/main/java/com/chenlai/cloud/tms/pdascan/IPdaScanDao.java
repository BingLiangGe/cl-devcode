package com.chenlai.cloud.tms.pdascan;

import java.util.List;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * PDA扫描查询
 *
 * @author vincent.deng
 */
public interface IPdaScanDao extends ITbmsMarker {

	/**
	 * 保存pdabillscan
	 *
	 * @param List
	 * @return
	 */
	public int savePdaBillScan(List<PdaBillScan> pdalist);

	/**
	 * 保存PdaSignScan
	 *
	 * @param List
	 * @return
	 */
	public int savePdaSignScan(List<PdaSignScan> pdasignlist);

}

package com.chenlai.cloud.tms.pdascan;

import java.util.List;

public interface IPdaScanService {

	/**
	 * 保存pdabillscan
	 * 
	 * @param List
	 * @return
	 */
	public boolean savePdaBillScan(List<TtPdaBillScan> pdabillscanlist);

	/**
	 * 保存PdaSignScan
	 * 
	 * @param List
	 * @return
	 */
	public boolean savePdaSignScan(List<TtPdaSignScan> pdasignscanlist);

}

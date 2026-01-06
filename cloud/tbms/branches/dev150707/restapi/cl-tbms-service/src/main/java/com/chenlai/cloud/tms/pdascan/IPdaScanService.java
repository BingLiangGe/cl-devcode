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
	 * 保存pdabillscan
	 * 
	 * @param List
	 * @return boolean
	 */
	public boolean saveTroublePackage(TtPdaBillScan pdabillscan);

	/**
	 * 保存PdaSignScan
	 * 
	 * @param List
	 * @return
	 */
	public boolean savePdaSignScan(List<TtPdaSignScan> pdasignscanlist);

	/**
	 * 将PDA数据直接写入Tbms业务，供TTMS调用
	 *
	 * @param pdabillscanlist - 扫描数据
	 * @return true or false
	 */
	public boolean syncPdaData2Tbms(List<TtPdaBillScan> pdabillscanlist);

	/**
	 * 将PDA数据直接写入Tbms库中，供TTMS调用
	 *
	 * @param pdaSignList - 签收扫描数据
	 * @return true or false
	 */
	public boolean syncPdaSignData2Tbms(List<TtPdaSignScan> pdaSignList);

	/**
	 * TTMS将数据同步到TBMS
	 *
	 * @param collectList - 揽件扫描数据(批量)
	 * @return true or false
	 */
	public boolean syncPdaCollectData2Tbms(List<PdaCollectScan> collectList);

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dstarea;

import java.util.Date;
import java.util.List;

/**
 * 网点派送区域信息
 * 
 * @author swing.luo
 */
public interface IDstAreaService {

	/**
	 * 
	 * 根据站点，目的地编号查询区域信息
	 *
	 * 
	 * @param siteCode
	 * @param destinationCode
	 * @return
	 */
	public DstArea queryBySiteCode(String siteCode, String destinationCode);

	/**
	 * 
	 * 获取更新的数据
	 *
	 * 
	 * @param synTime
	 * @return
	 */
	public List<DstArea> getDstAreaUpdateRecords(Date synTime);

}

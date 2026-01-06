/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dstarea;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 网点派送区域信息Dao
 * 
 * @author swing.luo
 */
public interface IDstAreaDao extends IMybatisDao {

	/**
	 * 
	 * 根据站点，目的地编号查询区域信息
	 *
	 * @param siteCode
	 * @param destinationCode
	 * @return
	 */
	public DstArea queryBySiteCode(@Param("siteCode") String siteCode, @Param("destinationCode") String destinationCode);

	/**
	 * 
	 * 获取更新的数据
	 *
	 * 
	 * @param synTime
	 * @return
	 */
	public List<DstArea> getDstAreaUpdateRecords(@Param("synTime") Date synTime);
}

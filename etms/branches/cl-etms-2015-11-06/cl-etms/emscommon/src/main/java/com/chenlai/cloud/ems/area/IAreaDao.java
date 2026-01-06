package com.chenlai.cloud.ems.area;

import java.util.List;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;


/**
 * 地区DAO接口
 * @author demo
 */

public interface IAreaDao  extends IMybatisDao {

	/**
	 * 查询所有地区信息List
	 */
	public List<Area> findArea();
}

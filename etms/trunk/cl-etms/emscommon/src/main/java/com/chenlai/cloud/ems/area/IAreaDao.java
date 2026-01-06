package com.chenlai.cloud.ems.area;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.ems.basicdata.IMybatisDao;

/**
 * 地区DAO接口
 * 
 * @author demo
 */

public interface IAreaDao extends IMybatisDao {

	/**
	 * 查询所有地区信息List
	 */
	public List<Area> findArea();

	/**
	 * 
	 * 添加地区信息
	 *
	 * @param areas
	 */
	public void addAreas(@Param("areas") List<Area> areas);

	/**
	 * 
	 * 获取当前最大的AreaCode值
	 *
	 * @return
	 */
	public Integer findMaxAreaId();

	/**
	 * 
	 * 根据areaId获取地区信息
	 *
	 * @param areaId
	 * @return
	 */
	public Area findByAreaId(@Param("areaId") Integer areaId);
}

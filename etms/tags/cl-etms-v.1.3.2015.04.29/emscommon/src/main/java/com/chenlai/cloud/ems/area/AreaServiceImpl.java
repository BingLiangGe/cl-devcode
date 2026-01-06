package com.chenlai.cloud.ems.area;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 地区Service实现类
 * 
 * @author demo
 */
@Service("areaService")
public class AreaServiceImpl implements IAreaService {

	private IAreaDao areaDao;

	/**
	 * 查询所有地区信息List
	 */
	public List<Area> findArea() {
		List<Area> list = areaDao.findArea();
		return list;
	}

	public IAreaDao getAreaDao() {
		return areaDao;
	}

	@Autowired
	public void setAreaDao(IAreaDao areaDao) {
		this.areaDao = areaDao;
	}

}

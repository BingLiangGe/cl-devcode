/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.syndownload.service;

import java.util.Date;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.chenlai.cloud.ems.customer.Customer;
import com.chenlai.cloud.ems.destination.Destination;
import com.chenlai.cloud.ems.dict.Dict;
import com.chenlai.cloud.ems.dict.DictItem;
import com.chenlai.cloud.ems.dstarea.OrcaleDstArea;
import com.chenlai.cloud.ems.site.Site;
import com.chenlai.cloud.ems.syndownload.entity.IncrementalVO;
import com.chenlai.cloud.ems.user.User;

/**
 * 获取远程orcale数据库中的服务接口
 * 
 * @author gavinzhou
 */
public interface IRemotoDownDataService {
	/**
	 * 
	 * 全量获取用户表信息
	 *
	 * @return
	 */
	public List<User> findFullEmployeeInfo();

	/**
	 * 
	 * 全量获取站点信息
	 *
	 * @return
	 */
	public List<Site> findFullSiteInfo();

	/**
	 * 
	 * 全量获取字典信息
	 *
	 * @return
	 */
	public List<Dict> findFullDictInfo();

	/**
	 * 
	 * 获取DictItem数据
	 *
	 * @param dictMaps
	 * @return
	 */
	public List<DictItem> packDictItem();

	/**
	 * 
	 * 全量获取目的地/抬头信息
	 *
	 * @return
	 */
	public List<Destination> findFullAreaInfo();

	/**
	 * 
	 * 根据ids获取目的地/抬头信息
	 *
	 * @param ids
	 * @return
	 */
	public List<Destination> findAreaInfoByIds(String[] ids);

	/**
	 * 
	 * 全量获取区域信息
	 *
	 * @return
	 * @throws DataAccessException
	 */
	public List<OrcaleDstArea> findFullDstareaInfo();

	/**
	 * 
	 * 根据fldIDD获取区域信息
	 *
	 * @param ids
	 * @return
	 */
	public List<OrcaleDstArea> findDstareaInfoByIds(String[] ids);

	/**
	 * 
	 * 全量获取客户信息
	 *
	 * @return
	 */
	public List<Customer> findFullCustomerInfo();

	/**
	 * 
	 * 根据CUSTID获取客户信息
	 *
	 * @param ids
	 * @return
	 */
	public List<Customer> findCustomerInfoByIds(String[] ids);

	/**
	 * 
	 * 调用存储过程增量获取指定存储过程的数据
	 *
	 * @param siteId 所属网点
	 * @param callName 存储过程名称
	 * @param upDate 查询时间
	 * @return
	 */
	public List<IncrementalVO> getIncrementalData(String siteId, String callName, Date upDate);

	/**
	 * 
	 * 定时同步数据
	 *
	 */
	public void synDataTask();

	/**
	 * 
	 * 定时删除历史数据
	 *
	 */
	public void delAllHistoryTask();
}

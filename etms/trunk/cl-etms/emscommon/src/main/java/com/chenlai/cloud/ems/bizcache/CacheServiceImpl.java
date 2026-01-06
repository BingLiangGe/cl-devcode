/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.bizcache;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.basicdata.BasicCacheBiz;
import com.chenlai.cloud.ems.customer.ICustomerService;
import com.chenlai.cloud.ems.destination.IDestinationService;
import com.chenlai.cloud.ems.dict.IDictService;
import com.chenlai.cloud.ems.dstarea.IDstAreaService;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.site.ISiteService;
import com.chenlai.cloud.ems.user.IUserService;

/**
 * 基础资料缓存数据 实现类
 * 
 * @author swing.luo
 */
@Service("cacheService")
public class CacheServiceImpl implements CacheService {
	private Logger log = Logger.getLogger(this.getClass());

	/**
	 * 用户
	 */
	private final static String TABLE_USER = "user";

	/**
	 * 站点
	 */
	private final static String TABLE_SITE = "site";

	/**
	 * 站点
	 */
	private final static String TABLE_CUSTOMER = "customer";

	/**
	 * 目的地
	 */
	public static final String TABLE_DESTINATION = "destination";

	/**
	 * 字典
	 */
	public static final String TABLE_DICT = "dict";

	/**
	 * 字典明细
	 */
	public static final String TABLE_DICITEM = "dicitem";

	/**
	 * 区域
	 */
	public static final String TABLE_DSTAREA = "dstarea";

	@Autowired
	private IUserService userService;

	@Autowired
	private ISiteService siteService;

	@Autowired
	private ICustomerService customerService;

	@Autowired
	private IDestinationService destinationService;

	@Autowired
	private IDictService dictService;

	@Autowired
	private IDstAreaService dstAreaService;

	@SuppressWarnings("unchecked")
	public List<CacheRecord> findBizCacheRecordVersion(Integer tenantId, String siteCode, Date synTime, String tableName) {
		List<BasicCacheBiz> cacheRecords = null;
		List<CacheRecord> resultRecords = null;
		CacheRecord resultCache = null;
		try {
			cacheRecords = (List<BasicCacheBiz>) getUpdateRecords(tenantId, siteCode, synTime, tableName);
			// 判断数据是否为空
			if (cacheRecords == null || cacheRecords.isEmpty()) {
				return null;
			}
			// 将数据进行转换为pad接口对象格式
			resultRecords = new ArrayList<CacheRecord>(cacheRecords.size());
			for (BasicCacheBiz biz : cacheRecords) {
				resultCache = new CacheRecord();
				resultCache.setLocalMap(biz);
				resultRecords.add(resultCache);
			}
			return resultRecords;
		} catch (Exception e) {
			log.error(e);
			throw new ChenLaiException("获取基础资料异常");
		} finally {
			cacheRecords = null;
			resultRecords = null;
			resultCache = null;
		}
	}

	/**
	 * 
	 * 获取开始时间后所更新的数据
	 *
	 * @param tenantId 租户编号
	 * @param siteCode 网点编号
	 * @param synTime 同步时间
	 * @param tableName 表名
	 * @return
	 */
	private List<? extends BasicCacheBiz> getUpdateRecords(Integer tenantId, String siteCode, Date synTime, String tableName) {
		List<? extends BasicCacheBiz> cacheRecords = null;
		if (TABLE_USER.equals(tableName)) {
			cacheRecords = userService.getUserUpdateRecords(tenantId, synTime, siteCode);
		} else if (TABLE_SITE.equals(tableName)) {
			cacheRecords = siteService.getSiteUpdateRecords(tenantId, synTime);
		} else if (TABLE_CUSTOMER.equals(tableName)) {
			cacheRecords = customerService.getCustomerUpdateRecords(tenantId, synTime, siteCode);
		} else if (TABLE_DESTINATION.equals(tableName)) {
			cacheRecords = destinationService.getDestinationUpdateRecords(tenantId, synTime);
		} else if (TABLE_DICT.equals(tableName)) {
			cacheRecords = dictService.getDictUpdateRecords(tenantId, synTime);
		} else if (TABLE_DICITEM.equals(tableName)) {
			cacheRecords = dictService.getDictItemUpdateRecords(tenantId, synTime);
		} else if (TABLE_DSTAREA.equals(tableName)) {
			cacheRecords = dstAreaService.getDstAreaUpdateRecords(synTime);
		}
		return cacheRecords;
	}
}

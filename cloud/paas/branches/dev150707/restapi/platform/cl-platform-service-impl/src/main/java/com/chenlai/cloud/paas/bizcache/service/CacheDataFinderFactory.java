/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.service;

import java.util.HashMap;
import java.util.Map;

import com.chenlai.cloud.paas.bizcache.service.cachedatafinder.BizObjectCacheFinder;
import com.chenlai.cloud.paas.bizcache.service.cachedatafinder.DefaultCacheDataFinder;

/**
 * 缓存数据查找的工厂类
 *
 * @author Tony.Tong
 */
public class CacheDataFinderFactory {

	private static final Map<String, ICacheDataFinder> cacheDataFinders = new HashMap<String, ICacheDataFinder>();

	private static final DefaultCacheDataFinder defaultCacheDataFinder = new DefaultCacheDataFinder();
	static {
		cacheDataFinders.put(SpecificBizObjectName.BIZOBJECTMETA, new BizObjectCacheFinder());
	}

	public static ICacheDataFinder getCacheDataFinder(String boCode) {
		ICacheDataFinder finder = cacheDataFinders.get(boCode);
		return finder != null ? finder : defaultCacheDataFinder;
	}
}

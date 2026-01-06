/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.cache.redis;

import org.springframework.cache.Cache;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.core.RedisTemplate;

import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 租户级的缓存管理器
 *
 * @author Tony.Tong
 */
public class TenantRedisCacheManager extends RedisCacheManager {
	private static final char SEPARATOR = ':';

	private static final char COMMON = 'c';

	private static final char TENANT = 't';

	private static final char PRODUCT = 'p';

	private static final char BRANCH = 'b';

	@SuppressWarnings("rawtypes")
	public TenantRedisCacheManager(RedisTemplate template) {
		super(template);
	}

	@Override
	public Cache getCache(String name) {
		String cacheName = this.getCacheName(name);
		return super.getCache(cacheName);
	}

	private String getCacheName(String name) {
		int len = name.length();
		char c0 = name.charAt(0);
		char c1 = len > 1 ? name.charAt(1) : null;

		if (c0 == COMMON) {
			if (len == 1 || c1 == SEPARATOR) {
				return name;
			} else {
				throwError();
			}
		}
		if (c0 == TENANT) {
			if (len > 1 && c1 != SEPARATOR) {
				throwError();
			}
		} else {
			throwError();
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		if (userSession == null) {
			throw new RuntimeException("用户未登录，不能使用租户关联的缓存。");
		}
		StringBuilder sb = new StringBuilder();
		sb.append(getPartValue(userSession, c0));
		if (len == 1) {
			return sb.toString();
		}
		sb.append(SEPARATOR);

		if (len <= 2) {
			return sb.toString();
		}

		char c2 = name.charAt(2);
		int k = 2;
		if (c2 == BRANCH) {
			if (len == 3) {
				sb.append(getPartValue(userSession, c2));
				return sb.toString();
			} else {
				char c3 = name.charAt(3);
				if (c3 == SEPARATOR) {
					Object branchCode = getPartValue(userSession, c2);
					if (branchCode == null) {
						branchCode = "empty";
					}
					sb.append(branchCode);
					sb.append(SEPARATOR);
				}
			}

			k = 3;
		}

		for (int i = k; i < len; i++) {
			sb.append(name.charAt(i));
		}

		return sb.toString();
	}

	private Object getPartValue(UserSession userSession, char c) {
		switch (c) {
		case (TENANT):
			return userSession.getTenantId();
		case (BRANCH):
			return userSession.getBranchCode();
		}
		return c;
	}

	private void throwError() {
		throw new RuntimeException("缓存名格式错误，格式为：c|t:[b]:其它名字");
	}
}

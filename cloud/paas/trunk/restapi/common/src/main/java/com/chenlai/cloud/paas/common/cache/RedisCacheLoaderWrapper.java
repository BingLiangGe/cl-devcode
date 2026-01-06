/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.cache;

import java.util.ArrayList;
import java.util.List;

import org.springframework.cache.Cache.ValueWrapper;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.core.RedisTemplate;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * 基础资料缓存的包装类
 *
 * @author Terry.Zhong
 */
public class RedisCacheLoaderWrapper {

	/**
	 * 缓存名称
	 */
	private final static String CACHENAME = "d";

	/**
	 * 冒号分隔符
	 */
	private static final String COLON_SPLIT = ":";

	/**
	 * 存储在线用户缓存的key值
	 */
	private static final String ONLINE_USERS = ":onlineusers";

	/**
	 * 缓存管理实例
	 */
	private static RedisCacheManager cacheManager;

	/**
	 * redis缓存实例
	 */
	private static RedisTemplate<String, Object> redisTemplate;

	/**
	 * 设置CacheManager，通过Spring注入
	 *
	 * @param cacheManager CacheManager
	 */
	public static final void setCacheManager(RedisCacheManager cacheManager) {
		RedisCacheLoaderWrapper.cacheManager = cacheManager;
	}

	/**
	 * 设置RedisTemplate, 用于刷新过期时间.
	 *
	 * @param redisTemplate RedisTemplate对象
	 */
	public static final void setRedisTemplate(RedisTemplate<String, Object> redisTemplate) {
		RedisCacheLoaderWrapper.redisTemplate = redisTemplate;
	}

	/**
	 * 以productCode为订阅号发送消息
	 *
	 * @param productCode 产品编码
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 */
	public static void send(String productCode, Integer tenantId, String boCode) {
		// 消息对象
		JSONObject message = new JSONObject();
		message.put("productCode", productCode);
		message.put("tenantId", tenantId);
		message.put("boCode", boCode);

		redisTemplate.convertAndSend(productCode, message.toJSONString());
	}

	/**
	 * 从缓存读取数据
	 *
	 * @param productCode 产品编码
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return
	 */
	public static List<? extends IDynamicEntity> get(String productCode, Integer tenantId, String boCode) {
		return get(productCode, tenantId, boCode, null);
	}

	/**
	 * 从缓存读取数据
	 *
	 * @param productCode 产品编码
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param branchCode 网点编码
	 * @return
	 */
	public static List<? extends IDynamicEntity> get(String productCode, Integer tenantId, String boCode, String branchCode) {
		// 第一次读取缓存数据
		ValueWrapper value = cacheManager.getCache(CACHENAME).get(generateKey(productCode, tenantId, boCode));
		if (value == null) {
			// 如果是租户级数据，需要再读取一次缓存
			value = cacheManager.getCache(CACHENAME).get(generateKey(productCode, -1, boCode));
		}

		if (value == null) {
			return null;
		}

		// 将json数据转换为对象
		List<DynamicEntity> entities = JSON.parseArray((String) value.get(), DynamicEntity.class);
		if (branchCode == null) {
			return entities;
		}

		if (entities == null || entities.isEmpty()) {
			return entities;
		}

		// 判断是否包含网点字段
		if (!entities.get(0).containsKey("branchCode")) {
			return entities;
		}

		// 按网点进行数据过滤
		List<DynamicEntity> arrays = new ArrayList<DynamicEntity>();
		for (DynamicEntity dynamicEntity : entities) {
			String branch = dynamicEntity.getValue("branchCode");
			if (branchCode.equals(branch)) {
				arrays.add(dynamicEntity);
			}
		}

		return arrays;
	}

	/**
	 * 将数据存入缓存中
	 *
	 * @param productCode 产品编码
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @param list 数据列表
	 */
	public static void put(String productCode, Integer tenantId, String boCode, List<IDynamicEntity> list) {
		String json = JSON.toJSONString(list);
		cacheManager.getCache(CACHENAME).put(generateKey(productCode, tenantId, boCode), json);
	}

	/**
	 * 从缓存中移除数据
	 *
	 * @param productCode 产品编码
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 */
	public static void evict(String productCode, Integer tenantId, String boCode) {
		cacheManager.getCache(CACHENAME).evict(generateKey(productCode, tenantId, boCode));
		cacheManager.getCache(CACHENAME).evict(generateKey(productCode, -1, boCode));
	}

	/**
	 * 生成键值
	 *
	 * @param productCode 产品编码
	 * @param tenantId 租户ID
	 * @param boCode 业务对象编码
	 * @return
	 */
	private static String generateKey(String productCode, Integer tenantId, String boCode) {
		return productCode + COLON_SPLIT + tenantId + COLON_SPLIT + boCode;
	}

	/**
	 * 将登录用户数据写入在线用户列表中
	 *
	 * @param tenantId 租户ID
	 * @param session 用户会话信息
	 */
	public static void setOnLineUsers(Integer tenantId, UserSession session) {
		// 先取出当前缓存数据
		List<JSONObject> list = getOnLineUsers(tenantId);
		if (list == null) {
			list = new ArrayList<JSONObject>();
		}

		// 同一用户在相同的设备上登录时，只写入一次缓存
		String userCode = null;
		String deviceType = null;
		for (JSONObject jsonObject : list) {
			userCode = jsonObject.getString("userCode");
			deviceType = jsonObject.getString("deviceType");
			if (session.getUserCode().equals(userCode) && session.getDeviceType().equals(deviceType)) {
				return;
			}
		}

		// 保存需要写入缓存的数据
		JSONObject map = new JSONObject();
		map.put("sessionId", session.getSessionId());
		map.put("deviceType", session.getDeviceType());
		map.put("pushAccount", session.getPushAccount());
		map.put("tenantId", session.getTenantId());
		map.put("userId", session.getUserId());

		map.put("userCode", session.getUserCode());
		map.put("userName", session.getUserName());
		map.put("branchCode", session.getBranchCode());
		map.put("productCode", session.getProductCode());
		map.put("productCodes", session.getProductCode());
		list.add(map);

		// 重新写入缓存
		String json = JSON.toJSONString(list);
		cacheManager.getCache(CACHENAME).put(tenantId + ONLINE_USERS, json);
	}

	/**
	 * 根据键值取出缓存中的在线用户列表
	 *
	 * @param tenantId 租户ID
	 * @return
	 */
	public static List<JSONObject> getOnLineUsers(Integer tenantId) {
		ValueWrapper value = cacheManager.getCache(CACHENAME).get(tenantId + ONLINE_USERS);
		if (value == null) {
			return null;
		}

		return JSON.parseArray((String) value.get(), JSONObject.class);
	}

	/**
	 * 根据过期的用户令牌移除用户的登录信息
	 *
	 * @param token 令牌
	 */
	public static void removeOnLineUsers(String token) {
		// 从令牌中取出租户ID
		Integer tenantId = null;
		String temp[] = token.split(":");
		if (temp != null && temp.length > 1) {
			tenantId = Integer.valueOf(temp[1]);
		}

		// 取出当前租户的在线用户
		List<JSONObject> list = getOnLineUsers(tenantId);
		if (list == null) {
			return;
		}

		// 取得当前用户的实体对象
		String sessionId = null;
		for (JSONObject jsonObject : list) {
			sessionId = (String) jsonObject.get("sessionId");
			if (token.equals(sessionId)) {
				list.remove(jsonObject);
				break;
			}
		}

		// 重新写入缓存
		String json = JSON.toJSONString(list);
		cacheManager.getCache(CACHENAME).put(tenantId + ONLINE_USERS, json);
	}
}

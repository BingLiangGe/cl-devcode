/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage.util;

import java.util.ArrayList;
import java.util.List;

import com.alibaba.fastjson.JSONObject;
import com.chenlai.cloud.paas.pushmessage.cache.RedisCacheLoaderWrapper;

/**
 * 工具类
 * 
 * @author Terry.Zhong
 */
public class OnlineUserUtil {
	/**
	 * 从Redis中读取当前用户的信息
	 *
	 * @param tenantId 租户ID
	 * @param userCode 用户编码
	 * @return
	 */
	public static List<JSONObject> getOnlineUser(Integer tenantId, String userCode) {
		List<JSONObject> list = RedisCacheLoaderWrapper.getOnLineUsers(tenantId);
		if (list == null || list.isEmpty()) {
			return null;
		}

		// 遍历列表数据
		List<JSONObject> arrays = new ArrayList<JSONObject>();
		String code = null;
		for (JSONObject jsonObject : list) {
			code = jsonObject.getString("userCode");
			if (code.equals(userCode)) {
				arrays.add(jsonObject);
			}
		}

		return arrays;
	}
}

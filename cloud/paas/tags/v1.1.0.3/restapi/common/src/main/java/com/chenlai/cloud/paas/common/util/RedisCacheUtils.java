/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.chenlai.cloud.paas.cachemanager.cache.ICacheServer;
import com.chenlai.cloud.paas.common.entity.SessionUser;

/**
 *
 * Redis 工具类
 *
 */
@Component
public final class RedisCacheUtils {
	/**
	 * 日志
	 */
	protected static Logger logger = LoggerFactory.getLogger(RedisCacheUtils.class);
	
	/**
	 * 验证码失效时间，单位为：秒
	 */
	private static final Integer VALIDATECODE_INTERVAL = 600;

	/**
	 * 登录会话失效时间，单位为：秒
	 */
	private static final Integer SESSION_TIMEOUT = 7200;
	

	/**
	 * 验证码
	 */
	public static final String SESSION_VALIDATECODE = "chenlai:validatecode:";

	/**
	 * 用户信息
	 */
	public static final String SESSION_USER = "tms:session:user:";
	
	public final static String CHENLAISESSION = "chenlaisession";
	

	private static ICacheServer cacheServer;
	public static final void setCacheServer(ICacheServer cacheServer) {
		RedisCacheUtils.cacheServer = cacheServer;
	}

	/**
	 * 设置redisCache的值
	 *
	 * @param key 键
	 * @param interval 生效时长，单位：秒
	 * @param value 值
	 */
	public static void setAttr(String key, int interval, String value) {
		cacheServer.putValueByKey(key, value, interval);
	}

	/**
	 * 获取redisCache的值
	 *
	 * @param key 键
	 * @return
	 */
	public static Object getAttr(String key) {
		return cacheServer.getValueByKey(key);
	}

	/**
	 * 删除Session值
	 *
	 * @param key 键
	 */
	public static void removeAttr(String key) {
		cacheServer.removeByKey(key);
	}

	/**
	 * 从redisCache中删除用户信息
	 *
	 * @param request
	 */
	public static void removeUser(HttpServletRequest request) {
		Cookie sessionCookie = getCookieBykey(request,CHENLAISESSION);
		if(sessionCookie!=null){
			cacheServer.setExpireTime(sessionCookie.getValue(),0);
		}
	}

	/**
	 * 从redisCache中删除用户信息
	 *
	 * @param token 令牌ID
	 */
	public static void removeUser(String token) {
		removeAttr(SESSION_USER + token);
	}

	/**
	 * 设置用户信息到redisCache中
	 *
	 * @param request 请求对象
	 * @param user 用户实体
	 * @param interval 生效时长，单位：秒
	 */
	public static void setUser(HttpServletRequest request, SessionUser user) {
		cacheServer.putObjectByKey(SESSION_USER + request.getSession().getId(), SerializeUtil.serialize(user), SESSION_TIMEOUT);
	}

	/**
	 * 设置用户信息到redisCache中
	 *
	 * @param request 请求对象
	 * @param user 用户实体
	 * @param interval 生效时长，单位：秒
	 * @return 返回令牌ID
	 */
	public static String setUser(SessionUser user) {
//		String token = UUID.randomUUID().toString().toUpperCase().replace("-", "");
		String token = user.getProductCode() + ":" + user.getTenantId() + ":" + user.getClientType() + ":SESSION:"+ user.getUserId(); 
		cacheServer.putObjectByKey(token, SerializeUtil.serialize(user), SESSION_TIMEOUT);
		return token;
	}

	/**
	 * 从redisCache中获取用户信息
	 *
	 * @param request 请求对象
	 * @return SessionUser
	 */
	public static SessionUser getUser(HttpServletRequest request) {
		
		SessionUser sessionUser = null;
		Cookie sessionCookie = getCookieBykey(request,CHENLAISESSION);
	    if(sessionCookie!=null){
	    	sessionUser =   (SessionUser) SerializeUtil.unserialize(cacheServer.getBytesByKey(sessionCookie.getValue()));
			
			if(sessionUser!=null){
				cacheServer.setExpireTime(sessionCookie.getValue(), SESSION_TIMEOUT);
			}
	    }
		
		return sessionUser;
	}

	/**
	 * 从redisCache中获取用户信息
	 *
	 * @param token 令牌ID
	 * @return SessionUser
	 */
	public static SessionUser getUser(String token) {
		
		SessionUser sessionUser = null;
		if(token!=null){
			sessionUser =  (SessionUser) SerializeUtil.unserialize(cacheServer.getBytesByKey(token));
			if(sessionUser!=null){
				cacheServer.setExpireTime(token, SESSION_TIMEOUT);
			}
		}
		return sessionUser;
	}

	/**
	 * 设置验证码 到redisCache
	 *
	 * @param request 请求对象
	 * @param validateCode 验证码
	 * @param interval 生效时长，单位：秒
	 */
	public static void setValidateCode(HttpServletRequest request, String validateCode) {
		setAttr(SESSION_VALIDATECODE + validateCode.toLowerCase(), VALIDATECODE_INTERVAL, validateCode);
	}

	/**
	 * 从redisCache中获取验证码
	 *
	 * @param request 请求对象
	 * @return 验证码
	 */
	public static String getValidateCode(String validationCode) {
		if(validationCode==null){
			return null;
		}
		return (String) getAttr(SESSION_VALIDATECODE + validationCode.toLowerCase());
	}

	/**
	 * 从redisCache中获删除验证码
	 *
	 * @param request 璇锋眰瀵硅薄
	 */
	public static void removeValidateCode(String validationCode) {
		removeAttr(SESSION_VALIDATECODE + ":" + validationCode);
	}
	
	
	/**
	 * 根据key返回相应的cookie
	 * @param request
	 * @param key
	 * @return
	 */
	private static Cookie getCookieBykey(HttpServletRequest request,String key){  
		
		Cookie result = null;
		
	    Cookie[] cookies = request.getCookies();
	    if(null!=cookies){
	        for(Cookie cookie : cookies){
	            if(cookie.getName().equals(key)){
	            	result = cookie;
	            	break;
	            }
	        }
	    }
	    return result;
	}
}
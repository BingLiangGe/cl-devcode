/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util;


import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;import org.slf4j.LoggerFactory;

import com.chenlai.cloud.ems.basicdata.SessionUser;

/**
 * 
 * Cookie 工具类
 *
 */
public final class SessionUtils {
	/**
	 * 日志
	 */
	protected static Logger logger = LoggerFactory.getLogger(SessionUtils.class); 
	
	
	private static final String SESSION_USER = "session_user";
	
	private static final String SESSION_VALIDATECODE = "session_validatecode";//验证码
	
	
	/**
	  * 设置session的值
	  * @param request
	  * @param key
	  * @param value
	  */
	 public static void setAttr(HttpServletRequest request,String key,Object value){
		 request.getSession(true).setAttribute(key, value);
	 }
	 
	 
	 /**
	  * 获取session的值
	  * @param request
	  * @param key
	  * @param value
	  */
	 public static Object getAttr(HttpServletRequest request,String key){
		 return request.getSession(true).getAttribute(key);
	 }
	 
	 /**
	  * 删除Session值
	  * @param request
	  * @param key
	  */
	 public static void removeAttr(HttpServletRequest request,String key){
		 request.getSession(true).removeAttribute(key);
	 }
	 
	 /**
	  * 从session中删除用户信息
	  * @param request
	  * @return SysUser
	  */
	 public static void removeUser(HttpServletRequest request){
		removeAttr(request, SESSION_USER);
	 }
	 
	 
	 /**
	  * 设置用户信息到session中
	  * @param request
	  * @return SysUser
	  */
	 public static void setUser(HttpServletRequest request,SessionUser user){
		setAttr(request, SESSION_USER, user);
	 }
	 
	 
	 /**
	  * 从session中获取用户信息
	  * @param request
	  * @return SysUser
	  */
	 public static SessionUser getUser(HttpServletRequest request){
		return (SessionUser)getAttr(request, SESSION_USER);
	 }
	 
	 /**
	  * 从session中获取租户ID
	  * @param request
	  * @return 租户ID
	  */
	 public static Integer getTenantId(HttpServletRequest request){
		 SessionUser user = getUser(request);
		 if(user != null){
			 return user.getTenantId();
		 }
		 return null;
	 }
	 
	 /**
	  * 设置验证码 到session
	  * @param request
	  * @param user
	  */
	 public static void setValidateCode(HttpServletRequest request,String validateCode){
		 request.getSession(true).setAttribute(SESSION_VALIDATECODE, validateCode);
	 }
	 
	 
	 /**
	  * 从session中获取验证码
	  * @param request
	  * @return SysUser
	  */
	 public static String getValidateCode(HttpServletRequest request){
		return (String)request.getSession(true).getAttribute(SESSION_VALIDATECODE);
	 }
	 
	 
	 /**
	  * 从session中获删除验证码
	  * @param request
	  * @return SysUser
	  */
	 public static void removeValidateCode(HttpServletRequest request){
		removeAttr(request, SESSION_VALIDATECODE);
	 }
	
}
/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util.message;

/**
 * 消息常来类
 * 
 * @auther swing.luo	
 */
public class MessageConstant {

	/*************************** 租户 start***********************************/
	
	/**
	 * 租户
	 */
	public final static String TENANT = "tenant";
	
	/**
	 * 租户id
	 */
	public final static String TENANT_ID = "tenant.id";
	
	/**
	 * 租户id
	 */
	public final static String TENANT_STATUS= "tenant.status";
	
	
	/*************************** 租户 end***********************************/
	
	
	/*************************** 租户 start***********************************/
	
	/**
	 * 用户名
	 */
	public final static String LOGIN_USERNAME = "login.username";
	
	/**
	 * 密码
	 */
	public final static String LOGIN_PASSWORD = "login.password";
	
	/**
	 * 旧密码
	 */
	public final static String LOGIN_OLD_PASSWORD = "login.old.password";
	
	/**
	 * 验证码
	 */
	public final static String LOGIN_CODE= "login.code";
	
	/*************************** 租户 end***********************************/
	
	/*************************** 揽件、扫描、签收快件保存 end***********************************/
	/**
	 * 单据类型
	 */
	public final static String BILL_BILLTYPE = "bill.billtype";
	/*************************** 揽件、扫描、签收快件保存 end***********************************/
	
	
	/*************************** message start ***********************************/
	/**
	 * 操作成功
	 */
	public final static String CODE_1 = "1";
	
	/**
	 * 系统异常
	 */
	public final static String CODE_9999 = "9999";
	
	/**
	 * JSON参数格式错误
	 */
	public final static String CODE_9998 = "9998";
	
	/**
	 * 用户未认证非法请求。
	 */
	public final static String CODE_9997 = "9997";
	
	/**
	 *用户未登录，请登录后操作
	 */
	public final static String CODE_9996 = "9996";
	
	
	
	/**
	 * {0}不能为空
	 */
	public final static String CODE_10000 = "10000";
	
	/**
	 * {0}长度不能超过{1}位
	 */
	public final static String CODE_10001 = "10001";
	
	/**
	 * {0}不能小于{1}
	 */
	public final static String CODE_10002 = "10002";
	
	
	/**
	 * {0}只能为数字
	 */
	public final static String CODE_10003 = "10003";
	
	
	/**
	 * {0}不存在
	 */
	public final static String CODE_10004 = "10004";
	
	/**
	 * {0}输入错误
	 */
	public final static String CODE_10005 = "10005";
	

	/**
	 * {0}输入不一致
	 */
	public final static String CODE_10006 = "10006";
	
	/**
	 * {0}格式错误，由数字、英文、下划线组成
	 */
	public final static String CODE_10007 = "10007";
	

	/**
	 * 请选择{0}
	 */
	public final static String CODE_10008 = "10008";
	
	/*************************** message end***********************************/
	
	
	
	

	/**************** file uplaod  start ******************/
	
	/**
	 * 文件上传失败
	 */
	public final static String CODE_11000 = "11000";
	
	/**
	 * 文件名称不符合规范
	 */
	public final static String CODE_11001 = "11001";
	
	
	/**
	 * 文件不能大于{0}
	 */
	public final static String CODE_11002 = "11002";
	
	/**
	 * 文件不能小于{0}
	 */
	public final static String CODE_11003 = "11003";
	

	/**
	 * 至少选择一个文件上传
	 */
	public final static String CODE_11004 = "11004";
	
	/**
	 * 文件格式错误，文件格式为{0}
	 */
	public final static String CODE_11005 = "11005";
	
	/**************** file uplaod  end ******************/
	
	
	
	/**
	 * 参数为空
	 */
	public final static String CODE_20001 = "20001";
	
	/**
	 * 数据保存失败
	 */
	public final static String CODE_20002 = "20002";
	

	
	/**
	 * 文件名称不能为空
	 */
	public final static String CODE_20003= "20003";
	
	/**
	 * 内容不能为空
	 */
	public final static String CODE_20004= "20004";
	
	/**
	 * 文件名称不符合规范 格式：1000-9887-20150125172620.txt
	 */
	public final static String CODE_20005= "20005";
	
	
	/**************** Login Auth start ******************/

	/**
	 * 请输入租户名称
	 */
	public final static String CODE_100001 = "100001";
	
	/**
	 * 验证码输入错误
	 */
	public final static String CODE_100002 = "100002";
	
	/**
	 * 参数错误
	 */
	public final static String CODE_100003 = "100003";

	/**
	 * 登录失败,用户名不存在
	 */
	public final static String CODE_100004 = "100004";
	
	/**
	 * 登录失败，密码错误
	 */
	public final static String CODE_100005 = "100005";
	
	/**
	 * 运单号不存在
	 */
	public final static String CODE_100008 = "100008";
	
	
	/**
	 * PDA信息不存在
	 */
	public final static String CODE_100009 = "100009";
	
	/**
	 * 租户信息不存在
	 */
	public final static String CODE_1000010 = "1000010";
	
	
	/**
	 * 网点设置错误
	 */
	public final static String CODE_1000016 = "1000016";

	
	/**
	 * 用户不属于该网点
	 */	
	public final static String CODE_1000017 = "1000017";
	
	/**
	 * 请求接口失败
	 */
	public final static String CODE_1000012 = "1000012";


	/**
	 * 租户已被禁用，请联系管理员
	 */
	public final static String CODE_1000013 = "1000013";
	
	
	/**
	 * 租户名称【{0}】已存在
	 */
	public final static String CODE_1000014 = "1000014";
	
	/**
	 * 新密码不能与原密码一致
	 */
	public final static String CODE_1000015 = "1000015";
	
	/**************** Login Auth  end ******************/
	
	/**
	 * 邮件发送失败
	 */	
	public final static String CODE_1000019 = "1000019";
	
}


/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.util;

/**
 * 
 * 正则表示式
 * 
 * @auther swing.luo
 */
public class RegexExpression {
	/**
	 * 整数
	 */
	public static final String INTEGE = "^-?[1-9]\\d*$";
	/**
	 * 正整数
	 */
	public static final String POSITIVE_INTEGE = "^[1-9]\\d*$";

	/**
	 * 负整数
	 */
	public static final String NEGTIVE_INTEGE = "^-[1-9]\\d*$";

	/**
	 * //数字
	 */
	public static final String NUM = "^([+-]?)\\d*\\.?\\d+$";
	/**
	 * 正数（正整数 + 0）
	 */
	public static final String POSITIVE_NUM = "^[1-9]\\d* |0$";
	/**
	 * 负数（负整数 + 0）
	 */
	public static final String NEGTIVE_NUM = "^-[1-9]\\d* |0$";

	/**
	 * 浮点数
	 */
	public static final String DECMAL = "^([+-]?)\\d*\\.\\d+$";
	/**
	 * 正浮点数
	 */
	public static final String POSITIVE_DECMAL = "^[1-9]\\d*.\\d* |0.\\d*[1-9]\\d*$";
	/**
	 * 负浮点数
	 */
	public static final String NEGTIVE_DECMAL = "^-?([1-9]\\d*.\\d* |0.\\d*[1-9]\\d* |0?.0+ |0)$";

	/**
	 * 有效
	 */
	public static final String EMAIL = "^\\w+((-\\w+) |(\\.\\w+))*\\@[A-Za-z0-9]+((\\. |-)[A-Za-z0-9]+)*\\.[A-Za-z0-9]+$";

	/**
	 * WEB颜色
	 */
	public static final String COLOR = "^[a-fA-F0-9]{6}$";

	/**
	 * URL
	 */
	public static final String URL = "^http[s]?:\\/\\/([\\w-]+\\.)+[\\w-]+([\\w-./?%&=]*)?$";

	/**
	 * 中文
	 */
	public static final String CHINESE = "^[\\u4E00-\\u9FA5\\uF900-\\uFA2D]+$";

	/**
	 * ASCII
	 */
	public static final String ASCII = "^[\\x00-\\xFF]+$";
	
	/**
	 * 邮政编码
	 */
	public static final String zipcode = "^\\d{6}$";

	/**
	 * 新手机号码正则标表达式，支持14*，17*号码段
	 */
	public static final String mobile = "^0?(13[0-9]|15[012356789]|18[0-9]|14[57]|17[678])[0-9]{8}$";

	/**
	 * IP
	 */
	public static final String ip4 = "^(\\d{1,2} |1\\d\\d |2[0-4]\\d |25[0-5]).(\\d{1,2} |1\\d\\d |2[0-4]\\d |25[0-5]).(d{1,2} |1\\d\\d |2[0-4]\\d |25[0-5]).(\\d{1,2} |1\\d\\d |2[0-4]\\d |25[0-5])$";

	/**
	 * 非空
	 */
	public static final String notempty = "^\\S+$";
	/**
	 * 用户名和密码要求以数字或字母开头，允许“_ ”“@ ”“.”和数字或字母的组合
	 */
	public static final String username = "^\\w+@*\\.*\\w*$";

	/**
	 * 大小写字母
	 */
	public static final String letter = "^[A-Za-z]+$";

	/**
	 * 大写字母
	 */
	public static final String letter_u = "^[A-Z]+$";

	/**
	 * 小写字母
	 */
	public static final String letter_l = "^[a-z]+$";
	
	/**
	 * 字母数字下划线
	 */
	public static final String LETTER_NUM = "^\\w+$";
	
	
	/**
	 * 省份证编号
	 */
	public static final String idcard = "^[1-9]([0-9]{14} |[0-9]{17})$";

	/**
	 * 图片格式
	 */
	public static final String picture = "(.*)\\.(jpg|bmp|gif|ico|pcx|jpeg|tif|png|raw|tga)$";
	
	
	/**
	 * 图片名称规则
	 */
	public static final String picname = "^[A-Za-z0-9]+(-){1}[A-Za-z0-9]+(-){1}[0-9]+(-){1}[0-9]{8}(-){1}[A-Za-z0-9]+\\.(jpg|bmp|gif|ico|pcx|jpeg|tif|png|raw|tga)$";
	
	
	/**
	 * PNG图片
	 */
	public static final String PIC_PNG = ".png$" ;

}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.chenlai.cloud.ems.exception.ChenLaiException;

/**
 *  公共的参数验证方法
 * 
 * @auther swing.luo	
 */
public class FormVaild {

	
	/**
	 * 参数验证
	 * @param value
	 * @param msg
	 * @throws ChenLaiException 
	 */
	public static void validNull(String value,String code,String... datas) throws ChenLaiException{
		if(StringUtils.isBlank(value)){
			throw new ChenLaiException(code,datas);
		}
	}
	
	/**
	 * 判断对象是否为空
	 * @param obj
	 * @param msg
	 * @throws ChenLaiException
	 */
	public static void validNull(Object obj,String code,String... datas) throws ChenLaiException{
		if(null==obj){
			throw new ChenLaiException(code,datas);
		}
	}
	
	
	/**
	 * 参数验证
	 * @param value
	 * @param msg
	 * @throws ChenLaiException 
	 */
	public static void validEmpty(Object[] values,String code,String... datas) throws ChenLaiException{
		if(values == null || values.length < 1){
			throw new ChenLaiException(code,datas);
		}
	} 
	
	
	
	
	/**
	 * 参数验证
	 * @param value
	 * @param msg
	 * @throws ChenLaiException 
	 */
	public static void validNull(Integer value,String code,String... datas) throws ChenLaiException{
		if(value == null){
			throw new ChenLaiException(code,datas);
		}
	} 
	
	
	/**
	 * 判断字符串长度
	 * @param value
	 * @param minLen
	 * @param maxLen
	 * @param msg
	 * @throws ChenLaiException
	 */
	public static void  validLen(String value,Integer maxLen,String code,String... datas) throws ChenLaiException{
		int len =StringUtils.isNotBlank(value) ? value.length() :  0; 
		if(len > maxLen){
			throw new ChenLaiException(code,datas);
		}
	}
	
	/**
	 * 判断字符串长度
	 * @param value
	 * @param minLen
	 * @param maxLen
	 * @param msg
	 * @throws ChenLaiException
	 */
	public static void  validLen(String value,Integer minLen,Integer maxLen,String code,String... datas) throws ChenLaiException{
		int len =StringUtils.isNotBlank(value) ? value.length(): 0; 
		if( len < minLen ||  len > maxLen){
			throw new ChenLaiException(code,datas);
		}
	}
	
	/**
	 * 验证是否数字
	 * @param value
	 * @param minLen
	 * @param maxLen
	 * @param msg
	 * @throws ChenLaiException
	 */
	public static void  validNumber(String value,String code,String... datas) throws ChenLaiException{
		if(!NumberUtils.isNumber(value)){
			throw new ChenLaiException(code,datas);
		}
	}
		
	
	/**
	 * 验证是否int 数字
	 * @param value
	 * @param minLen
	 * @param maxLen
	 * @param msg
	 * @throws ChenLaiException
	 */
	public static void  validInt(String value,String code,String... datas) throws ChenLaiException{
		try{
			Integer.parseInt(value);
		}catch(Exception e){
			throw new ChenLaiException(code,datas);
		}
	}
	
	
	
	/**
	 * 验证是否Float 数字
	 * @param value
	 * @param minLen
	 * @param maxLen
	 * @param msg
	 * @throws ChenLaiException
	 */
	public static void  validFloat(String value,String code,String... datas) throws ChenLaiException{
		try{
			Float.parseFloat(value);
		}catch(Exception e){
			throw new ChenLaiException(code,datas);
		}
	}
	
	/**
	 * 
	 * 根据正则表达式验证
	 *
	 * @param value  验证值
	 * @param regex  正则表达式
	 * @param code   错误编码
	 * @throws ChenLaiException
	 */
	public static void validValue(String value, String regex, String code,String... datas) throws ChenLaiException{
		if (StringUtils.isNotBlank(regex)) {
			if (!RegexUtils.regex(regex, value)) {
				throw new ChenLaiException(code,datas);
			}
		}
	}
	
	/**
	 *  验证邮箱格式
	 *
	 * @param value 验证值
	 * @param code  错误编码
	 * @throws ChenLaiException
	 */
	public static void validEmail(String email,String code,String... datas) throws ChenLaiException {  
		validValue(email,RegexExpression.EMAIL,code,datas);
    } 
	
	
	
	/**
	 *  验证手机号码格式
	 *
	 * @param value 验证值
	 * @param code  错误编码
	 * @throws ChenLaiException
	 */
	public static void validMobile(String value , String code,String... datas) throws ChenLaiException{
		validValue(value, RegexExpression.mobile, code,datas);
	}
	
	/**
	 * 
	 * 比较两个值是否登录
	 *
	 * @param value1  比较值1
	 * @param value2  比较值2
	 * @param code   错误编码
	 * @throws ChenLaiException
	 */
	public static void validEqual(String value1,String value2,String code,String... datas) throws ChenLaiException{
		if(!value1.equals(value2)){
				throw new ChenLaiException(code,datas);
		}
	}
}


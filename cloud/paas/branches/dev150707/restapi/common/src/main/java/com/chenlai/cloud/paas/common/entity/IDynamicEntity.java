/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

import java.util.Map;

/**
 * 用于检测一条记录的状态，目前有三种状态：需新增、需修改和需删除。 数据状态，格式为："i","u","d"+数字编号.
 * 该状态有两个作用：1、由首字节iud标识增改删；2、整体表示变更记录的标识符，该标识符需原封不动返回Client端，以便Client端回写状态。
 * 
 * @author Tony.Tong
 */
public interface IDynamicEntity extends IChangeState, Map<String, Object> {

	/**
	 * 用于两个动态实体类之间的数据拷贝。
	 *
	 * @return 返回动态实体类的记录集
	 */
	Map<String, Object> getRecord();

	/**
	 * 取指定字段的值。
	 * 
	 * @param <T>
	 *
	 * @param fieldName 字段名
	 * @return 字段值
	 */
	<T> T getValue(String fieldName);

	/**
	 * 设置字段的值。
	 * 
	 * @param <T>
	 *
	 * @param fieldName 字段名
	 * @param value 字段值
	 * @return 记录本身，可用于链式操作
	 */
	<T> DynamicEntity setValue(String fieldName, T value);

}

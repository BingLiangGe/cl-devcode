/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 预配载dao接口
 *
 * @author Summer.Wu
 */
public interface IPreStowageDao extends ITbmsMarker {

	/**
	 * 新增预配载纪录
	 *
	 * @param preStowage 预配载实体对象
	 */
	public void insertPreStowage(PreStowage preStowage);

}

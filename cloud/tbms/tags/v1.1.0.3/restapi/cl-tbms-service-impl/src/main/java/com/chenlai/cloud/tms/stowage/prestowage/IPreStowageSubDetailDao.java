/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 预配载子明细Dao
 *
 * @author Summer.Wu
 */
public interface IPreStowageSubDetailDao extends ITbmsMarker {

	/**
	 * 新增预配载子明细纪录
	 *
	 * @param preStowageSubDetail 预配载子明细实体对象
	 */
	public void insertPreStowageSubDetail(PreStowageSubDetail preStowageSubDetail);

}

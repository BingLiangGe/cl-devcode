/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;

import com.chenlai.cloud.tms.ITbmsMarker;

/**
 * 预配载明细DAO
 *
 * @author Summer.Wu
 */
public interface IPreStowageDetailDao extends ITbmsMarker {

	/**
	 * 新增预配载明细纪录
	 *
	 * @param preStowageDetail 预配载明细实体对象
	 */
	public void insertPreStowageDetail(PreStowageDetail preStowageDetail);

}

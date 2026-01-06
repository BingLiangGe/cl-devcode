/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;


/**
 * 预配载子明细服务层
 *
 * @author Summer.Wu
 */
public interface IPreStowageSubDetailService {

	/**
	 * 新增预配载子明细纪录
	 *
	 * @param preStowageSubDetail 预配载子明细实体
	 */
	public void insertPreStowageSubDetail(PreStowageSubDetail preStowageSubDetail);

}

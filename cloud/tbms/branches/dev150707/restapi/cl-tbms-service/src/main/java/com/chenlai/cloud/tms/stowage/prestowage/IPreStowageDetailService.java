/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;


/**
 * 预配载明细服务层
 *
 * @author Summer.Wu
 */
public interface IPreStowageDetailService {

	/**
	 * 新增预配载明细纪录
	 *
	 * @param preStowageDetail 预配载明细实体
	 */
	public void insertPreStowageDetail(PreStowageDetail preStowageDetail);

}

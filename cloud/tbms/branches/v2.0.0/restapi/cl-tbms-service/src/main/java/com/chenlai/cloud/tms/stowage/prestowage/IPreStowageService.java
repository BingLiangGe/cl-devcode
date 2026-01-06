/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;

import java.util.List;
import java.util.Map;

import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.tms.stowage.StowageDetail;

/**
 * 预配载服务层
 *
 * @author Summer.Wu
 */
public interface IPreStowageService {

	/**
	 * 保存预配载信息
	 *
	 * @param staticData 交互数据
	 * @param preStowageNo 预配载单号
	 * @param sessionUser 登录信息
	 * @param preStowage 预配载对象
	 * @return
	 */
	public Map<String, Object> saveStowageDetails(List<StowageDetail> staticData, PreStowage preStowage, String preStowageNo, UserSession sessionUser);

	/**
	 * 新增预配载纪录
	 *
	 * @param preStowage
	 */
	public void insertPreStowage(PreStowage preStowage);

}

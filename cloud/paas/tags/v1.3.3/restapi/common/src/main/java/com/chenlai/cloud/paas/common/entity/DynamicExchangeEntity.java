/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.entity;

import java.util.List;
import java.util.Map;

/**
 * 与客户端交互用的类（动态实体）
 * 
 * @author Tony.Tong
 */
public class DynamicExchangeEntity extends AbstractExchangeEntity {

	private List<? extends IDynamicEntity> main;

	private Map<String, List<? extends IDynamicEntity>> extraEntities;

	/**
	 * 获取主实体类列表，当errorCode不为空（发生错误）时，此属性不应有值
	 *
	 * @return main 主实体类列表，当errorCode不为空（发生错误）时，此属性不应有值
	 */
	public List<? extends IDynamicEntity> getMain() {
		return main;
	}

	/**
	 * 设置主实体类列表，当errorCode不为空（发生错误）时，此属性不应有值
	 * 
	 * @param main 主实体类列表，当errorCode不为空（发生错误）时，此属性不应有值
	 */
	public void setMain(List<? extends IDynamicEntity> main) {
		this.main = main;
	}

	/**
	 * 获取附加的动态实体类，客户端一次请求可返回多个实体类给Client端
	 *
	 * @return extraEntities 附加的动态实体类，客户端一次请求可返回多个实体类给Client端
	 */
	public Map<String, List<? extends IDynamicEntity>> getExtraEntities() {
		return extraEntities;
	}

	/**
	 * 设置附加的动态实体类，客户端一次请求可返回多个实体类给Client端
	 * 
	 * @param extraEntities 附加的动态实体类，客户端一次请求可返回多个实体类给Client端
	 */
	public void setExtraEntities(
			Map<String, List<? extends IDynamicEntity>> extraEntities) {
		this.extraEntities = extraEntities;
	}

}

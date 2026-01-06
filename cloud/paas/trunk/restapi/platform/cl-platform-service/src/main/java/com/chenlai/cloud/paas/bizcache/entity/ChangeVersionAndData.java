/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizcache.entity;

import java.io.Serializable;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 业务数据缓存的版本记录及最新的数据
 *
 * @author Tony.Tong
 */
public class ChangeVersionAndData extends ChangeVersion implements Serializable {

	private static final long serialVersionUID = 7105478231995078259L;

	/**
	 * ChangeVersionAndData Constructor.
	 *
	 * @param changeVersion
	 */
	public ChangeVersionAndData(IDynamicEntity dynamicEntity) {
		super(dynamicEntity);
	}

	/**
	 * 取得当前版本所对应的数据.
	 *
	 * @return 当前版本所对应的数据.
	 */
	public List<? extends IDynamicEntity> getRecords() {
		return this.getValue("records");
	}

	/**
	 * 设置当前版本所对应的数据.
	 *
	 * @param records 当前版本所对应的数据.
	 */
	public void setRecords(List<? extends IDynamicEntity> records) {
		this.setValue("records", records);
	}
}

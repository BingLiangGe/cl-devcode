/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.transit.goodstrack;

import java.util.Comparator;
import java.util.Date;

import com.chenlai.cloud.paas.common.entity.IDynamicEntity;

/**
 * 货物跟踪详情list的排序
 * 
 * @author wolf.lang
 */
public class TrackTimeComparator implements Comparator<IDynamicEntity> {

	@Override
	public int compare(IDynamicEntity e1, IDynamicEntity e2) {
		Date t1 = (Date) e1.getValue("time");
		Date t2 = (Date) e2.getValue("time");
		if (t1 == null || t2 == null) {
			return 0;
		}
		return t1.compareTo(t2);
	}

}

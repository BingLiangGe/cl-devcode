/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 预配载明细实现类
 * 
 * @author Summer.Wu
 */
@Service("preStowageDetailService")
public class PreStowageDetailServiceImpl implements IPreStowageDetailService {
	@Autowired
	private IPreStowageDetailDao preStowageDetailDao;

	@Override
	public void insertPreStowageDetail(PreStowageDetail preStowageDetail) {
		preStowageDetailDao.insertPreStowageDetail(preStowageDetail);
	}

}

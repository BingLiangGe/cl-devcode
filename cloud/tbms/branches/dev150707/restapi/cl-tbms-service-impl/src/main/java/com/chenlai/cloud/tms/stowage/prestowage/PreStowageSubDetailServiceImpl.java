/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.stowage.prestowage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 预配载子明细实现类
 * 
 * @author Summer.Wu
 */
@Service("preStowageSubDetailService")
public class PreStowageSubDetailServiceImpl implements IPreStowageSubDetailService {
	@Autowired
	private IPreStowageSubDetailDao preStowageSubDetailDao;

	@Override
	public void insertPreStowageSubDetail(PreStowageSubDetail preStowageSubDetail) {
		preStowageSubDetailDao.insertPreStowageSubDetail(preStowageSubDetail);
	}

}

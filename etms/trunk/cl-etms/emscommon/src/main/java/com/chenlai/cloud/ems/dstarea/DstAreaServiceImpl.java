/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dstarea;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 网点派送区域信息
 * 
 * @author swing.luo
 */
@Service("dstAreaService")
public class DstAreaServiceImpl implements IDstAreaService {

	@Autowired
	private IDstAreaDao dstAreaDao;

	public DstArea queryBySiteCode(String siteCode, String destinationCode) {
		return dstAreaDao.queryBySiteCode(siteCode, destinationCode);
	}

	public List<DstArea> getDstAreaUpdateRecords(Date synTime) {
		return dstAreaDao.getDstAreaUpdateRecords(synTime);
	}

}

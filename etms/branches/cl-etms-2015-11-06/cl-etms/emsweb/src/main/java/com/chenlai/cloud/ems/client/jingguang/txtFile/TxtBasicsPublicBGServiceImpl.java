package com.chenlai.cloud.ems.client.jingguang.txtFile;

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 扫描表接口服务实现类
 * 
 * @auther lance.lin
 */
@Service("txtBasicsPublicBGService")
public class TxtBasicsPublicBGServiceImpl implements ITxtBasicsPublicBGService {

	@Autowired
	private ITxtBasicsPublicBGDao txtBasicsPublicBGDao;

	@Override
	public void deleteUser(Integer tenantId) {
		txtBasicsPublicBGDao.deleteUser(tenantId);
	}

	@Override
	public void insertUser(List<TxtBasicsPublicBG> txtBasicsPublicBG) {
		txtBasicsPublicBGDao.insertUser(txtBasicsPublicBG);
	}

	@Override
	public void deleteSite(Integer tenantId) {
		txtBasicsPublicBGDao.deleteSite(tenantId);
	}

	@Override
	public void insertSite(List<TxtBasicsPublicBG> txtBasicsPublicBG) {
		txtBasicsPublicBGDao.insertSite(txtBasicsPublicBG);
	}
}

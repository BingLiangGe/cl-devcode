package com.chenlai.cloud.ttms.pdatest.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ttms.pdatest.dao.IPDATestDao;
import com.chenlai.cloud.ttms.pdatest.service.IPDATestService;


@Service("testService")
public class PDATestServiceImpl implements IPDATestService {

	@Autowired
	private IPDATestDao testDao;
	@Override
	public String find() {
		return testDao.find();
	}

}

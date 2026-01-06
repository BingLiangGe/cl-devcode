/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.sequencerule.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.sequencerule.dao.ISequenceDao;
import com.chenlai.cloud.paas.sequencerule.entity.Sequence;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceService;

/**
 * 流水号接口实现
 * 
 * @author jerry.chen
 */
@Service("sequenceService")
public class SequenceServiceImpl implements ISequenceService {

	@Autowired
	private ISequenceDao sequenceDao;

	@Override
	public Integer getMaxSequence(int tenantId, String boCode, String fieldCode, String prefixStr, String productCode) {
		increaseMaxNum(tenantId, boCode, fieldCode, prefixStr, productCode);
		return sequenceDao.getMaxNum(tenantId, boCode, fieldCode, prefixStr, productCode).getMaxSequence();
	}

	public boolean exist(int tenantId, String boCode, String fieldCode, String prefixStr, String productCode) {
		return sequenceDao.getMaxNum(tenantId, boCode, fieldCode, prefixStr, productCode) == null ? false : true;
	}

	@Override
	public void increaseMaxNum(int tenantId, String boCode, String fieldCode, String prefixStr, String productCode) {
		sequenceDao.increaseMaxNum(tenantId, boCode, fieldCode, prefixStr, productCode);
	}

	@Override
	public void save(Sequence sequence) {
		sequenceDao.save(sequence);
	}

	@Override
	public Sequence find(Sequence sequence) {
		List<Sequence> seqs = sequenceDao.find(sequence);
		if (seqs != null && seqs.size() > 0) {
			return seqs.get(0);
		}
		return null;
	}

}

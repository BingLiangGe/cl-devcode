/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pettycashbook;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 备用金登记表实现类
 * 
 * @author Lance.Lin
 */
@Service("pettyCashBookService")
public class PettyCashBookServiceImpl implements IPettyCashBookService {

	@Autowired
	private IPettyCashBookDao pettyCashBookDao;

	@Override
	public void save(PettyCashBook pettyCashBook) {
		pettyCashBookDao.save(pettyCashBook);
	}

	@Override
	public void savePettyCashBook(PettyCashBook pettyCashBook) {

		String center = this.findCenter(pettyCashBook.getTenantId(), pettyCashBook.getBranchCode());
		pettyCashBook.setCenter(center != null ? center : pettyCashBook.getBranchCode());

		Integer balance = this.findBalance(pettyCashBook);

		pettyCashBook.setBeforeAmount(Double.valueOf(balance != null ? balance : 0));
		if (pettyCashBook.getInOutType() == 2) {
			pettyCashBook.setAfterAmount(pettyCashBook.getBeforeAmount() - pettyCashBook.getTradeAmount());
		} else if (pettyCashBook.getInOutType() == 1) {
			pettyCashBook.setAfterAmount(pettyCashBook.getBeforeAmount() + pettyCashBook.getTradeAmount());
		}
		this.save(pettyCashBook);
	}

	private String findCenter(Integer tenantId, String branchCode) {
		return pettyCashBookDao.findCenter(tenantId, branchCode);
	}

	@Override
	public List<PettyCashBook> find(PettyCashBook pettyCashBook) {
		return pettyCashBookDao.find(pettyCashBook);
	}

	@Override
	public Integer findBalance(PettyCashBook pettyCashBook) {
		return pettyCashBookDao.findBalance(pettyCashBook);
	}

	@Override
	public List<PettyCashBook> findStatistics(PettyCashBook pettyCashBook) {
		return pettyCashBookDao.findStatistics(pettyCashBook);
	}

}

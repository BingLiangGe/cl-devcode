/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote.quoteprice;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 费用报价接口实现类
 * 
 * @author jerry.chen
 */

@Service("quotePriceService")
public class QuotePriceServiceImpl implements IQuotePriceService {

	@Autowired
	private IQuotePriceDao quotePriceDao;

	@Autowired
	private IQuotePriceDetailDao quotePriceDetailDao;

	@Autowired
	private IBranchService branchService;

	@Override
	public void saveOrUpdate(List<QuotePrice> insertRows, List<QuotePrice> updateRows) {

		// 执行新增操作
		if (insertRows != null && insertRows.size() > 0) {
			this.save(insertRows.get(0));
		}

		// 执行修改操作
		if (updateRows != null && updateRows.size() > 0) {
			this.update(updateRows.get(0));
		}
	}

	@Override
	public void save(QuotePrice quotePrice) {

		QuotePrice existQuotePrice = quotePriceDao.findQuotePriceByQuoteName(quotePrice.getTenantId(), quotePrice.getBranchCode(),
				quotePrice.getQuoteType(), quotePrice.getQuoteName());

		if (existQuotePrice == null) {
			quotePriceDao.save(quotePrice);
		} else {
			throw new CLException("t8000");// 报价名称已存在！
		}

		List<QuotePriceDetail> details = quotePrice.getDetails();
		if (details != null && details.size() != 0) {
			for (QuotePriceDetail detail : details) {
				detail.setQuoteId(quotePrice.getQuoteId());
				detail.setTenantId(quotePrice.getTenantId());
				quotePriceDetailDao.save(detail);
			}
		}
	}

	@Override
	public void update(QuotePrice quotePrice) {

		if (quotePrice.getQuoteId() <= 0) {
			throw new CLException("t8001");// 数据有误，无法完成更新操作!
		}

		quotePriceDao.update(quotePrice);

		List<QuotePriceDetail> details = quotePrice.getDetails();

		if (details != null && details.size() != 0) {
			for (QuotePriceDetail detail : details) {
				detail.setQuoteId(quotePrice.getQuoteId());
				detail.setTenantId(quotePrice.getTenantId());
				if (detail.getDetailId() == null || detail.getDetailId() <= 0) {
					quotePriceDetailDao.save(detail);
				} else {
					quotePriceDetailDao.update(detail);
				}
			}
		}
	}

	@Override
	public void delete(Integer tenantId, Integer quoteId) {
		quotePriceDetailDao.delete(tenantId, quoteId);
		quotePriceDao.delete(tenantId, quoteId);
	}

	@Override
	public List<QuotePrice> findQuotePriceByBranchCode(Integer tenantId, String branchCode, Integer quoteType) {
		return quotePriceDao.findQuotePriceByBranchCode(tenantId, branchCode, quoteType);
	}

	@Override
	public List<QuotePrice> findQuotePriceByEntity(QuotePrice quotePrice) {
		List<QuotePrice> quotePrices = quotePriceDao.findQuotePriceByEntity(quotePrice);
		return quotePrices;
	}

	@Override
	public List<QuotePriceDetail> findQuotePriceDetailByQuoteId(Integer tenantId, Integer quoteId) {
		return quotePriceDetailDao.findQuotePriceDetailByQuoteId(tenantId, quoteId);
	}

	@Override
	public void deleteQuoteDetail(Integer tenantId, Integer detailId) {
		quotePriceDetailDao.delete(tenantId, detailId);
	}

	@Override
	public List<Map<String, Object>> findCalFormula(Map<String, Object> simpleCriteria) {
		if (simpleCriteria == null) {
			return null;
		}
		List<Map<String, Object>> calFormulaList = quotePriceDao.findCalFormula(simpleCriteria);

		return calFormulaList;
	}

	@Override
	public List<QuotePrice> findQuotePriceQuery(QuotePrice quotePrice) {
		return quotePriceDao.findQuotePriceQuery(quotePrice);
	}

	@Override
	public List<QuotePrice> findById(Integer tenantId, Integer quoteId) {
		return quotePriceDao.findById(tenantId, quoteId);
	}

	@Override
	public List<String> findServiceFee(Map<String, Object> params, Integer tenantId, String branchCode) {
		String centerBranchCode = branchService.findSettlementCenterByCode(tenantId, branchCode);
		params.put("tenantId", tenantId);
		params.put("branchCode", centerBranchCode);
		return quotePriceDao.findServiceFee(params);
	}

	@Override
	public List<Map<String, Object>> findCalFormulaByWayBill(Map<String, Object> simpleCriteria) {
		if (simpleCriteria == null) {
			return null;
		}
		List<Map<String, Object>> calFormulaList = quotePriceDao.findCalFormulaByWayBill(simpleCriteria);

		return calFormulaList;
	}

}

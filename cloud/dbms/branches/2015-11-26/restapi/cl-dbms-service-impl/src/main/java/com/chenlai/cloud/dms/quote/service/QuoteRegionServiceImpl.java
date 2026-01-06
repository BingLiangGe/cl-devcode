/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.quote.service;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.quote.dao.IQuoteRegionDao;
import com.chenlai.cloud.dms.quote.entity.QuoteRegion;
import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;

/**
 * 报价目的区域组接口实现类
 * 
 * @author hardy.cui
 */
@Service("quoteRegionService")
public class QuoteRegionServiceImpl implements IQuoteRegionService {

	@Autowired
	private IQuoteRegionDao quoteRegionDao;

	@Override
	public Integer insert(QuoteRegion quoteRegion) {
		return quoteRegionDao.insert(quoteRegion);
	}

	@Override
	public void update(QuoteRegion quoteRegion) {
		quoteRegionDao.update(quoteRegion);
	}

	@Override
	public void delete(Integer regionId, Integer tenantId, String branchCode) {
		quoteRegionDao.delete(regionId, tenantId, branchCode);
	}

	@Override
	public List<QuoteRegion> findQuoteRegionByDestination(Integer tenantId, Integer regionType, String destination, String branchCode) {
		return quoteRegionDao.findQuoteRegionByDestination(tenantId, regionType, destination, branchCode);
	}

	@Override
	public Boolean save(int tenantId, Integer regionType, List<QuoteRegion> QuoteRegions, String branchCode) {
		Boolean nameResult = true;
		if (QuoteRegions != null && QuoteRegions.size() > 0) {
			List<QuoteRegion> updateRows = ChangedEntitySplitter.getUpdatedEntity(QuoteRegions);
			List<QuoteRegion> deleteRows = ChangedEntitySplitter.getDeletedEntity(QuoteRegions);
			List<QuoteRegion> insertRows = ChangedEntitySplitter.getInsertedEntity(QuoteRegions);
			// 判断区域名称是否重名
			if (insertRows != null && insertRows.size() > 0) {
				for (int j = 0; j < insertRows.size(); j++) {
					nameResult = this.verifyRegionName(insertRows.get(j).getRegionName(), tenantId, regionType, branchCode);
					if (!nameResult) {
						return nameResult;
					}
				}
			}
			if (updateRows != null && updateRows.size() > 0) {
				for (int i = 0; i < updateRows.size(); i++) {
					List<QuoteRegion> quoteRegions = quoteRegionDao.findQuoteRegionByDestination(tenantId, regionType, "", branchCode);
					for (int s = 0; s < quoteRegions.size(); s++) {
						if (quoteRegions.get(s).getRegionId().intValue() == updateRows.get(i).getRegionId().intValue()) {
							quoteRegions.remove(s);
						}
					}
					for (int k = 0; k < quoteRegions.size(); k++) {
						if (quoteRegions.get(k).getRegionName().equals(updateRows.get(i).getRegionName())) {
							nameResult = false;
						}
					}
					if (!nameResult) {
						return nameResult;
					}
				}
			}

			// 新增操作
			if (insertRows != null && insertRows.size() > 0) {
				for (int i = 0; i < insertRows.size(); i++) {
					QuoteRegion quoteRegion = new QuoteRegion();
					quoteRegion.setTenantId(tenantId);
					quoteRegion.setRegionName(insertRows.get(i).getRegionName());
					quoteRegion.setRegionType(regionType);
					String destinationCode = insertRows.get(i).getDestination();
					destinationCode = StringUtils.replace(destinationCode, "[", "");
					destinationCode = StringUtils.replace(destinationCode, "]", "");
					destinationCode = StringUtils.replace(destinationCode, "\"", "");
					quoteRegion.setDestination(destinationCode);

					quoteRegion.setBranchCode(branchCode);
					// 新增区域组
					quoteRegionDao.insert(quoteRegion);
				}
			}
			// 更新操作
			if (updateRows != null && updateRows.size() > 0) {
				for (int i = 0; i < updateRows.size(); i++) {
					QuoteRegion quoteRegion = new QuoteRegion();
					quoteRegion.setTenantId(updateRows.get(i).getTenantId());
					quoteRegion.setRegionName(updateRows.get(i).getRegionName());
					quoteRegion.setRegionType(regionType);
					quoteRegion.setRegionId(updateRows.get(i).getRegionId());
					String destinationCode = updateRows.get(i).getDestination();
					destinationCode = StringUtils.replace(destinationCode, "[", "");
					destinationCode = StringUtils.replace(destinationCode, "]", "");
					destinationCode = StringUtils.replace(destinationCode, "\"", "");
					quoteRegion.setDestination(destinationCode);
					quoteRegion.setBranchCode(branchCode);
					// 更改区域组
					quoteRegionDao.update(quoteRegion);
				}
			}
			// 删除操作
			if (deleteRows != null && deleteRows.size() > 0) {
				for (int i = 0; i < deleteRows.size(); i++) {
					quoteRegionDao.delete(deleteRows.get(i).getRegionId(), tenantId, branchCode);
				}
			}
		}
		return nameResult;
	}

	@Override
	public Boolean verifyRegionName(String regionName, Integer tenantId, Integer regionType, String branchCode) {
		List<QuoteRegion> quoteRegions = quoteRegionDao.findQuoteRegionByDestination(tenantId, regionType, "", branchCode);
		for (int i = 0; i < quoteRegions.size(); i++) {
			if (quoteRegions.get(i).getRegionName().equals(regionName)) {
				return false;
			}
		}
		return true;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.bulletin;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 公告服务实现类
 * 
 * @author summer.wu
 */
@Service("bulletinService")
public class BulletinServiceImpl implements IBulletinService {

	@Autowired
	private IBulletinDao iBulletinDao;

	@Autowired
	private IBranchService branchService;

	Logger log = LoggerFactory.getLogger(BulletinServiceImpl.class);

	@Override
	public List<Bulletin> findBulletinByParameters(Integer tenantId, String bulletinName, Date queryTimeStart, Date queryTimeEnd,
			String receiveBranchCode) {
		return iBulletinDao.findBulletinByParameters(tenantId, bulletinName, queryTimeStart, queryTimeEnd, receiveBranchCode);
	}

	@Override
	public List<Bulletin> findBulletin(StaticExchangeEntity<Bulletin> condition, Integer tenantId, String branchCode, Integer type) {
		Map<String, Object> simpleCriteriaMap = condition.getSimpleCriteria();
		String bulletinName = "";
		Date queryTimeStart = null;
		Date queryTimeEnd = null;
		String receiveBranchCode = "";
		List<Bulletin> bulletins = null;

		// 验证数据
		if (simpleCriteriaMap != null && simpleCriteriaMap.size() > 0) {
			if (simpleCriteriaMap.get("createTime") != null) {
				@SuppressWarnings("unchecked")
				List<String> createTimes = (List<String>) simpleCriteriaMap.get("createTime");
				String createTime1 = createTimes.get(0);
				if (StringUtils.isNotBlank(createTime1)) {
					queryTimeStart = DateUtil.parseISODate(createTime1);
				}
				if (createTimes.size() > 1) {
					String createTime2 = createTimes.get(1);
					queryTimeEnd = DateUtil.parseISODate(createTime2);
				}
			}
			if (simpleCriteriaMap.get("bulletinName") != null) {
				bulletinName = (String) simpleCriteriaMap.get("bulletinName");
			}
			if (simpleCriteriaMap.get("receiveBranchCode") != null) {
				receiveBranchCode = (String) simpleCriteriaMap.get("receiveBranchCode");
			} else {
				if (type == 0) {
					receiveBranchCode = branchCode;
				}
			}
		}
		if (type == 0) {
			bulletins = this.findBulletinByParameters(tenantId, bulletinName, queryTimeStart, queryTimeEnd, receiveBranchCode);
		} else if (type == 1) {
			bulletins = iBulletinDao.findPublishBulletinByParameters(tenantId, bulletinName, queryTimeStart, queryTimeEnd, receiveBranchCode,
					branchCode);
		}
		return bulletins;
	}

	@Override
	public void deleteBulletinById(Bulletin bulletin) {
		iBulletinDao.deleteBulletinById(bulletin);
	}

	@Override
	public void insertBulletin(List<Bulletin> insertRows, Integer tenantId, Integer userId, String publishBranchCode) {
		for (Bulletin bulletin : insertRows) {
			bulletin.setTenantId(tenantId);
			bulletin.setCreator(userId);
			bulletin.setPublishBranchCode(publishBranchCode);
			bulletin.setState(0);
			// 网点字符去掉“[]”,“"”
			String receiveBranchCodes = bulletin.getReceiveBranchCode();
			receiveBranchCodes = StringUtils.replace(receiveBranchCodes, "[", "");
			receiveBranchCodes = StringUtils.replace(receiveBranchCodes, "]", "");
			receiveBranchCodes = StringUtils.replace(receiveBranchCodes, "\"", "");
			bulletin.setReceiveBranchCode(receiveBranchCodes);
			iBulletinDao.insertBulletin(bulletin);
			if (log.isInfoEnabled()) {
				log.info("保存公告：【" + bulletin.getBulletinName() + "】 成功！");
			}
		}

	}

	@Override
	public List<Bulletin> queryWeekBulletin(Bulletin bulletin) {
		return iBulletinDao.queryWeekBulletin(bulletin);
	}

	@Override
	public void updateBulletinState(Bulletin bulletin) {
		iBulletinDao.updateBulletinState(bulletin);
	}
}

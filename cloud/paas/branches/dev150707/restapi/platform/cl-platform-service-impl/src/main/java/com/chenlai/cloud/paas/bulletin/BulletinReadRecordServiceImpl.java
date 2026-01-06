/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.bulletin;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 公告阅读记录服务实现类
 *
 * @author summer.wu
 */
@Service("bulletinReadRecordService")
public class BulletinReadRecordServiceImpl implements IBulletinReadRecordService {

	@Autowired
	private IBulletinReadRecordDao iBulletinReadRecordDao;

	@Autowired
	private IBulletinService bulletinService;

	@Override
	public void insertBulletinReadRecord(BulletinReadRecord bulletinReadRecord) {
		// 改变公告阅读状态
		Bulletin bulletin = new Bulletin();
		bulletin.setTenantId(bulletinReadRecord.getTenantId());
		bulletin.setBulletinId(bulletinReadRecord.getBulletinId());
		bulletin.setState(1);
		bulletinService.updateBulletinState(bulletin);
		// 新增阅读记录
		iBulletinReadRecordDao.insertBulletinReadRecord(bulletinReadRecord);
	}

	@Override
	public void deleteBulletinReadRecordById(Integer bulletinReadRecordId) {
		iBulletinReadRecordDao.deleteBulletinReadRecordById(bulletinReadRecordId);
	}

	@Override
	public List<BulletinReadRecord> findBrrByBulletinId(Integer bulletinId) {
		return iBulletinReadRecordDao.findBrrByBulletinId(bulletinId);
	}

	@Override
	public List<Bulletin> findUnReadBulletin(Bulletin bulletin, int userId) {
		List<Bulletin> unReadBulletin = new ArrayList<Bulletin>();
		Date dateNow = new Date();
		Calendar calender = Calendar.getInstance();
		calender.setTime(dateNow);
		calender.add(Calendar.WEEK_OF_YEAR, -1);
		calender.set(Calendar.AM_PM, calender.AM);
		calender.set(Calendar.HOUR, 0);
		calender.set(Calendar.MINUTE, 0);
		calender.set(Calendar.SECOND, 0);

		Date lastWeek = calender.getTime();
		bulletin.setQueryTimeStart(lastWeek);
		bulletin.setQueryTimeEnd(new Date());
		// 查询一周以内的公告
		List<Bulletin> bulletins = bulletinService.queryWeekBulletin(bulletin);
		if (!(bulletins.size() > 0)) {
			return null;
		}
		for (int i = 0; i < bulletins.size(); i++) {
			List<BulletinReadRecord> bulletinReadRecords = iBulletinReadRecordDao.findBrrByBulletinId(bulletins.get(i).getBulletinId());
			if (!(bulletinReadRecords.size() > 0)) {
				unReadBulletin.add(bulletins.get(i));// 未读
				continue;
			}
			Boolean unRead = true;
			for (int j = 0; j < bulletinReadRecords.size(); j++) {
				int userIdReader = bulletinReadRecords.get(j).getUserId();
				// 判断已读还是未读，未读则unRead为true;
				if (userId == userIdReader) {
					unRead = false;
				}
			}
			if (unRead) {
				unReadBulletin.add(bulletins.get(i));// 未读
			}
		}
		return unReadBulletin;
	}
}

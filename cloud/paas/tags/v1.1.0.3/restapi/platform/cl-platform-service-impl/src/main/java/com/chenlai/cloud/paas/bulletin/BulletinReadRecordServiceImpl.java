/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.bulletin;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.exception.CLException;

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
		String lastWeek = lastWeek() + " 00:00:00";
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");// 小写的mm表示的是分钟
		try {
			Date queryTimeStart = sdf.parse(lastWeek);
			bulletin.setQueryTimeStart(queryTimeStart);
			bulletin.setQueryTimeEnd(new Date());
		} catch (ParseException e) {
			e.printStackTrace();
			throw new CLException("t0012");
		}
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

	// 得到一周前的日期
	public String lastWeek() {
		Date date = new Date();
		int year = Integer.parseInt(new SimpleDateFormat("yyyy").format(date));
		int month = Integer.parseInt(new SimpleDateFormat("MM").format(date));
		int day = Integer.parseInt(new SimpleDateFormat("dd").format(date)) - 6;

		if (day < 1) {
			month -= 1;
			if (month == 0) {
				year -= 1;
				month = 12;
			}
			if (month == 4 || month == 6 || month == 9 || month == 11) {
				day = 30 + day;
			} else if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12) {
				day = 31 + day;
			} else if (month == 2) {
				if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
					day = 29 + day;
				} else {
					day = 28 + day;
				}
			}
		}
		String y = year + "";
		String m = "";
		String d = "";
		if (month < 10) {
			m = "0" + month;
		} else {
			m = month + "";
		}
		if (day < 10) {
			d = "0" + day;
		} else {
			d = day + "";
		}
		return y + "-" + m + "-" + d;
	}
}

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.bulletin;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bulletin.Bulletin;
import com.chenlai.cloud.paas.bulletin.BulletinReadRecord;
import com.chenlai.cloud.paas.bulletin.IBulletinReadRecordService;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.user.IUserService;

/**
 * 公告阅读记录控制类
 * 
 * @author summer.wu
 */
@RestController
public class BulletinReadRecordController {

	@Autowired
	private IBulletinReadRecordService iBulletinReadRecordService;

	@Autowired
	private IUserService userService;

	/**
	 * 新增公告阅读记录
	 *
	 * @param condition
	 * @throws ParseException
	 */
	@RequestMapping(value = "/bulletinreadrecord/addbulletinreadrecord", method = RequestMethod.POST)
	public void addBulletinReadRecord(@RequestBody StaticExchangeEntity<Bulletin> condition, HttpServletRequest request) throws ParseException {
		BulletinReadRecord bulletinReadRecord = new BulletinReadRecord();
		Map<String, Object> simpleCriteriaMap = null;
		if (condition != null) {
			simpleCriteriaMap = condition.getSimpleCriteria();
		}

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);

		bulletinReadRecord.setTenantId(sessionUser.getTenantId());// 设置租户ID
		bulletinReadRecord.setUserId(sessionUser.getUserId());// 设置userId
		bulletinReadRecord.setBranchCode(sessionUser.getBranchCode());// 设置用户网点编号

		// 验证参数
		if (simpleCriteriaMap != null) {
			if (simpleCriteriaMap.get("bulletinId") != null) {
				bulletinReadRecord.setBulletinId((Integer) simpleCriteriaMap.get("bulletinId"));// 设置公告ID
			}
		}

		// 添加记录
		iBulletinReadRecordService.insertBulletinReadRecord(bulletinReadRecord);
	}

	/**
	 * 查询未读取的公告
	 *
	 * @param tenantId
	 * @param branchCode
	 * @param userId
	 * @return
	 */
	@RequestMapping(value = "/bulletinreadrecord/queryunreadbulletin", method = RequestMethod.POST)
	public List<Bulletin> findUnReadBulletin(HttpServletRequest request) {

		// 得到登录用户的信息
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		Integer tenantId = sessionUser.getTenantId();
		String branchCode = sessionUser.getBranchCode();
		int userId = sessionUser.getUserId();

		List<Bulletin> unReadBulletins = new ArrayList<Bulletin>(); // 用来存储用户未读取的公告集合
		Bulletin bulletin = new Bulletin();
		bulletin.setTenantId(tenantId);
		bulletin.setReceiveBranchCode(branchCode);
		unReadBulletins = iBulletinReadRecordService.findUnReadBulletin(bulletin, userId);
		return unReadBulletins;
	}

}

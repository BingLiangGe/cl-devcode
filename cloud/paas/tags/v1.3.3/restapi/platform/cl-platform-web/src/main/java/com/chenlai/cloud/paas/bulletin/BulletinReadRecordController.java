/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.bulletin;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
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
	 * @param condition -参数
	 * @param request
	 * @throws ParseException
	 */
	@RequestMapping(value = "/bulletinreadrecord/addbulletinreadrecord", method = RequestMethod.POST)
	public void addBulletinReadRecord(@RequestBody StaticExchangeEntity<Bulletin> condition) throws ParseException {
		BulletinReadRecord bulletinReadRecord = new BulletinReadRecord();
		Map<String, Object> simpleCriteriaMap = null;
		if (condition != null) {
			simpleCriteriaMap = condition.getSimpleCriteria();
		}

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		bulletinReadRecord.setTenantId(userSession.getTenantId());// 设置租户ID
		bulletinReadRecord.setUserId(userSession.getUserId());// 设置userId
		bulletinReadRecord.setBranchCode(userSession.getBranchCode());// 设置用户网点编号

		// 验证参数
		if (simpleCriteriaMap != null) {
			Object bulletinId = simpleCriteriaMap.get("bulletinId");
			if (bulletinId != null) {
				bulletinReadRecord.setBulletinId((Integer) bulletinId);// 设置公告ID
			}
		}

		// 添加记录
		iBulletinReadRecordService.insertBulletinReadRecord(bulletinReadRecord);
	}

	/**
	 * 查询当前用户未读取的公告
	 *
	 * @param request
	 * @return List<Bulletin> -公告集合
	 */
	@RequestMapping(value = "/bulletinreadrecord/queryunreadbulletin", method = RequestMethod.POST)
	public List<Bulletin> findUnReadBulletin() {

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		int userId = userSession.getUserId();
		Bulletin bulletin = new Bulletin();
		bulletin.setTenantId(tenantId);
		bulletin.setReceiveBranchCode(branchCode);

		// 查询未读取的公告
		List<Bulletin> unReadBulletins = new ArrayList<Bulletin>(); // 用来存储用户未读取的公告集合
		unReadBulletins = iBulletinReadRecordService.findUnReadBulletin(bulletin, userId);
		return unReadBulletins;
	}

}

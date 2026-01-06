/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.bulletin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 公告控制类
 *
 * @author summer.wu
 */
@RestController
public class BulletinController {

	@Autowired
	private IBulletinService bulletinService;

	private static Logger log = LoggerFactory.getLogger(BulletinController.class);

	/**
	 * 通过接收网点模糊查询公告
	 *
	 * @param condition
	 * @return StaticExchangeEntity<Bulletin>
	 */
	@RequestMapping(value = "/bulletin/getbulletin", method = RequestMethod.POST)
	public StaticExchangeEntity<Bulletin> getBulletin(@RequestBody StaticExchangeEntity<Bulletin> condition) {
		StaticExchangeEntity<Bulletin> result = new StaticExchangeEntity<Bulletin>();
		List<Bulletin> bulletins = null;

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer type = 0;// 查询接收网点的公告

		// 查询公告
		bulletins = bulletinService.findBulletin(condition, tenantId, branchCode, type);

		result.setMain(bulletins);
		return result;
	}

	/**
	 * 查询本网点发布的公告
	 *
	 * @param condition
	 * @return StaticExchangeEntity<Bulletin>
	 */
	@RequestMapping(value = "/bulletin/getpublishbulletin", method = RequestMethod.POST)
	public StaticExchangeEntity<Bulletin> getPubBulletin(@RequestBody StaticExchangeEntity<Bulletin> condition) {
		StaticExchangeEntity<Bulletin> result = new StaticExchangeEntity<Bulletin>();
		List<Bulletin> bulletins = null;

		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer type = 1;// 查询发布网点的公告
		// 查询公告
		bulletins = bulletinService.findBulletin(condition, tenantId, branchCode, type);

		result.setMain(bulletins);
		return result;
	}

	/**
	 * 删除公告
	 *
	 * @param condition
	 * @return StaticExchangeEntity<Bulletin>
	 */
	@RequestMapping(value = "/bulletin/deletebulletin", method = RequestMethod.POST)
	public StaticExchangeEntity<Bulletin> deleteBulletin(@RequestBody StaticExchangeEntity<Bulletin> condition) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<Bulletin> deleteRows = new ArrayList<Bulletin>();
		// 验证参数
		if (condition.getMain() != null && condition.getMain().size() > 0) {
			deleteRows = ChangedEntitySplitter.getDeletedEntity(condition.getMain());
		} else {
			resultMap.put("result", MessageHelper.getMessage("t0002"));
			condition.setExtraInfo(resultMap);
			return condition;
		}
		Bulletin bulletin = deleteRows.get(0);

		// 执行删除
		bulletinService.deleteBulletinById(bulletin);
		if (log.isInfoEnabled()) {
			log.info("删除公告【id为：" + bulletin.getBulletinId() + "】 成功!");
		}
		resultMap.put("result", MessageHelper.getMessage("t0011"));
		condition.setExtraInfo(resultMap);
		return condition;
	}

	/**
	 * 添加公告
	 *
	 * @param condition
	 * @param request
	 * @return StaticExchangeEntity<Bulletin>
	 */
	@RequestMapping(value = "/bulletin/add", method = RequestMethod.POST)
	public StaticExchangeEntity<Bulletin> addBuletin(@RequestBody StaticExchangeEntity<Bulletin> condition) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<Bulletin> insertRows = ChangedEntitySplitter.getInsertedEntity(condition.getMain());
		if (insertRows != null && insertRows.size() > 0) {
			// 得到登录用户的信息
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();
			int userId = userSession.getUserId();// 设置用户ID
			String publishBranchCode = userSession.getBranchCode();// 设置当前网点ID
			// 添加公告
			bulletinService.insertBulletin(insertRows, tenantId, userId, publishBranchCode);
		} else {
			log.error(MessageHelper.getMessage("t0002"));
			resultMap.put("result", MessageHelper.getMessage("t0002"));
			condition.setExtraInfo(resultMap);
			return condition;
		}
		resultMap.put("result", MessageHelper.getMessage("t0010"));
		condition.setExtraInfo(resultMap);
		return condition;
	}

}

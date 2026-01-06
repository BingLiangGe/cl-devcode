/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.push;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.basicdata.SessionUser;
import com.chenlai.cloud.ems.entity.StaticExchangeEntity;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.util.CacheUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;
import com.chenlai.cloud.ems.util.message.MessageUtils;

/**
 * 消息推送控制类
 * 
 * @auther piano.pi
 */
@RestController
public class PushMessageController {

	@Autowired
	private IPushMessageService pushMessageService;

	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 
	 * 推送消息列表.
	 *
	 * @param condition
	 * @return
	 * @throws ParseException
	 */
	@RequestMapping(value = "/push/findAllMessage")
	public StaticExchangeEntity<PushMessage> findAllPushMessage(@RequestBody StaticExchangeEntity<PushMessage> condition, HttpServletRequest request)
			throws ParseException {
		StaticExchangeEntity<PushMessage> resp = new StaticExchangeEntity<PushMessage>();
		if (log.isInfoEnabled()) {
			log.info("查询参数验证" + condition.toString());
		}
		PushMessage pushMessage = new PushMessage();
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			pushMessage.setSiteCode((String) map.get("siteCode"));
			pushMessage.setTargetCode((String) map.get("targetCode"));
			if (map.get("isRead") != null) {
				pushMessage.setIsRead(Integer.parseInt(map.get("isRead").toString()));
			}
			if (map.get("messageType") != null) {
				pushMessage.setMessageType(Integer.parseInt(map.get("messageType").toString()));
			}
			if (map.get("sendTime") != null) {
				List<String> l = (List<String>) map.get("sendTime");
				pushMessage.setStartTime(l.get(0) != null ? sdf.parse(l.get(0).replace("T", " ")) : null);
				if (l.size() > 1) {
					pushMessage.setEndTime(l.get(1) != null ? sdf.parse(l.get(1).replace("T", " ").replace("00:00:00", "23:59:59")) : null);
				}

			}
		}
		if (log.isInfoEnabled()) {
			log.info("查询参数(deviceModel)验证" + pushMessage.toString());
		}
		SessionUser sessionUser = CacheUtils.getUser(request);
		pushMessage.setTenantId(sessionUser.getTenantId().toString());
		List<PushMessage> pushMessages = pushMessageService.queryAllPushMessage(pushMessage);
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("user", CacheUtils.getUser(request));
		resp.setExtraInfo(map);
		resp.setMain(pushMessages);
		return resp;
	}

	@RequestMapping(value = "/push/savePushMessage")
	public StaticExchangeEntity<PushMessage> saveAllPushMessage(@RequestBody StaticExchangeEntity<PushMessage> condition) {
		StaticExchangeEntity<PushMessage> resp = new StaticExchangeEntity<PushMessage>();
		if (log.isInfoEnabled()) {
			log.info("传入参数(condition)验证" + condition.toString());
		}
		List<PushMessage> list = null;
		try {
			if (condition != null && condition.getMain() != null) {
				list = condition.getMain();
				pushMessageService.savePushMessage(list);
				if (log.isInfoEnabled()) {
					log.info("保存成功");
				}
			}
			resp.setMain(list);
		} catch (ChenLaiException e) {
			resp.setErrorCode(e.getCode());
			resp.setErrorMessage(e.getMessage());
		} catch (Exception e) {
			log.error("推送消息保存失败。", e);
			resp.setErrorCode(MessageConstant.CODE_20002);
			resp.setErrorMessage(MessageUtils.getMessage(MessageConstant.CODE_20002));
		}
		return resp;
	}

}

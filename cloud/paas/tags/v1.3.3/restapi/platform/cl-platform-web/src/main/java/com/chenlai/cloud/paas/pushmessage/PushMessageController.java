/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.pushmessage;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.pushmessage.bean.PushMessage;
import com.chenlai.cloud.paas.pushmessage.entity.PaasPushMessage;
import com.chenlai.cloud.paas.pushmessage.service.IMessageService;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.paas.user.User;

/**
 * 百度消息推送控制器
 *
 * @author gavinzhou
 */
@RestController
public class PushMessageController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	public IMessageService messageService;

	@Autowired
	private IUserService userService;

	/**
	 * 消息已读
	 */
	private final static Boolean READ = true;

	private static SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");// 设置日期格式

	/**
	 *
	 * 查询消息列表
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/query/message", method = RequestMethod.POST)
	public StaticExchangeEntity<PaasPushMessage> queryAllMessage(@RequestBody StaticExchangeEntity<PaasPushMessage> condition) {
		if (log.isInfoEnabled()) {
			log.info("查询参数验证" + condition.toString());
		}
		PushMessage pushMessage = new PushMessage();
		if (condition != null && condition.getSimpleCriteria() != null) {
			Map<String, Object> map = condition.getSimpleCriteria();
			pushMessage.setBranchCode((String) map.get("branchCode"));
			pushMessage.setTargetCode((String) map.get("targetCode"));
			// @@ 重复代码：map.get(...,需提交到变量 - Tony
			if (map.get("read") != null) {
				pushMessage.setRead((boolean) map.get("read"));
			}
			if (map.get("messageType") != null) {
				pushMessage.setMessageType(Integer.parseInt(map.get("messageType").toString()));
			}
			if (map.get("sendTime") != null) {
				try {
					String sendTime = map.get("sendTime").toString();
					pushMessage.setSendTime(df.parse(sendTime.replace("T", " ")));
				} catch (ParseException e) {
					log.error("发送时间格式转换异常", e);
				}
			}
		}
		UserSession userSession = UserSessionContext.getSessionContext();
		pushMessage.setTenantId(userSession.getTenantId());
		String pushMessageJson = messageService.queryMessageList(pushMessage);
		List<PaasPushMessage> paasPushMessages = parseJson(pushMessageJson, PaasPushMessage.class);
		condition.setMain(paasPushMessages);
		return condition;
	}

	/**
	 *
	 * 发送消息
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/send/message", method = RequestMethod.POST)
	public StaticExchangeEntity<PaasPushMessage> sendMessage(@RequestBody StaticExchangeEntity<PaasPushMessage> condition) {
		List<PaasPushMessage> pushMessages = condition.getMain();
		if (pushMessages != null && pushMessages.size() > 0) {
			PaasPushMessage paasPushMessage = pushMessages.get(0);
			String paasJson = JSON.toJSONString(paasPushMessage);
			PushMessage pushMessage = JSON.parseObject(paasJson, PushMessage.class);
			// 得到登录用户的信息
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();
			pushMessage.setProductName(userSession.getProductCode());
			pushMessage.setTenantId(tenantId);
			pushMessage.setSourceName(userSession.getUserName());
			pushMessage.setSendTime(new Date());
			// 接收方信息
			User targetUser = userService.findByUserCode(tenantId, pushMessage.getTargetCode());
			pushMessage.setTargetName(targetUser.getUserName());
			String baiduPushUserId = targetUser.getPushAccount();
			Integer messageType = pushMessage.getMessageType();
			if (messageType != null && messageType == 1) {
				if (pushMessage.getMessageContent().length() > 50) {
					condition.setErrorCode("message-0003");
					condition.setErrorMessage(MessageHelper.getMessage("message-0003"));
					return condition;
				}
			}
			if (!StringUtils.isEmpty(baiduPushUserId)) {
				// 发送消息
				int pushResult = messageService.pushMessage2Single(pushMessage, baiduPushUserId);
				if (pushResult != 1) {
					condition.setErrorCode("message-0002");
					condition.setErrorMessage(MessageHelper.getMessage("message-0002"));
				}
			} else {
				condition.setErrorMessage(MessageHelper.getMessage("message-0004", new Object[] { targetUser.getUserName() }));
			}
		} else {
			condition.setErrorCode("message-0001");
			condition.setErrorMessage(MessageHelper.getMessage("message-0001"));
		}
		return condition;
	}

	/**
	 *
	 * 设置APP云消息推送唯一值，供PDA端调用
	 *
	 * @param pushAccount APP云消息推送唯一值
	 * @return
	 */
	@RequestMapping(value = "/update/pushaccount", method = RequestMethod.POST)
	public Map<String, Object> setPushAccount(String pushAccount) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		if (!StringUtils.isEmpty(pushAccount)) {
			try {
				// 得到登录用户的信息
				UserSession userSession = UserSessionContext.getSessionContext();
				userService.setPushAccount(userSession.getTenantId(), userSession.getUserCode(), pushAccount);
				resultMap.put("status", 1);
				resultMap.put("messsage", MessageHelper.getMessage(("app_m_0002")));
			} catch (Exception e) {
				resultMap.put("status", 0);
				resultMap.put("messsage", MessageHelper.getMessage(("app_m_0003")));
				log.error("设置APP云消息推送唯一值异常", e);
			}
		} else {
			resultMap.put("status", 0);
			resultMap.put("messsage", MessageHelper.getMessage(("app_m_0001")));
		}
		return resultMap;
	}

	/**
	 *
	 * 修改消息是否已读
	 *
	 * @param request
	 * @param messageId
	 * @return
	 */
	@RequestMapping(value = "/update/message", method = RequestMethod.POST)
	public StaticExchangeEntity<PaasPushMessage> updateMessage(String messageId) {
		StaticExchangeEntity<PaasPushMessage> result = new StaticExchangeEntity<PaasPushMessage>();
		if (!StringUtils.isEmpty(messageId)) {
			UserSession userSession = UserSessionContext.getSessionContext();

			messageService.updateMarkPushMessage(userSession.getTenantId(), messageId, READ);
		} else {
			result.setErrorCode("app_m_0001");
			result.setErrorMessage(MessageHelper.getMessage("app_m_0001"));
		}
		return result;
	}

	/**
	 *
	 * 获取json数据
	 *
	 * @param paramData
	 * @param clazz
	 * @return
	 */
	private <T> List<T> parseJson(String paramData, Class<T> clazz) {
		List<T> list = new ArrayList<T>();
		try {
			list = JSON.parseArray(paramData, clazz);
		} catch (Exception e) {
			log.error("Json数据转换异常", e);

		}
		return list;
	}
}

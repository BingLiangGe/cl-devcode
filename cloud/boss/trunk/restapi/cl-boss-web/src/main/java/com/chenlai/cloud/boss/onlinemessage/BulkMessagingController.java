/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.onlinemessage;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.boss.onlinemessage.entity.CustomInfoMsgpublish;
import com.chenlai.cloud.boss.onlinemessage.entity.MessageQueryInfo;
import com.chenlai.cloud.boss.onlinemessage.service.IBulkMessagingService;
import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;
import com.chenlai.cloud.paas.pushmessage.entity.Message;
import com.chenlai.cloud.paas.pushmessage.entity.QueryMessage;
import com.chenlai.cloud.paas.pushmessage.service.IMessageService;
import com.chenlai.cloud.paas.tenant.entity.CustomTenantAndUser;
import com.chenlai.cloud.paas.tenant.service.ITenantService;

/**
 * 消息群发控制
 * 
 * @author abin.ge
 */
@RestController
@RequestMapping("/bulkmessaging")
public class BulkMessagingController {

	// 消息推送service

	@Autowired
	private IMessageService messageService;

	// 租户service
	@Autowired
	private ITenantService tenantService;

	@Autowired
	private IBulkMessagingService bulkMessagingService;

	private static Logger log = LoggerFactory.getLogger(BulkMessagingController.class);

	/**
	 * 消息发送,保存发送的群发消息
	 *
	 * @param condition -参数
	 * @param request
	 * @throws ParseException
	 */
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public StaticExchangeEntity<CustomInfoMsgpublish> addBulkMessaging(@RequestBody StaticExchangeEntity<CustomInfoMsgpublish> condition) {

		Map<String, Object> resultMap = new HashMap<String, Object>();
		List<CustomInfoMsgpublish> insertRows = ChangedEntitySplitter.getInsertedEntity(condition.getMain());
		if (insertRows != null && insertRows.size() > 0) {
			// 得到登录用户的信息
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer publisher = userSession.getUserId(); // 设置用户ID
			String userName = userSession.getUserName(); // 用户名称
			List<CustomTenantAndUser> customTenantAndUserList = null;
			// ---------消息推送信息-------------------------
			for (CustomInfoMsgpublish customInfoMsgpublish : insertRows) {
				// 消息接收ID
				List<Integer> receiverIds = customInfoMsgpublish.getReceiverIds();
				// 消息接收类型
				Integer receiverType = customInfoMsgpublish.getReceiverType();

				// 消息类型
				Integer msgType = Integer.valueOf(customInfoMsgpublish.getMsgType());

				// 消息接收类型
				if (receiverType == 0) {
					// 通过消息ids集合去关联查询所对应的管理员
					customTenantAndUserList = tenantService.findAdminByTenant(receiverIds);
					for (CustomTenantAndUser customTenantAndUser : customTenantAndUserList) {
						// 向租户下的所有用户推送消息
						messageService.pushMessage(customTenantAndUser.getTenantId(), publisher.toString(), userName, customTenantAndUser.getUserId()
								.toString(), customInfoMsgpublish.getMsgTitle(), customInfoMsgpublish.getMsgContent(), "");
					}
				} else if (receiverType == 1) {
					// 通过消息ids集合去关联查询所对应的管理员
					customTenantAndUserList = tenantService.findAdminByTenant(receiverIds);
					for (CustomTenantAndUser customTenantAndUser : customTenantAndUserList) {
						// 向租户下的所有用户推送消息
						messageService.pushMessage(customTenantAndUser.getTenantId(), publisher.toString(), userName, customTenantAndUser.getUserId()
								.toString(), customInfoMsgpublish.getMsgTitle(), customInfoMsgpublish.getMsgContent(), "");
					}
				}

			}

		} else {
			log.error(MessageHelper.getMessage("b0001"));
			resultMap.put("result", MessageHelper.getMessage("b0001"));
			condition.setExtraInfo(resultMap);
			return condition;
		}
		resultMap.put("result", MessageHelper.getMessage("b0002"));
		condition.setExtraInfo(resultMap);
		return condition;
	}

	/**
	 * 
	 * 查询消息明细
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity getBulkMessagingDetail(@RequestBody DynamicEntity entity) {
		Map<String, Object> simpleCriteria = entity.getValue("simpleCriteria");
		Map<String, Object> params = new HashMap<String, Object>(); // 用于存放查询的map

		if (simpleCriteria != null) {

			// 获取发布时间
			@SuppressWarnings("unchecked")
			List<String> etd = (List<String>) simpleCriteria.get("publishTime");
			if (etd != null && etd.size() > 0) {
				String start = etd.get(0);
				if (StringUtils.isNotEmpty(start)) {
					params.put("startetd", DateUtil.parseISODate(start));// 发车时间 下界
				}
				if (etd.size() > 1) {
					String end = etd.get(1);
					if (StringUtils.isNotEmpty(end)) {
						params.put("endetd", DateUtil.parseISODate(end));// 发车时间上界
					}
				}
			}
			// 消息名称
			params.put("msgTitle", simpleCriteria.get("msgTitle"));
		}
		return bulkMessagingService.getBulkMessagingDetail(params);
	}

	/**
	 * 
	 * 消息明细查询
	 *
	 * @param condition
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/message/query", method = RequestMethod.POST)
	public StaticExchangeEntity<MessageQueryInfo> getMessageListDetail(@RequestBody StaticExchangeEntity<MessageQueryInfo> condition) {
		// 消息名称
		String title = null;
		// 发送开始时间
		String startSendTime = null;
		// 发送结束时间R
		String endSendTime = null;
		QueryMessage queryMessage = null;
		if (condition.getSimpleCriteria() != null) {
			title = (String) condition.getSimpleCriteria().get("title");
			List<String> senderTimes = (List<String>) condition.getSimpleCriteria().get("sendTime");
			if (senderTimes != null && senderTimes.size() > 0) {
				startSendTime = senderTimes.get(0);
				if (senderTimes.size() > 1) {
					endSendTime = senderTimes.get(1);
				}
			}
		}
		queryMessage = new QueryMessage();

		queryMessage.setTitle(title);
		queryMessage.setEndSendTime(endSendTime);
		queryMessage.setStartSendTime(startSendTime);

		List<Message> queryMessageList = messageService.queryMessageList(queryMessage);
		List<MessageQueryInfo> rows = new ArrayList<MessageQueryInfo>();
		MessageQueryInfo info = null;
		for (Message message : queryMessageList) {
			info = new MessageQueryInfo();
			BeanUtils.copyProperties(message, info);
			rows.add(info);
		}
		StaticExchangeEntity<MessageQueryInfo> datas = new StaticExchangeEntity<MessageQueryInfo>();
		datas.setMain(rows);
		return datas;
	}

	/**
	 * 
	 * 获取已发布的消息信息
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/getmsgpublish", method = RequestMethod.POST)
	public DynamicExchangeEntity getMsgPublishInfo(@RequestBody DynamicEntity entity) {
		Map<String, Object> simpleCriteria = entity.getValue("simpleCriteria");
		Map<String, Object> params = new HashMap<String, Object>(); // 用于存放查询的map

		if (simpleCriteria != null) {

			// 获取发布时间
			@SuppressWarnings("unchecked")
			List<String> etd = (List<String>) simpleCriteria.get("publishTime");
			if (etd != null && etd.size() > 0) {
				String start = etd.get(0);
				if (StringUtils.isNotEmpty(start)) {
					params.put("startetd", DateUtil.parseISODate(start));// 发车时间 下界
				}
				if (etd.size() > 1) {
					String end = etd.get(1);
					if (StringUtils.isNotEmpty(end)) {
						params.put("endetd", DateUtil.parseISODate(end));// 发车时间上界
					}
				}
			}
			// 消息名称
			params.put("msgTitle", simpleCriteria.get("msgTitle"));
		}
		return bulkMessagingService.getMsgPublishInfo(params);
	}

	/**
	 * 是询已发布的消息明细
	 */

	@SuppressWarnings("rawtypes")
	@RequestMapping(value = "/detail/find", method = RequestMethod.POST)
	public StaticExchangeEntity getBulkMessagingDetail(@RequestBody StaticExchangeEntity condition) {
		Map<String, Object> simpleCriteMap = condition.getSimpleCriteria();
		Integer msgId = null;
		if (simpleCriteMap.get("msgId") != null) {
			msgId = NumberUtils.toInt(simpleCriteMap.get("msgId").toString());
		}
		List<CustomInfoMsgpublish> publishInfo = bulkMessagingService.getBulkMessagingDetail(msgId);
		StaticExchangeEntity<CustomInfoMsgpublish> datas = new StaticExchangeEntity<CustomInfoMsgpublish>();
		datas.setMain(publishInfo);
		return datas;
	}

}
